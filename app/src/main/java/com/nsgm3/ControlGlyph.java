package com.nsgm3;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/** Small stateful MD3 control assets. Native widgets retain all interaction and accessibility. */
final class ControlGlyph extends Drawable {
 private final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);
 private final float density;
 private final int primary,outline,disabled,kind,onPrimary;
 private boolean checked,enabled=true,initialized;
 private float progress;
 private android.animation.ValueAnimator transition;
 private int alpha=255;

 ControlGlyph(View view,int primary,int outline,int disabled,int kind){
  this(view,primary,outline,disabled,kind,android.graphics.Color.luminance(primary)>.4f?0xff30272f:0xffffffff);
 }
 ControlGlyph(View view,int primary,int outline,int disabled,int kind,int onPrimary){
  density=view.getResources().getDisplayMetrics().density;
  this.primary=primary;this.outline=outline;this.disabled=disabled;this.kind=kind;this.onPrimary=onPrimary;
 }
 @Override public boolean isStateful(){return true;}
 @Override protected boolean onStateChange(int[] states){
  boolean c=false,e=false;for(int state:states){c|=state==android.R.attr.state_checked;e|=state==android.R.attr.state_enabled;}
  if(initialized&&c==checked&&e==enabled)return false;
  checked=c;enabled=e;float target=c?1:0;
  if(transition!=null)transition.cancel();
  if(initialized&&isVisible()&&getCallback()!=null&&android.animation.ValueAnimator.areAnimatorsEnabled()){
   if(transition==null){transition=new android.animation.ValueAnimator();transition.setInterpolator(new android.view.animation.PathInterpolator(.2f,0,0,1));transition.addUpdateListener(a->{progress=(Float)a.getAnimatedValue();invalidateSelf();});}
   transition.setFloatValues(progress,target);transition.setDuration(160);transition.start();
  }else progress=target;
  initialized=true;invalidateSelf();return true;
 }
 // Native Switch includes track padding in thumb travel and minimum width.
 // Four dp at each end keeps the on thumb inside the track instead of tangent to it.
 @Override public boolean getPadding(Rect padding){
  if(kind==1){int inset=Math.round(4*density);padding.set(inset,0,inset,0);return true;}
  padding.setEmpty();return false;
 }
 @Override public int getIntrinsicWidth(){return Math.round((kind==1?52:24)*density);}
 @Override public int getIntrinsicHeight(){return Math.round((kind==1?32:24)*density);}
 @Override public void draw(Canvas canvas){
  Rect b=getBounds();float cx=b.exactCenterX(),cy=b.exactCenterY();
  paint.setStyle(Paint.Style.FILL);paint.setColor(!enabled?disabled:blend(outline,primary,progress));paint.setAlpha(alpha);
  if(kind==0){
   float r=Math.min(b.width(),b.height())*.375f;paint.setStyle(Paint.Style.STROKE);paint.setStrokeWidth(2*density);canvas.drawCircle(cx,cy,r,paint);
   if(progress>0){paint.setStyle(Paint.Style.FILL);canvas.drawCircle(cx,cy,Math.max(0,r-4*density)*progress,paint);}
  }else if(kind==1){
   float h=Math.min(b.height(),32*density),r=h/2;
   paint.setAlpha(enabled?alpha:Math.round(alpha*.4f));
   paint.setStyle(Paint.Style.STROKE);paint.setStrokeWidth(2*density);
   canvas.drawRoundRect(b.left+density,cy-r+density,b.right-density,cy+r-density,r,r,paint);
   if(progress>0){paint.setStyle(Paint.Style.FILL);paint.setAlpha(Math.round((enabled?alpha:alpha*.4f)*progress));canvas.drawRoundRect(b.left,cy-r,b.right,cy+r,r,r,paint);}
  }else if(kind==3){
   float half=9*density,r=2*density;
   paint.setStyle(Paint.Style.STROKE);paint.setStrokeWidth(2*density);
   canvas.drawRoundRect(cx-half,cy-half,cx+half,cy+half,r,r,paint);
   if(progress>0){
    paint.setStyle(Paint.Style.FILL);paint.setAlpha(Math.round(alpha*progress));
    canvas.drawRoundRect(cx-half,cy-half,cx+half,cy+half,r,r,paint);
    paint.setColor(onPrimary);paint.setStyle(Paint.Style.STROKE);
    paint.setStrokeWidth(2*density);paint.setStrokeCap(Paint.Cap.ROUND);paint.setStrokeJoin(Paint.Join.ROUND);
    android.graphics.Path tick=new android.graphics.Path();tick.moveTo(cx-5*density,cy);tick.lineTo(cx-1*density,cy+4*density);tick.lineTo(cx+6*density,cy-4*density);
    canvas.drawPath(tick,paint);paint.setStrokeCap(Paint.Cap.BUTT);paint.setStrokeJoin(Paint.Join.MITER);
   }
  }else{
   paint.setColor(!enabled?disabled:blend(outline,onPrimary,progress));paint.setAlpha(alpha);
   canvas.drawCircle(cx,cy,(8+4*progress)*density,paint);
  }
 }
 @Override public void jumpToCurrentState(){if(transition!=null)transition.cancel();progress=checked?1:0;invalidateSelf();}
 @Override public boolean setVisible(boolean visible,boolean restart){if(!visible)jumpToCurrentState();return super.setVisible(visible,restart);}
 private static int blend(int a,int b,float t){return android.graphics.Color.argb(Math.round(android.graphics.Color.alpha(a)*(1-t)+android.graphics.Color.alpha(b)*t),Math.round(android.graphics.Color.red(a)*(1-t)+android.graphics.Color.red(b)*t),Math.round(android.graphics.Color.green(a)*(1-t)+android.graphics.Color.green(b)*t),Math.round(android.graphics.Color.blue(a)*(1-t)+android.graphics.Color.blue(b)*t));}
 @Override public void setAlpha(int value){alpha=value;invalidateSelf();}
 @Override public void setColorFilter(ColorFilter filter){/* Native support tints do not replace the theme palette. */}
 @Override public int getOpacity(){return PixelFormat.TRANSLUCENT;}
}
