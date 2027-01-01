package com.nsgm3;


import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

final class CellTableLayout {
 static final int SECTION_TAG=0x7e4d3322;
 private static final int ROW_TAG=0x7e4d3323;
 private static final int[] NR_WIDTHS={8,15,14,21,21,21};
 private static final int[] LTE_WIDTHS={8,13,20,19,20,20};
 private static final int STATUS_TITLE=0x7f0902ae,LIST_1=0x7f09017b,LIST_2=0x7f09017c;

 static void section(View root){
  if(!(root instanceof LinearLayout)||Boolean.TRUE.equals(root.getTag(SECTION_TAG)))return;
  View title=root.findViewById(STATUS_TITLE);
  if(!(title instanceof TextView))return;
  GradientDrawable panel=M3ThemeHelper.cardSurface(root.getResources().getDisplayMetrics().density);
  root.setBackground(new InsetDrawable(panel,dp(root,6),dp(root,4),dp(root,6),dp(root,4)));
  root.setPaddingRelative(dp(root,12),dp(root,8),dp(root,12),dp(root,9));
  root.setElevation(0);
  root.setTag(SECTION_TAG,Boolean.TRUE);
  TelemetryLayouts.typography((TextView)title,TypeScale.CARD_TITLE, ()->ThemePalette.current().primary,Gravity.START,true);
  TitleIcon.attach((TextView)title,root.findViewById(LIST_1)!=null?TitleIcon.Kind.RADIO:TitleIcon.Kind.LEVELS);
  title.setBackground(null);
  title.getLayoutParams().height=dp(title,26);
  title.setTag(SECTION_TAG,Boolean.TRUE);
  list(root.findViewById(android.R.id.list));
  list(root.findViewById(LIST_1));
  list(root.findViewById(LIST_2));
 }

 private static void list(View view){
  if(!(view instanceof ListView))return;
  ListView table=(ListView)view;
  table.setTag(SECTION_TAG,Boolean.TRUE);
  table.setBackground(null);
  table.setPadding(0,0,0,0);
  PaletteBinding.decoration(table,()->table.setDivider(new ColorDrawable(ThemePalette.color(0x662e2d38))));
  table.setDividerHeight(dp(table,1));
  table.setHeaderDividersEnabled(true);
  table.setFooterDividersEnabled(false);
 }

 static boolean isCellLine(View view){
  return Boolean.TRUE.equals(view.getTag(ROW_TAG)) || (view.getParent() instanceof View
    &&Boolean.TRUE.equals(((View)view.getParent()).getTag(ROW_TAG)));
 }

 static boolean isRow(int layout){
  return layout==0x7f0c00bb||layout==0x7f0c00bc||layout==0x7f0c00bd||layout==0x7f0c00be
    ||layout==0x7f0c006d||layout==0x7f0c006e||layout==0x7f0c006f;
 }

 static void row(int layout,View view){
  if(!(view instanceof LinearLayout)||Boolean.TRUE.equals(view.getTag(ROW_TAG)))return;
  LinearLayout root=(LinearLayout)view;
  boolean nr=layout>=0x7f0c00bb;
  boolean header=layout==0x7f0c006d||layout==0x7f0c00bb||layout==0x7f0c00bc;
  View first=root.getOrientation()==LinearLayout.VERTICAL?root.getChildAt(0):root;
  if(!(first instanceof LinearLayout))return;
  LinearLayout line=(LinearLayout)first;
  if(line.getChildCount()!=6)return;
  view.setTag(ROW_TAG,Boolean.TRUE);
  root.setPadding(0,0,0,0);
  root.setBackground(null);
  line.setPadding(0,0,0,0);
  line.setGravity(Gravity.CENTER_VERTICAL);
  line.setWeightSum(100);
  // ListView recycles these roots. Measure both lines at their natural heights.
  ViewGroup.LayoutParams rootParams=root.getLayoutParams();
  if(rootParams==null)rootParams=new android.widget.AbsListView.LayoutParams(-1,-2);
  rootParams.height=ViewGroup.LayoutParams.WRAP_CONTENT;
  root.setLayoutParams(rootParams);
  root.setMinimumHeight(0);
  if(line!=root){
   line.getLayoutParams().height=ViewGroup.LayoutParams.WRAP_CONTENT;
   line.setMinimumHeight(0);
  }
  int[] weights=nr?NR_WIDTHS:LTE_WIDTHS;
  for(int i=0;i<line.getChildCount();i++){
   View item=line.getChildAt(i);
   if(!(item instanceof TextView)||!(item.getLayoutParams() instanceof LinearLayout.LayoutParams))continue;
   TextView text=(TextView)item;
   LinearLayout.LayoutParams params=(LinearLayout.LayoutParams)item.getLayoutParams();
   params.width=0;
   params.weight=weights[i];
   params.height=ViewGroup.LayoutParams.WRAP_CONTENT;
   params.setMargins(0,0,0,0);
   params.setMarginStart(0);
   params.setMarginEnd(0);
   text.setLayoutParams(params);
   text.setPadding(0,0,0,0);
   boolean leading=i==0;
   TelemetryLayouts.typography(text,header||i==0?TypeScale.LABEL:
      SignalRenderer.isProgressView(text)?TypeScale.SIGNAL_VALUE:TypeScale.VALUE, ()->header?ThemePalette.current().onSurfaceVariant:leading?ThemePalette.current().primary:ThemePalette.current().onSurface,
      Gravity.CENTER_HORIZONTAL,i==0||header);
   text.setMinHeight(Math.max(dp(view,header?25:23),TypeScale.linePixels(text)+dp(view,2)));
   if(!header&&i>=(nr?3:4))SignalRenderer.usePill(text);
  }
  if(root!=line&&root.getChildAt(1) instanceof ViewGroup){
   ViewGroup detail=(ViewGroup)root.getChildAt(1);
   detail.setBackground(null);
   detail.setPaddingRelative(dp(view,6),0,dp(view,6),dp(view,2));
   detail.getLayoutParams().height=ViewGroup.LayoutParams.WRAP_CONTENT;
   detail.setMinimumHeight(0);
   for(int i=0;i<detail.getChildCount();i++){
    if(detail.getChildAt(i) instanceof TextView){
     TextView text=(TextView)detail.getChildAt(i);
     text.setBackground(null);
     ViewGroup.LayoutParams params=text.getLayoutParams();
     params.height=ViewGroup.LayoutParams.WRAP_CONTENT;
     text.setLayoutParams(params);
     text.setPadding(0,0,0,0);
     TelemetryLayouts.typography(text,TypeScale.ARFCN, ()->nr?0xffc7a6e8:ThemePalette.current().onSurfaceVariant,Gravity.CENTER_HORIZONTAL,false);
     text.setMinHeight(TypeScale.linePixels(text));
    }
   }
  }
 }

 private static int dp(View view,int value){
  return Math.round(view.getResources().getDisplayMetrics().density*value);
 }
}
