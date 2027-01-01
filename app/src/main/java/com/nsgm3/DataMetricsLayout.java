package com.nsgm3;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.List;

// Numeric IDs belong to NSG's version-guarded resource table.
@android.annotation.SuppressLint("ResourceType")
final class DataMetricsLayout {
 private static final int[] WIDTHS={8,33,26,18,15};
 private static final int[] LTE_WIDTHS={8,22,24,28,18};
 private static final int CHART_TAG=0x7e4d3324,UPLINK_TAG=0x7e4d3326,LTE_LIST_TAG=0x7e4d3327;
 private static final int LTE_THROUGHPUT=0x7f090339;
 final Method drawChart;
 private final Field adapter,series,points,timestamps,axis,axisMaximum;

 DataMetricsLayout(ClassLoader loader)throws ReflectiveOperationException{
  Class<?> graph=HostProfile.type(loader,"sv");
  drawChart=graph.getDeclaredMethod("onDraw",Canvas.class);
  adapter=graph.getField("c");
  series=adapter.getType().getField("h");
  Class<?> samples=HostProfile.type(loader,"w20");
  axis=samples.getField("c");
  axisMaximum=axis.getType().getField("b");
  points=samples.getField("f");
  timestamps=samples.getField("h");
 }

 static void page(View view,boolean mixedCarriers){
  if(!(view instanceof ViewGroup))return;
  View first=view.findViewById(0x7f090120);
  View second=view.findViewById(0x7f090121);
  View third=view.findViewById(0x7f090122);
  View fourth=view.findViewById(0x7f090123);
  if(first!=null&&second!=null&&first.getParent() instanceof LinearLayout){
   LinearLayout parent=(LinearLayout)first.getParent();
   group(parent,first,mixedCarriers?second:first);
   group(parent,mixedCarriers?third:second,mixedCarriers?fourth:second);
  }
 }

 private static void group(LinearLayout parent,View first,View last){
  if(first==null||last==null||first.getParent()!=parent||last.getParent()!=parent)return;
  int index=parent.indexOfChild(first);
  boolean pair=first!=last;
  if(pair&&parent.indexOfChild(last)!=index+1)return;
  LinearLayout card=new LinearLayout(parent.getContext());
  card.setOrientation(LinearLayout.VERTICAL);
  PaletteBinding.decoration(card,()->M3ThemeHelper.background(card,M3ThemeHelper.cardSurface(card.getResources().getDisplayMetrics().density)));
  card.setPaddingRelative(dp(card,10),dp(card,4),dp(card,10),dp(card,5));
  LinearLayout.LayoutParams params=new LinearLayout.LayoutParams(-1,-2);
  params.setMargins(dp(card,6),dp(card,4),dp(card,6),dp(card,4));
  if(pair)parent.removeView(last);
  parent.removeView(first);
  parent.addView(card,index,params);
  card.addView(first,new LinearLayout.LayoutParams(-1,-2));
  if(pair)card.addView(last,new LinearLayout.LayoutParams(-1,-2));
 }

 static void carrierSection(View root,boolean uplink,boolean lteOnly){
  for(int id:new int[]{0x7f09017d,0x7f09017f}){
   View view=root.findViewById(id);
   if(!(view instanceof ListView))continue;
   ListView list=(ListView)view;
   list.setTag(CellTableLayout.SECTION_TAG,Boolean.TRUE);
   list.setTag(UPLINK_TAG,uplink);
   if(lteOnly)list.setTag(LTE_LIST_TAG,Boolean.TRUE);
   list.setBackground(null);
   list.setPadding(0,0,0,0);
   PaletteBinding.decoration(list,()->list.setDivider(new android.graphics.drawable.ColorDrawable(ThemePalette.color(0x662e2d38))));
   list.setDividerHeight(dp(list,1));
  }
 }

