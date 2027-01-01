package com.nsgm3;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/** Draws underneath native text without updating telemetry or rebuilding on progress changes. */
final class SignalBarDrawable extends Drawable {
 private final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);
 private final float radius;
 private LinearGradient gradient;
 private int color;
 private int paletteRevision=-1;
 private float peakLuminance;
 private float fraction;
 private int opacity=255;

 SignalBarDrawable(float density){radius=4.5f*density;}

 float outlineDp(int textColor){
  if(fraction<=0||getBounds().isEmpty())return 0;
  float foreground=android.graphics.Color.luminance(textColor);
  if(foreground<0.45f)return 0;
  float ratio=(foreground+0.05f)/(peakLuminance+0.05f);
  return ratio>=4.5f?0:ratio>=3f?0.65f:ratio>=1.8f?0.85f:1.1f;
 }

 void update(float fraction,int color){
  this.fraction=Float.isFinite(fraction)?Math.max(0,Math.min(1,fraction)):0;
  if(this.color!=color){
   this.color=color;
   gradient=null;
  }
 }

 @Override public void draw(Canvas canvas){
  Rect bounds=getBounds();
  if(bounds.isEmpty())return;
  float corner=Math.min(radius,bounds.height()/2f);
  paint.setShader(null);
  paint.setColor(GradientColorFactory.track());
  paint.setAlpha(opacity);
  canvas.drawRoundRect(bounds.left,bounds.top,bounds.right,bounds.bottom,corner,corner,paint);
  float filled=bounds.width()*fraction;
  if(filled<=0)return;
  if(gradient==null||paletteRevision!=ThemePalette.revision()){
   paletteRevision=ThemePalette.revision();
   GradientColorFactory.Stops stops=GradientColorFactory.from(color);
   gradient=new LinearGradient(0,0,1,0,stops.start,stops.end,Shader.TileMode.CLAMP);
   peakLuminance=stops.peakLuminance;
  }
  int saved=canvas.save();
  canvas.translate(bounds.left,bounds.top);
  paint.setShader(gradient);
  float fillCorner=Math.min(corner,filled/2);
  canvas.scale(filled,1);
  canvas.drawRoundRect(0,0,1,bounds.height(),fillCorner/filled,fillCorner,paint);
  canvas.restoreToCount(saved);
 }

 @Override public void setAlpha(int alpha){opacity=alpha;invalidateSelf();}
 @Override public void setColorFilter(ColorFilter filter){paint.setColorFilter(filter);invalidateSelf();}
 @Override public int getOpacity(){return PixelFormat.TRANSLUCENT;}
}
