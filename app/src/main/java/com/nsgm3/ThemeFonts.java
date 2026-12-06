package com.nsgm3;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.Log;
import android.widget.TextView;

final class ThemeFonts {
 private static final Typeface REGULAR;
 private static final Typeface MEDIUM;
 static {
  Typeface family=Typeface.create("google-sans",Typeface.NORMAL);
  String name="Google Sans";
  if(family.equals(Typeface.DEFAULT)){
   family=Typeface.create("roboto-flex",Typeface.NORMAL);
   name="Roboto Flex";
   if(family.equals(Typeface.DEFAULT))name="Android sans-serif";
  }
  REGULAR=Typeface.create(family,400,false);
  MEDIUM=Typeface.create(family,500,false);
  Log.i("NSGM3",name+" 400/500; digit advances plain/tnum: "+
      digitSpread(REGULAR,null)+"/"+digitSpread(REGULAR,"tnum")+", "+
      digitSpread(MEDIUM,null)+"/"+digitSpread(MEDIUM,"tnum"));
 }

 private static float digitSpread(Typeface face,String feature){
  Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);
  paint.setTypeface(face);
  paint.setTextSize(40);
  paint.setFontFeatureSettings(feature);
  String digits="0123456789";
  float min=Float.POSITIVE_INFINITY,max=0;
  for(int i=0;i<digits.length();i++){
   float advance=paint.measureText(digits,i,i+1);
   min=Math.min(min,advance);
   max=Math.max(max,advance);
  }
  return max-min;
 }

 static void applyLegend(Paint paint){
  paint.setTypeface(REGULAR);
  paint.setFontFeatureSettings("tnum");
 }

 static void apply(TextView text,boolean medium){
  text.setTypeface(medium?MEDIUM:REGULAR);
  text.setFontFeatureSettings("tnum");
 }
}
