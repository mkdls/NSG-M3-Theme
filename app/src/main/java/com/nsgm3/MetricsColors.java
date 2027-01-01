package com.nsgm3;
import android.content.*;
import android.graphics.drawable.*;
import android.content.res.ColorStateList;
import android.widget.TextView;
final class MetricsColors {
 static final String KEY="data_metrics_match_cell";
 private static SharedPreferences prefs;
 private static final WeakRegistry<Label> labels=new WeakRegistry<>();
 private static final int TAG=0x7e4d3350;
 private static final SharedPreferences.OnSharedPreferenceChangeListener listener=(p,k)->{if(KEY.equals(k))refresh();};
 static synchronized SharedPreferences preferences(Context c){if(prefs==null){prefs=c.getApplicationContext().getSharedPreferences("nsg_m3_theme",0);prefs.registerOnSharedPreferenceChangeListener(listener);}return prefs;}
 static void bind(TextView v,boolean nr){
  String name=v.getText().toString();if(!name.equals("Downlink")&&!name.equals("Uplink")&&!name.equals("Thput DL")&&!name.equals("Thput UL"))return;
  preferences(v.getContext());if(v.getTag(TAG)!=null)return;
  Label label=new Label(v,nr,(name.equals("Uplink")||name.equals("Thput UL")),true);v.setTag(TAG,label);labels.add(label);label.apply();
 }
 static void bindValue(TextView v,boolean nr,boolean up){preferences(v.getContext());if(v.getTag(TAG)!=null)return;Label label=new Label(v,nr,up,false);v.setTag(TAG,label);labels.add(label);label.apply();}
 static void themeTextColor(TextView view,int color){
  if(view.getTag(TAG) instanceof Label label){label.text=ColorStateList.valueOf(color);label.apply();}
  else view.setTextColor(color);
 }
 static void themeBackground(TextView view,Drawable background){
  if(view.getTag(TAG) instanceof Label label){label.original=background;label.apply();}
  else view.setBackground(background);
 }
 static void paletteChanged(){refresh();}
 private static void refresh(){
  if(android.os.Looper.myLooper()!=android.os.Looper.getMainLooper()){
   new android.os.Handler(android.os.Looper.getMainLooper()).post(MetricsColors::refresh);return;
  }
  for(Label label:labels.live())label.apply();
 }
 static int registeredLabelCount(){return labels.size();}
 private static final class Label {
  final TextView v;final boolean nr,up,pill;Drawable original;ColorStateList text;final GradientDrawable match;
  Label(TextView v,boolean nr,boolean up,boolean pill){this.pill=pill;this.v=v;this.nr=nr;this.up=up;original=v.getBackground();text=v.getTextColors();match=new GradientDrawable();match.setCornerRadius(8*v.getResources().getDisplayMetrics().density);}
  private void updateMatchColor(){int color=DataMetricsLayout.cellColor(up,nr);int r=blend(color>>16&255,ThemePalette.current().surfaceContainerHigh>>16&255),g=blend(color>>8&255,ThemePalette.current().surfaceContainerHigh>>8&255),b=blend(color&255,ThemePalette.current().surfaceContainerHigh&255);match.setColor(0xff000000|r<<16|g<<8|b);}
  int blend(int accent,int base){return Math.round(accent*.16f+base*.84f);}
  void apply(){updateMatchColor();boolean enabled=prefs.getBoolean(KEY,false);v.setTextColor(enabled?ColorStateList.valueOf(DataMetricsLayout.cellColor(up,nr)):text);if(pill)v.setBackground(enabled?match:original);}
 }
}
