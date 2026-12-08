package com.nsgm3;

import android.graphics.Canvas;
import android.view.View;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Locale;

final class SignalRenderer {
 private static final int BAR_TAG=0x7e4d3311,METRIC_TAG=0x7e4d3312,PILL_TAG=0x7e4d3313,BLER_TAG=0x7e4d3314;

 final Method hostDraw;
 private final Field fraction,showFill,hostColor;

 SignalRenderer(ClassLoader loader)throws ReflectiveOperationException{
  Class<?> type=HostProfile.type(loader,"com.qtrun.widget.textview.ProgressTextView");
  hostDraw=type.getDeclaredMethod("onDraw",Canvas.class);
  fraction=type.getField("i");
  showFill=type.getField("j");
  hostColor=type.getField("n");
  if(fraction.getType()!=float.class||showFill.getType()!=boolean.class||hostColor.getType()!=int.class)
   throw new NoSuchFieldException("Unexpected 4.8.14 progress widget layout");
 }

 float draw(TextView view,Canvas canvas,RangeColorResolver colors)throws IllegalAccessException{
  SignalBarDrawable bar=(SignalBarDrawable)view.getTag(BAR_TAG);
  if(bar==null){
   bar=new SignalBarDrawable(view.getResources().getDisplayMetrics().density);
   view.setTag(BAR_TAG,bar);
  }
  float density=view.getResources().getDisplayMetrics().density;
  int inset=Math.round(3*density);
  Object size=view.getTag(PILL_TAG);
  int requested=size instanceof Integer?(Integer)size:18;
  int height=Math.min(view.getHeight(),Math.max(Math.round(requested*density),view.getLineHeight()));
  int top=(view.getHeight()-height)/2;
  int bottom=top+height;
  android.graphics.Rect bounds=bar.getBounds();
  if(bounds.left!=inset||bounds.top!=top||bounds.right!=view.getWidth()-inset||bounds.bottom!=bottom)
   bar.setBounds(inset,top,view.getWidth()-inset,bottom);
  float progress=showFill.getBoolean(view)?fraction.getFloat(view):0;
  boolean bler=isBler(view);
  if(bler){
   Object raw=view.getTag(BLER_TAG);
   CharSequence value=view.getText();
   if(raw instanceof Number&&value.length()>0&&Character.isDigit(value.charAt(0))){
    double percent=((Number)raw).doubleValue();
    progress=Double.isFinite(percent)&&percent>=0?(float)Math.min(1,percent/100):0;
   }else{
    progress=0;
   }
  }
  int color=hostColor.getInt(view);
  bar.update(progress,colors==null?color:colors.color(view,color,bler,progress));
  bar.draw(canvas);
  return bar.outlineDp(view.getCurrentTextColor());
 }

 static boolean isProgressView(View view){
  return view.getClass().getName().equals("com.qtrun.widget.textview.ProgressTextView");
 }

 static void usePill(View view){if(view.getTag(PILL_TAG)==null)view.setTag(PILL_TAG,18);}
 static void useCompactPill(View view){view.setTag(PILL_TAG,17);}

 static boolean isBler(View view){return Boolean.TRUE.equals(view.getTag(METRIC_TAG));}

 static void bindBler(View view,Object sample){
  view.setTag(BLER_TAG,sample instanceof Number?sample:null);
  view.invalidate();
 }

 static void markMetric(View view,String property){
  if(property==null)return;
  String key=property.toUpperCase(Locale.ROOT);
  if(key.contains("BLER")){
   view.setTag(METRIC_TAG,Boolean.TRUE);
   usePill(view);
  }
 }

}
