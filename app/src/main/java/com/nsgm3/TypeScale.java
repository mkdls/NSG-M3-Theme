package com.nsgm3;

import android.content.res.Resources;
import android.util.TypedValue;

final class TypeScale {
 static final int TOOLBAR_TITLE=18, TOOLBAR_SUBTITLE=13, CARD_TITLE=17, CONFIG_TITLE=17,
    TITLE_ICON=18, VALUE=14, SUMMARY_VALUE=14, SIGNAL_VALUE=13, CONFIG_VALUE=14, CONFIG_SECONDARY_VALUE=12, CONFIG_LABEL=12, LABEL=12, SMALL_LABEL=11,
    METRICS_VALUE=13, METRICS_TOTAL=14, CHART_LEGEND=10, ARFCN=11, BUTTON=14, PLAYBACK_TIME=14;

 private TypeScale(){}

 static int linePixels(android.widget.TextView view){
  android.graphics.Paint.FontMetricsInt metrics=view.getPaint().getFontMetricsInt();
  return metrics.descent-metrics.ascent;
 }

 static float sp(Resources res,float value){
  return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP,value,res.getDisplayMetrics());
 }

 static int rowDp(Resources res,int base,float value){
  float density=res.getDisplayMetrics().density;
  return Math.max(base,(int)Math.ceil(sp(res,value)*1.18f/density+3));
 }
}
