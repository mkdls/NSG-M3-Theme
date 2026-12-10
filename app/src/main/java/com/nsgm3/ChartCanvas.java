package com.nsgm3;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/** Routes the audited NSG 4.8.14 throughput plot to separate plot and legend areas. */
final class ChartCanvas extends Canvas {
 enum Profile {
  NSA(new String[]{"DC Thput DL","DC Thput UL","NR Thput DL","NR Thput UL"},
      new int[]{0xffcc0000,0xff33b5e5,0xffff4444,0xff0099cc},4000f),
  SA(new String[]{"Phy Thput DL","Phy Thput UL","MAC Thput DL","MAC Thput UL","PDCP Thput DL","PDCP Thput UL"},
      new int[]{0xffcc0000,0xff33b5e5,0xffaa66cc,0xffffbb33,0xffff8800,0xffffffff},2000f),
  LTE(new String[]{"Thput DL","Thput UL"},new int[]{0xffcc0000,0xff33b5e5},1000f);

  final String[] labels;
  final int[] nativeColors;
  final float axisFloor;
  Profile(String[] labels,int[] nativeColors,float axisFloor){
   this.labels=labels;
   this.nativeColors=nativeColors;
   this.axisFloor=axisFloor;
  }
 }
 private static final int[] COLORS={0xfff288a0,0xff77d6ed,0xffd0bcff,0xffffbc78,0xffa5dcab,0xffe6e1e5};
 private final Profile profile;
 private final Paint legendPaint=new Paint(Paint.ANTI_ALIAS_FLAG);

 ChartCanvas(Profile profile){
  this.profile=profile;
  ThemeFonts.applyLegend(legendPaint);
 }
 private Canvas target;
 private float density;
 private int width,height,top;
 private boolean legendSwatch;

 void begin(Canvas canvas,int viewWidth,int viewHeight,float scale,float legendSize){
  target=canvas;
  density=scale;
  width=viewWidth;
  if(legendPaint.getTextSize()!=legendSize)legendPaint.setTextSize(legendSize);
  top=Math.round((profile==Profile.SA?45:31)*scale);
  height=Math.max(1,viewHeight-top-Math.round(17*scale));
  legendSwatch=false;
 }

 void end(){target=null;}
 @Override public int getWidth(){return width;}
 @Override public int getHeight(){return height;}

 @Override public void drawText(String value,float x,float y,Paint paint){
  int legend=-1;
  for(int i=0;i<profile.labels.length;i++)if(profile.labels[i].equals(value)){legend=i;break;}
  if(legend>=0){
   legendSwatch=true;
   int rows=profile==Profile.SA?3:profile==Profile.NSA?2:1;
   float left=width*(legend>=rows?0.56f:profile==Profile.LTE?0.08f:0.28f);
   float baseline=(11+14*(legend%rows))*density;
   legendPaint.setColor(COLORS[legend]);
   target.drawRoundRect(left,baseline-7*density,left+7*density,baseline,2*density,2*density,legendPaint);
   legendPaint.setColor(ThemePalette.current().onSurfaceVariant);
   target.drawText(value,left+11*density,baseline,legendPaint);
  }else{
   // The native horizontal tick labels sit against the bottom of its plot.
   float baseline=y>=height-14*density?top+height+12*density:y+top;
   target.drawText(value,x,baseline,paint);
  }
 }

 @Override public void drawRoundRect(RectF rect,float rx,float ry,Paint paint){
  if(legendSwatch){
   legendSwatch=false;
   return;
  }
  target.drawRoundRect(rect.left,rect.top+top,rect.right,rect.bottom+top,rx,ry,paint);
 }

 @Override public void drawLine(float x1,float y1,float x2,float y2,Paint paint){
  target.drawLine(x1,y1+top,x2,y2+top,paint);
 }

 @Override public void drawLines(float[] lines,Paint paint){
  int previous=paint.getColor();
  for(int i=0;i<profile.nativeColors.length;i++){
   if(previous==profile.nativeColors[i]){paint.setColor(COLORS[i]);break;}
  }
  int save=target.save();
  try{
   target.translate(0,top);
   target.drawLines(lines,paint);
  }finally{
   target.restoreToCount(save);
   paint.setColor(previous);
  }
 }
}