 static void row(int layout,View view){
  if(!(view instanceof LinearLayout))return;
  LinearLayout line=(LinearLayout)view;
  if(line.getChildCount()!=5)return;
  boolean header=layout==0x7f0c00b9;
  int height=dp(view,TypeScale.rowDp(view.getResources(),22,TypeScale.METRICS_VALUE));
  line.setMinimumHeight(height);
  if(line.getLayoutParams()!=null)line.getLayoutParams().height=height;
  line.setWeightSum(100);
  line.setPadding(0,0,0,0);
  line.setGravity(Gravity.CENTER_VERTICAL);
  for(int i=0;i<5;i++){
   View item=line.getChildAt(i);
   if(!(item instanceof TextView)||!(item.getLayoutParams() instanceof LinearLayout.LayoutParams))continue;
   TextView text=(TextView)item;
   LinearLayout.LayoutParams params=(LinearLayout.LayoutParams)item.getLayoutParams();
   params.height=height;
   column(params,WIDTHS[i]);
   text.setLayoutParams(params);
   text.setPadding(0,0,0,0);
   boolean heading=header&&i==1;
   if(heading)text.setBackground(null);
   TelemetryLayouts.typography(text,header&&i!=1||i==0?TypeScale.LABEL:TypeScale.METRICS_VALUE,
      ()->header?ThemePalette.current().onSurfaceVariant:ThemePalette.current().onSurface,
      heading||i==1?Gravity.START:Gravity.CENTER_HORIZONTAL,heading||i==0);
   if(!header&&i==4){ SignalRenderer.markMetric(text,"BLER"); SignalRenderer.useCompactPill(text); }
  }
 }

 private static void column(LinearLayout.LayoutParams params,int weight){
  params.width=0;
  params.weight=weight;
  params.setMargins(0,0,0,0);
  params.setMarginStart(0);
  params.setMarginEnd(0);
 }

 static void alignLteColumns(View list,View row){
  if(!Boolean.TRUE.equals(list.getTag(LTE_LIST_TAG))||!(row instanceof LinearLayout))return;
  LinearLayout line=(LinearLayout)row;
  if(line.getChildCount()!=LTE_WIDTHS.length)return;
  if(line.getWeightSum()!=100)line.setWeightSum(100);
  if(line.getPaddingStart()!=0||line.getPaddingEnd()!=0)
   line.setPaddingRelative(0,line.getPaddingTop(),0,line.getPaddingBottom());
  for(int i=0;i<LTE_WIDTHS.length;i++){
   View cell=line.getChildAt(i);
   if(!(cell instanceof TextView)||!(cell.getLayoutParams() instanceof LinearLayout.LayoutParams))continue;
   if(cell.getVisibility()==View.GONE)cell.setVisibility(View.INVISIBLE);
   LinearLayout.LayoutParams params=(LinearLayout.LayoutParams)cell.getLayoutParams();
   if(params.width!=0||params.weight!=LTE_WIDTHS[i]||params.getMarginStart()!=0||params.getMarginEnd()!=0){
    column(params,LTE_WIDTHS[i]);
    cell.setLayoutParams(params);
   }
   TextView text=(TextView)cell;
   int gravity=Gravity.CENTER_VERTICAL|(i==1?Gravity.START:Gravity.CENTER_HORIZONTAL);
   if(text.getGravity()!=gravity)text.setGravity(gravity);
   if(text.getPaddingStart()!=0||text.getPaddingEnd()!=0)
    text.setPaddingRelative(0,text.getPaddingTop(),0,text.getPaddingBottom());
  }
 }

 static void formatLteThroughput(View list,View row){
  if(!Boolean.TRUE.equals(list.getTag(LTE_LIST_TAG)))return;
  View value=row.findViewById(LTE_THROUGHPUT);
  if(!(value instanceof TextView))return;
  TextView text=(TextView)value;
  CharSequence original=text.getText();
  int unit=original.length()-4;
  if(unit<=0||!Character.isDigit(original.charAt(unit-1))
    ||!android.text.TextUtils.regionMatches(original,unit,"Mbps",0,4))return;
  text.setText(new android.text.SpannableStringBuilder(original).insert(unit," "));
 }

