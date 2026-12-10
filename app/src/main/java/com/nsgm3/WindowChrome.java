package com.nsgm3;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/** Paints the window behind Android's existing system-bar and cutout insets. */
final class WindowChrome extends Drawable {
 private static int base(){return ThemePalette.current().surface;}
 private final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);
 private float density;


 private int paletteRevision=-1;
 private int headerBottom;
 private float square,radius;
 private LinearGradient background,decoration;

 void update(float scale,int bottom){
  if(bottom<=0||(density==scale&&headerBottom==bottom&&paletteRevision==ThemePalette.revision()))return;
  paletteRevision=ThemePalette.revision();density=scale;
  headerBottom=bottom;
  square=124*scale;
  radius=23*scale;
  background=new LinearGradient(0,0,0,bottom,ThemePalette.color(0xff252133),base(),Shader.TileMode.CLAMP);
  decoration=new LinearGradient(0,-square/2,0,square/2,ThemePalette.color(0xff554270),ThemePalette.color(0xff362b49),Shader.TileMode.CLAMP);
  invalidateSelf();
 }

 @Override public void draw(Canvas canvas){
  Rect b=getBounds();
  paint.setShader(null);
  paint.setColor(base());
  canvas.drawRect(b,paint);
  if(headerBottom<=0||background==null)return;
  int save=canvas.save();
  canvas.clipRect(b.left,b.top,b.right,b.top+headerBottom);
  canvas.translate(b.left,b.top);
  paint.setShader(background);
  canvas.drawRect(0,0,b.width(),headerBottom,paint);
  float half=square/2;
  canvas.translate(b.width()*0.57f,-density*8);
  canvas.rotate(41);
  paint.setShader(decoration);
  paint.setAlpha(170);
  canvas.drawRoundRect(-half,-half,half,half,radius,radius,paint);
  paint.setAlpha(255);
  paint.setShader(null);
  canvas.restoreToCount(save);
 }

 @Override public void setAlpha(int alpha){}
 @Override public void setColorFilter(ColorFilter filter){}
 @Override public int getOpacity(){return PixelFormat.OPAQUE;}
}
