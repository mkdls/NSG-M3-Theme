package com.nsgm3;

import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/** Styles the final injected tree, independent of Xposed hook registration order. */
final class TweaksCompat {
 private static final int COLOR_LIST=0x7e4d3343;
 static final int COLOR_ROLE=0x7e4d3342;
 private static final int CHILD_STYLE=0x7e4d3341;
 private static final int STYLE=0x7e4d3340;
 private static final int NR_ARFCN="nsg_band_arfcn_view".hashCode();
 private static final int NR_BAND="nsg_band_injected".hashCode();
 private static final int NR_BW="nsg_nsa_bw_view".hashCode();
 private static final int NR_HEADER="nsg_nsa_bw_injected".hashCode();
 private static final int LTE_BW="nsg_ltebw_view".hashCode();
 private static final int LTE_HEADER="nsg_lte_header_injected".hashCode();

 static void style(View view){
  styleExtra(view);
  if(!(view instanceof LinearLayout))return;
  LinearLayout line=(LinearLayout)view;
  if(line.getOrientation()!=LinearLayout.HORIZONTAL)return;
  int count=line.getChildCount();
  boolean lte=line.getTag(LTE_BW) instanceof TextView||"nsg_lte_header_injected".equals(line.getTag(LTE_HEADER));
  boolean nr=line.getTag(NR_ARFCN) instanceof TextView||line.getTag(NR_BW) instanceof TextView
      ||"nsg_band_injected".equals(line.getTag(NR_BAND))
      ||"nsg_nsa_bw_injected".equals(line.getTag(NR_HEADER))
      ||"nsg_nrsa_cols_injected".equals(line.getTag());
  int[] weights=TweaksColumnPolicy.select(count,lte,nr,CellTableLayout.isCellLine(line));
  if(weights==null)return;
  Object previous=line.getTag(STYLE);
  boolean ready=previous==weights;
  for(int i=0;i<count;i++)ready&=line.getChildAt(i).getTag(CHILD_STYLE)==weights;
  if(ready)return;
  // Fail closed for an unfamiliar tree. Never remove/reorder an injected view.
  for(int i=0;i<count;i++)if(!(line.getChildAt(i) instanceof TextView)
      ||!(line.getChildAt(i).getLayoutParams() instanceof LinearLayout.LayoutParams))return;
  boolean header=false;
  for(int i=0;i<count;i++){
   CharSequence text=((TextView)line.getChildAt(i)).getText();
   if("PCI".contentEquals(text)||"RSRP".contentEquals(text))header=true;
  }
  // Repair only the stale six-column theme denominator; retain all injected weights.
  float actualWeight=0;
  for(int i=0;i<count;i++)actualWeight+=((LinearLayout.LayoutParams)line.getChildAt(i).getLayoutParams()).weight;
  if(actualWeight>0&&line.getWeightSum()!=actualWeight)line.setWeightSum(actualWeight);
  for(int i=0;i<count;i++){
   TextView text=(TextView)line.getChildAt(i);
   // Keep Tweaks' per-cell colors (including same-site PCI highlighting).
   int color=text.getCurrentTextColor();
   TelemetryLayouts.typography(text,i==0?TypeScale.SMALL_LABEL:header?TypeScale.LABEL:
      SignalRenderer.isProgressView(text)?TypeScale.SIGNAL_VALUE:TypeScale.VALUE,
      color,Gravity.CENTER_HORIZONTAL,header);
   if(header)role(text,ThemePalette.current().onSurfaceVariant);
   else if(i==1&&!lte)role(text,0xffc7a6e8);
   else if((lte&&i==2)||(!lte&&count==8&&i==3))role(text,ThemePalette.current().onSurface);
   if(i==0&&!header){
    text.setAutoSizeTextTypeUniformWithConfiguration(8,TypeScale.SMALL_LABEL,1,android.util.TypedValue.COMPLEX_UNIT_SP);
    text.setEllipsize(null);
   }
   text.setTag(CHILD_STYLE,weights);


   if(SignalRenderer.isProgressView(text))SignalRenderer.usePill(text);
  }
  line.setTag(STYLE,weights);
 }
 static void role(TextView view,int color){
  if(!Integer.valueOf(color).equals(view.getTag(COLOR_ROLE)))
   view.setTag(COLOR_LIST,android.content.res.ColorStateList.valueOf(color));
  view.setTag(COLOR_ROLE,color);
  if(view.getCurrentTextColor()!=color)view.setTextColor(color);
 }
 static Integer colorRole(TextView view){
  Object role=view.getTag(COLOR_ROLE);return role instanceof Integer?(Integer)role:null;
 }
 static android.content.res.ColorStateList colorList(TextView view){
  return (android.content.res.ColorStateList)view.getTag(COLOR_LIST);
 }
 static void walkExtras(View view){
  styleExtra(view);
  if(view instanceof ViewGroup){
   ViewGroup group=(ViewGroup)view;
   for(int i=0;i<group.getChildCount();i++)walkExtras(group.getChildAt(i));
  }
 }
 private static void styleExtra(View view){
  if(!(view instanceof LinearLayout))return;
  LinearLayout group=(LinearLayout)view;
  if(group.getTag(CHILD_STYLE)!=null)return;
  // The search bar is a direct child of the exact frame tagged by Tweaks.
  if(group.getParent() instanceof View && "nsg_search_bar_added".equals(
      ((View)group.getParent()).getTag("nsg_search_bar_added".hashCode()))
      &&group.getChildCount()==5&&group.getChildAt(0) instanceof android.widget.EditText){
   for(int i=0;i<5;i++){
    if(!(group.getChildAt(i) instanceof TextView))return;
   }
   for(int i=0;i<5;i++){
    TextView text=(TextView)group.getChildAt(i);
    text.setFontFeatureSettings("tnum");ThemeFonts.apply(text,i>=2);
    text.setTextSize(i==0?TypeScale.METRICS_VALUE:TypeScale.LABEL);
    text.setTag(TelemetryLayouts.TEXT_TAG,Boolean.TRUE);
    // Aa's yellow case-sensitive state remains owned by Tweaks.
    if(i!=2)role(text,i==1?ThemePalette.current().onSurfaceVariant:ThemePalette.current().onSurface);
   }
   group.setTag(CHILD_STYLE,Boolean.TRUE);
  }
  if(group.getParent() instanceof View&&Boolean.TRUE.equals(((View)group.getParent()).getTag(0x7f010004))
      &&group.getChildCount()==2&&group.getChildAt(0) instanceof android.widget.Button
      &&group.getChildAt(1) instanceof android.widget.Button){
   for(int i=0;i<2;i++){
    TextView button=(TextView)group.getChildAt(i);
    ThemeFonts.apply(button,true);button.setTextSize(TypeScale.BUTTON);button.setFontFeatureSettings("tnum");
    button.setTextColor(new android.content.res.ColorStateList(
      new int[][]{new int[]{-android.R.attr.state_enabled},new int[]{}},
      new int[]{ThemePalette.current().onSurfaceVariant,ThemePalette.current().primary}));
    button.setTag(TelemetryLayouts.TEXT_TAG,Boolean.TRUE);
   }
   group.setTag(CHILD_STYLE,Boolean.TRUE);
  }
  // Tweaks wraps each existing NR dual-connectivity value: PCell / gap / SCell.
  if(group.getOrientation()==LinearLayout.VERTICAL&&group.getChildCount()==3
      &&group.getParent() instanceof View&&HostProfile.matchesName(group.getParent().getClass().getName(),"ah0")
      &&group.getChildAt(0) instanceof TextView&&group.getChildAt(1).getClass()==View.class
      &&group.getChildAt(2) instanceof TextView){
   TextView reference=(TextView)group.getChildAt(0),extra=(TextView)group.getChildAt(2);
   if(!Boolean.TRUE.equals(reference.getTag(TelemetryLayouts.TEXT_TAG)))return;
   extra.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX,reference.getTextSize());
   extra.setTypeface(reference.getTypeface());extra.setFontFeatureSettings("tnum");
   extra.setTag(TelemetryLayouts.TEXT_TAG,Boolean.TRUE);
   // Keep the SCell color chosen by Tweaks; never copy the PCell color over it.
   if(SignalRenderer.isProgressView(extra))SignalRenderer.usePill(extra);
   group.setTag(CHILD_STYLE,Boolean.TRUE);
  }
 }
 private static int dp(View view,int dp){return Math.round(view.getResources().getDisplayMetrics().density*dp);}
 private TweaksCompat(){}
}