 static void technology(View view,View list){
  View marker=view.findViewById(0x7f09033a);
  if(!(marker instanceof TextView))return;
  TextView label=(TextView)marker;
  CharSequence name=label.getText();
  if(name.length()==0)return;
  char technology=name.charAt(0);
  if(technology!='N'&&technology!='E'&&technology!='P'&&technology!='S'&&technology!='D'&&technology!='U')return;
  boolean uplink=list!=null&&Boolean.TRUE.equals(list.getTag(UPLINK_TAG));
  boolean nr=technology=='N';
  int color=cellColor(uplink,nr);
  tint(label,color);
  for(int i=1;i<=3;i++){
   if(view instanceof LinearLayout&&((LinearLayout)view).getChildAt(i) instanceof TextView)
    tint((TextView)((LinearLayout)view).getChildAt(i),color);
  }
 }

 static int cellColor(boolean uplink,boolean nr){return uplink?(nr?0xffffd166:0xfff59e42):(nr?0xff4dd5ec:0xff57a6cf);}
 private static void tint(TextView view,int color){
  if(view.getCurrentTextColor()!=color)view.setTextColor(color);
 }

 static void chart(View chart,ChartCanvas.Profile profile){
  Paint caption=new Paint(Paint.ANTI_ALIAS_FLAG);
  caption.setTextAlign(Paint.Align.CENTER);
  caption.setTextSize(TypeScale.sp(chart.getResources(),TypeScale.LABEL));
  chart.setTag(CHART_TAG,new ChartPresentation(caption,profile,TypeScale.sp(chart.getResources(),TypeScale.CHART_LEGEND)));
 }

 boolean drawEmpty(View view,Canvas canvas)throws IllegalAccessException{
  Object decoration=view.getTag(CHART_TAG);
  if(!(decoration instanceof ChartPresentation))return false;
  ChartPresentation chart=(ChartPresentation)decoration;
  Object display=adapter.get(view);
  if(display!=null){
   Object lines=series.get(display);
   if(!(lines instanceof List))return false;
   List<?> list=(List<?>)lines;
   if(chart.adapter!=display&&!list.isEmpty()){
    for(int i=0;i<list.size();i++){
     Object scale=axis.get(list.get(i));
     if(scale!=null&&axisMaximum.getFloat(scale)<chart.profile.axisFloor)axisMaximum.setFloat(scale,chart.profile.axisFloor);
    }
    chart.adapter=display;
   }
   for(int i=0;i<list.size();i++){
    Object item=list.get(i);
    if(!((Collection<?>)points.get(item)).isEmpty()||!((Collection<?>)timestamps.get(item)).isEmpty())
     return false;
   }
  }
  chart.caption.setColor(ThemePalette.current().onSurfaceVariant);
  canvas.drawText("Waiting for throughput samples",view.getWidth()/2f,view.getHeight()/2f,chart.caption);
  return true;
 }

 static ChartCanvas chartCanvas(View view,Canvas destination){
  Object decoration=view.getTag(CHART_TAG);
  if(!(decoration instanceof ChartPresentation)||view.getWidth()<dp(view,290)||view.getHeight()<dp(view,110))
   return null;
  ChartCanvas canvas=((ChartPresentation)decoration).canvas;
  canvas.begin(destination,view.getWidth(),view.getHeight(),view.getResources().getDisplayMetrics().density,
     ((ChartPresentation)decoration).legendSize);
  return canvas;
 }

 private static final class ChartPresentation {
  final ChartCanvas canvas;
  final ChartCanvas.Profile profile;
  final Paint caption;
  Object adapter;
  final float legendSize;
  ChartPresentation(Paint caption,ChartCanvas.Profile profile,float legendSize){
   this.legendSize=legendSize;
   this.caption=caption;
   this.profile=profile;
   canvas=new ChartCanvas(profile);
  }
 }

 private static int dp(View view,int value){
  return Math.round(view.getResources().getDisplayMetrics().density*value);
 }
}
