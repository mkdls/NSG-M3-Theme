package com.nsgm3;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

final class TitleIcon extends Drawable {
 enum Kind { ANTENNA, RADIO, LEVELS, STATS, SETTINGS }

 private final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);
 private final Kind kind;

 private TitleIcon(Kind kind){
  this.kind=kind;
  paint.setColor(ThemePalette.current().primary);
  paint.setStyle(Paint.Style.STROKE);
  paint.setStrokeWidth(1.75f);
  paint.setStrokeCap(Paint.Cap.ROUND);
  paint.setStrokeJoin(Paint.Join.ROUND);
 }

 static void attach(TextView text,Kind kind){
  float density=text.getResources().getDisplayMetrics().density;
  int size=Math.round(TypeScale.TITLE_ICON*density);
  TitleIcon icon=new TitleIcon(kind);
  icon.setBounds(0,0,size,size);
  text.setCompoundDrawablePadding(Math.round(7*density));
  text.setCompoundDrawablesRelative(icon,null,null,null);
 }

 @Override public void draw(Canvas canvas){
  Rect b=getBounds();
  int count=canvas.save();
  canvas.translate(b.left,b.top);
  canvas.scale(b.width()/24f,b.height()/24f);
  switch(kind){
   case ANTENNA:
    canvas.drawCircle(12,8,2,paint);
    canvas.drawLine(12,10,12,21,paint);
    canvas.drawLine(9,21,15,21,paint);
    canvas.drawArc(5,1,19,15,140,80,false,paint);
    canvas.drawArc(5,1,19,15,-40,80,false,paint);
    break;
   case RADIO:
    canvas.drawArc(1,4,23,20,215,110,false,paint);
    canvas.drawArc(5,9,19,20,215,110,false,paint);
    canvas.drawArc(9,14,15,20,215,110,false,paint);
    canvas.drawCircle(12,20,0.8f,paint);
    break;
   case LEVELS:
    for(int i=0;i<4;i++)canvas.drawLine(5+4*i,19,5+4*i,16-4*i,paint);
    break;
   case STATS:
    canvas.drawLine(4,5,4,20,paint);
    canvas.drawLine(4,20,21,20,paint);
    canvas.drawLine(7,15,11,10,paint);
    canvas.drawLine(11,10,15,13,paint);
    canvas.drawLine(15,13,20,6,paint);
    break;
   case SETTINGS:
    canvas.drawCircle(12,12,6.8f,paint);
    canvas.drawCircle(12,12,2.6f,paint);
    for(int i=0;i<8;i++){
     canvas.drawLine(12,2.3f,12,5.2f,paint);
     canvas.rotate(45,12,12);
    }
    break;
  }
  canvas.restoreToCount(count);
 }

 @Override public void setAlpha(int alpha){paint.setAlpha(alpha);}
 @Override public void setColorFilter(ColorFilter filter){paint.setColorFilter(filter);}
 @Override public int getOpacity(){return PixelFormat.TRANSLUCENT;}
}
