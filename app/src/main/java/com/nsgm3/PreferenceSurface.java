package com.nsgm3;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/** Decorative row assets only: no added children, click targets or preference state. */
final class PreferenceSurface extends Drawable {
 private final Drawable base,icon,chevron;
 private final int tonal;
 private final Paint line=new Paint(Paint.ANTI_ALIAS_FLAG);
 private final float density;
 private final boolean divider,rtl;
 PreferenceSurface(View view,Drawable base,Drawable icon,Drawable chevron,boolean divider,int outline){
  this(view,base,icon,chevron,divider,outline,0);
 }
 PreferenceSurface(View view,Drawable base,Drawable icon,Drawable chevron,boolean divider,int outline,int tonal){
  this.tonal=tonal;this.base=base;this.icon=icon;this.chevron=chevron;this.divider=divider;rtl=view.getLayoutDirection()==View.LAYOUT_DIRECTION_RTL;
  density=view.getResources().getDisplayMetrics().density;line.setColor(outline);line.setStrokeWidth(Math.max(1,density*.5f));
 }
 @Override protected void onBoundsChange(Rect bounds){base.setBounds(bounds);}
 @Override public boolean isStateful(){return true;}
 @Override protected boolean onStateChange(int[] states){boolean change=base.setState(states);if(icon!=null)change|=icon.setState(states);if(chevron!=null)change|=chevron.setState(states);return change;}
 @Override public void draw(Canvas c){
  Rect b=getBounds();base.draw(c);
  float iconX=rtl?b.right-24*density:b.left+24*density;
  if(icon!=null&&tonal!=0){int color=line.getColor();line.setColor(tonal);c.drawCircle(iconX,b.exactCenterY(),17*density,line);line.setColor(color);}
  draw(c,icon,iconX,b.exactCenterY());
  draw(c,chevron,rtl?b.left+20*density:b.right-20*density,b.exactCenterY());
  if(divider)c.drawLine(b.left+(rtl?16:64)*density,b.bottom-line.getStrokeWidth()/2,b.right-(rtl?64:16)*density,b.bottom-line.getStrokeWidth()/2,line);
 }
 private void draw(Canvas c,Drawable d,float x,float y){if(d==null)return;Rect b=d.getBounds();int save=c.save();c.translate(x-b.width()/2f,y-b.height()/2f);d.draw(c);c.restoreToCount(save);}
 @Override public void setAlpha(int a){base.setAlpha(a);if(icon!=null)icon.setAlpha(a);if(chevron!=null)chevron.setAlpha(a);}
 @Override public void setColorFilter(ColorFilter f){base.setColorFilter(f);}
 @Override public int getOpacity(){return PixelFormat.TRANSLUCENT;}
}
