package com.nsgm3;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.os.Bundle;
import android.widget.ScrollView;
import android.widget.TextView;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/** Presentation contracts selected through the exact NSG HostProfile. */
final class TelemetryLayouts {
 static final int TEXT_TAG=0x7e4d3320;
 private static final int GRID_TAG=0x7e4d3321,CONFIG_VALUE_TAG=0x7e4d3325;
 private static int configSecondaryColor(){return ThemePalette.color(0xffd1cad8);}

 private static final Set<String> MODE_GRIDS=Set.of("mb0","pb0","kb0","eb0","fb0",
    "h10","k10","i10","v00","l10","z00","g10","ya0","bb0","sa0","ma0",
    "cb0","j10","la0","ua0","db0","w00");
 private static final Set<String> MATRIX=Set.of("eb0","v00","ma0","ua0","db0","w00");
 private static int divider(){return ThemePalette.color(0x552e2d38);}
 private static final Set<String> MATRIX_HEADINGS=Set.of("Downlink","Uplink","PCell","SCell","SCell 1/2","SCell 1/2/3","SCell 1/2/3/4");
 final Method createPage;
 private final Class<?> labelClass;
 private final Field parentFragment;
 private final Class<?> gridClass;
 private final Field cells,child,row,span,column,width;
 private final Field gridLeft,gridRight,gridBottom;
 private final Constructor<?> layoutModel;
 private final Method addDisplayPosition;
 private final Method left,right,top,bottom,rowHeight,rowDistance;

 TelemetryLayouts(ClassLoader loader)throws ReflectiveOperationException{
  createPage=HostProfile.type(loader,"yg0").getDeclaredMethod("E",LayoutInflater.class,ViewGroup.class,Bundle.class);
  gridClass=HostProfile.type(loader,"ah0");
  labelClass=HostProfile.type(loader,"bh0");
  parentFragment=HostProfile.type(loader,"os").getField("v");
  cells=gridClass.getField("a");
  gridLeft=gridClass.getField("e");
  gridRight=gridClass.getField("d");
  gridBottom=gridClass.getField("c");
  if(gridLeft.getType()!=int.class||gridRight.getType()!=int.class||gridBottom.getType()!=int.class)
   throw new NoSuchFieldException("Grid padding fields are not ints");
  Class<?> position=HostProfile.type(loader,"xg0");
  child=position.getField("a");
  row=position.getField("b");
  span=position.getField("c");
  Class<?> nativeModel=HostProfile.type(loader,"r31");
  layoutModel=nativeModel.getConstructor(HostProfile.modern()?byte.class:int.class);
  addDisplayPosition=nativeModel.getMethod(HostProfile.pick("M","y"),float.class,float.class,float.class,float.class);
  column=position.getField("d");
  width=position.getField("e");
  left=gridClass.getMethod("setLeftPadding",int.class);
  right=gridClass.getMethod("setRightPadding",int.class);
  top=gridClass.getMethod("setTopPadding",int.class);
  bottom=gridClass.getMethod("setBottomPadding",int.class);
  rowHeight=gridClass.getMethod("setRowHeight",int.class);
  rowDistance=gridClass.getMethod("setRowDistance",int.class);
 }

 void stylePage(Object fragment,View result)throws ReflectiveOperationException{
  if(!(result instanceof ScrollView))return;
  String page=HostProfile.logicalName(fragment.getClass());
  if(page.equals("yg0")){
   Object parent=parentFragment.get(fragment);
   if(parent!=null)page=HostProfile.logicalName(parent.getClass());
  }
  boolean config=page.equals("na0")||page.equals("fb0")||page.equals("z00");
  boolean radio=page.equals("va0")||page.equals("lb0")||page.equals("m10")||page.equals("n10");
  boolean primary=page.equals("ta0")||page.equals("ra0")||page.equals("pa0")||config||radio;
  boolean summary=page.equals("jb0")||page.equals("f10");
  boolean chart=page.equals("hb0")||page.equals("d10");
  if(!primary&&!summary&&!chart&&!MODE_GRIDS.contains(page))return;
  ScrollView scroll=(ScrollView)result;
  View grid=scroll.getChildAt(0);
  if(!gridClass.isInstance(grid)||grid.getTag(GRID_TAG)!=null)return;
  List<?> original=(List<?>)cells.get(grid);
  if(original==null||original.isEmpty())return;
  if(!primary&&!summary&&!chart){
   nativeGrid(grid,original,page);
   grid.setTag(GRID_TAG,Boolean.TRUE);
   return;
  }
  // Tweaks binds original xg0 instances and later finds them by identity in ah0.a.
  // Never clone those elements or rewrite their dynamic row geometry.
  if(page.equals("ta0")){
   dualConnectivityNative(grid,original);
   grid.setTag(GRID_TAG,Boolean.TRUE);
   return;
  }
  Object displayModel=layoutModel.newInstance(HostProfile.modern()?(Object)Byte.valueOf((byte)18):Integer.valueOf(18));
  ArrayList<Object> positions=new ArrayList<>(original.size()+4);
  for(Object position:original){
   View view=(View)child.get(position);
   if(config&&view instanceof TextView&&labelClass.isInstance(position))view.setTag(CONFIG_VALUE_TAG,Boolean.FALSE);
   positions.add(display(displayModel,view,row.getFloat(position),span.getFloat(position),
      column.getFloat(position),width.getFloat(position)));
  }
  if(page.equals("ra0"))throughputSummary(grid,positions);
  else if(config)cellConfiguration((ViewGroup)grid,positions,displayModel);
  else if(page.equals("pa0")||chart)throughputChart(grid,positions,
     page.equals("pa0")?ChartCanvas.Profile.NSA:page.equals("hb0")?ChartCanvas.Profile.SA:ChartCanvas.Profile.LTE);
  else if(summary)directionSummary(grid,positions,page.equals("jb0")?ChartCanvas.Profile.SA:ChartCanvas.Profile.LTE);
  else cellTableRadio(grid,positions,page.equals("n10"));
  cells.set(grid,positions);
  grid.setTag(GRID_TAG,Boolean.TRUE);
  scroll.setFillViewport(false);
  scroll.setClipToPadding(false);
 }

 private void cellTableRadio(View grid,List<?> positions,boolean paired)throws ReflectiveOperationException{
  sizeGrid(grid,14,10,TypeScale.rowDp(grid.getResources(),20,TypeScale.VALUE),1);
  bottom.invoke(grid,15);
  for(Object position:positions){
   View view=(View)child.get(position);
   if(!(view instanceof TextView))continue;
   boolean label=paired?column.getFloat(position)<1:((int)row.getFloat(position))%2==0;
   TextView text=(TextView)view;
   typography(text,label?TypeScale.SMALL_LABEL:TypeScale.VALUE, ()->label?ThemePalette.current().onSurfaceVariant:ThemePalette.current().onSurface,Gravity.CENTER_HORIZONTAL,false);
   if(!label){
    text.setAutoSizeTextTypeUniformWithConfiguration(10,TypeScale.VALUE,1,
      android.util.TypedValue.COMPLEX_UNIT_SP);
   }
   SignalRenderer.usePill(view);
  }
 }

 private void dualConnectivityNative(View grid,List<?> positions)throws ReflectiveOperationException{
  for(Object position:positions){
   View view=(View)child.get(position);
   if(!(view instanceof TextView))continue;
   TextView text=(TextView)view;
   boolean label=labelClass.isInstance(position);
   boolean title=label&&row.getFloat(position)==0&&width.getFloat(position)>=65;
   typographyPreservingLines(text,title?TypeScale.CARD_TITLE:label?TypeScale.LABEL:
      SignalRenderer.isProgressView(text)?TypeScale.SIGNAL_VALUE:TypeScale.VALUE,
      title?ThemePalette.current().primary:label?ThemePalette.current().onSurfaceVariant:text.getCurrentTextColor(),
      title?Gravity.START:text.getGravity(),title);
   if(title)TitleIcon.attach(text,TitleIcon.Kind.ANTENNA);
   if(SignalRenderer.isProgressView(text))SignalRenderer.usePill(text);
  }
 }
 private Object display(Object model,View view,float y,float height,float x,float w)throws ReflectiveOperationException{
  Object position=addDisplayPosition.invoke(model,y,height,x,w);
  child.set(position,view);
  return position;
 }

 private void cellConfiguration(ViewGroup grid,ArrayList<Object> positions,Object model)throws ReflectiveOperationException{
  int rowDp=TypeScale.rowDp(grid.getResources(),19,TypeScale.CONFIG_VALUE);
  sizeGrid(grid,16,12,rowDp,0);
  ConfigurationRows fitting=new ConfigurationRows(grid,rowDp);
  ArrayList<Object> surfaces=new ArrayList<>();
  java.util.HashSet<Integer> secondaryRows=new java.util.HashSet<>();
  for(Object position:positions){
   View view=(View)child.get(position);
   if(!(view instanceof TextView)||!Boolean.FALSE.equals(view.getTag(CONFIG_VALUE_TAG)))continue;
   CharSequence name=((TextView)view).getText();
   if("P-CSCF #1".contentEquals(name)||"P-CSCF #2".contentEquals(name)||"Bands".contentEquals(name))
    secondaryRows.add((int)row.getFloat(position));
  }
  for(Object position:positions){
   View view=(View)child.get(position);
   if(!(view instanceof TextView))continue;
   TextView text=(TextView)view;
   int y=(int)row.getFloat(position);
   float x=column.getFloat(position),w=width.getFloat(position);
   boolean label=Boolean.FALSE.equals(text.getTag(CONFIG_VALUE_TAG));
   if(y==0){
    place(position,0,100);
    typography(text,TypeScale.CONFIG_TITLE, ()->ThemePalette.current().primary,Gravity.START,true);
    TitleIcon.attach(text,TitleIcon.Kind.SETTINGS);
   }else{
    if(y>=18&&w==20)place(position,0,25);
    if(y>=18&&x==21&&w==78)place(position,26,74);
    boolean secondary=secondaryRows.contains(y);
    int size=label?TypeScale.CONFIG_LABEL:secondary?TypeScale.CONFIG_SECONDARY_VALUE:TypeScale.CONFIG_VALUE;
    typography(text,size, ()->label?ThemePalette.current().onSurfaceVariant:ThemePalette.current().onSurface,
       Gravity.CENTER_HORIZONTAL,false);
    if(!label){
     text.setTag(CONFIG_VALUE_TAG,secondary?2:1);
     PaletteBinding.text(text,()->styleConfigurationValue(text));
    }
    if(label&&(y==2||y==4||y==6)){
     View surface=new View(grid.getContext());
     surface.setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_NO);
     PaletteBinding.decoration(surface,()->surface.setBackground(chip(surface,ThemePalette.color(0xff25232e))));
     Object panel=display(model,surface,y+0.07f,1.86f,x+0.65f,w-1.3f);
     fitting.panels.add(panel);
     surfaces.add(panel);
     grid.addView(surface,0);
    }
   }
   text.setBackground(null);
   text.setPaddingRelative(dp(text,2),0,dp(text,2),0);
   text.setSingleLine(false);
   text.setMaxLines(Integer.MAX_VALUE);
   text.setEllipsize(null);
   fitting.add(position,text,y,y==0?1.55f:1f);
  }
  positions.addAll(0,surfaces);
  grid.addOnLayoutChangeListener((v,l,t,r,b,ol,ot,or,ob)->{
   if(r-l!=or-ol||fitting.widthPx==0)fitting.schedule();
  });
 }

 private final class ConfigurationRows {
  final ViewGroup grid;
  final int rowDp;
  final ArrayList<ConfigCell> fields=new ArrayList<>();
  final ArrayList<Object> panels=new ArrayList<>();
  final ArrayList<Integer> panelRows=new ArrayList<>();
  int widthPx;
  boolean scheduled;
  ConfigurationRows(ViewGroup grid,int rowDp){
   this.grid=grid;
   this.rowDp=rowDp;
  }
  void add(Object position,TextView text,int logicalRow,float initialSpan)throws IllegalAccessException{
   span.setFloat(position,initialSpan);
   ConfigCell field=new ConfigCell(position,text,logicalRow,initialSpan,width.getFloat(position));
   fields.add(field);
   text.addTextChangedListener(new android.text.TextWatcher(){
    public void beforeTextChanged(CharSequence s,int start,int count,int after){}
    public void onTextChanged(CharSequence s,int start,int before,int count){
     if(!TextUtils.equals(s,field.content)){
      field.content=s.toString();
      field.measuredWidth=0;
      schedule();
     }
    }
    public void afterTextChanged(android.text.Editable s){}
   });
  }
  void schedule(){
   if(scheduled)return;
   scheduled=true;
   grid.postOnAnimation(this::resize);
  }
  private void resize(){
   scheduled=false;
   int available=grid.getWidth()-dp(grid,32);
   if(available<=0)return;
   widthPx=available;
   float pitch=grid.getResources().getDisplayMetrics().density*rowDp;
   int lastRow=0;
   for(ConfigCell field:fields)lastRow=Math.max(lastRow,field.logicalRow);
   float[] heights=new float[lastRow+1];
   for(ConfigCell field:fields){
    int x=Math.max(1,(int)(available*field.width/100f)-field.text.getTotalPaddingLeft()-field.text.getTotalPaddingRight()-1);
    if(field.measuredWidth!=x){
     field.measuredWidth=x;
     int h=TypeScale.linePixels(field.text);
     if(field.text.getPaint().measureText(field.content)>x||field.content.indexOf('\n')>=0){
      h=android.text.StaticLayout.Builder.obtain(field.content,0,field.content.length(),field.text.getPaint(),x)
        .setIncludePad(false).setBreakStrategy(field.text.getBreakStrategy()).build().getHeight();
     }
     field.needed=Math.max(field.initialSpan,(h+dp(grid,2))/pitch);
    }
    heights[field.logicalRow]=Math.max(heights[field.logicalRow],field.needed);
   }
   float[] starts=new float[heights.length+1];
   for(int i=0;i<heights.length;i++)starts[i+1]=starts[i]+(heights[i]>0?heights[i]:i==1?0.2f:1f);
   boolean changed=false;
   try{
    for(ConfigCell field:fields)changed|=placeRows(field.position,starts[field.logicalRow],heights[field.logicalRow]);
    for(int i=0;i<panels.size();i++){
     Object panel=panels.get(i);
     if(i==panelRows.size())panelRows.add(Math.round(row.getFloat(panel)));
     int y=panelRows.get(i);
     changed|=placeRows(panel,starts[y]+0.07f,starts[y+2]-starts[y]-0.14f);
    }
   }catch(IllegalAccessException ignored){return;}
   if(changed)grid.requestLayout();
  }

  private boolean placeRows(Object position,float y,float h)throws IllegalAccessException{
   if(row.getFloat(position)==y&&span.getFloat(position)==h)return false;
   row.setFloat(position,y);
   span.setFloat(position,h);
   return true;
  }
 }

 private static final class ConfigCell {
  final Object position;
  final TextView text;
  final int logicalRow;
  final float initialSpan,width;
  String content;
  float needed;
  int measuredWidth;
  ConfigCell(Object position,TextView text,int logicalRow,float initialSpan,float width){
   this.position=position;
   this.text=text;
   this.logicalRow=logicalRow;
   this.initialSpan=initialSpan;
   this.width=width;
   content=text.getText().toString();
  }
 }

 static void styleConfigurationValue(View view){
  if(!(view instanceof TextView)||!(view.getTag(CONFIG_VALUE_TAG) instanceof Integer))return;
  TextView text=(TextView)view;
  CharSequence value=text.getText();
  boolean empty=true;
  for(int i=0;i<value.length()&&empty;i++){
   char character=value.charAt(i);
   empty=character=='-'||character=='–'||character=='—'||character=='/'||Character.isWhitespace(character);
  }
  int color=empty?ThemePalette.color(0xff827c8b):
     Integer.valueOf(2).equals(view.getTag(CONFIG_VALUE_TAG))?configSecondaryColor():ThemePalette.current().onSurface;
  if(text.getCurrentTextColor()!=color)text.setTextColor(color);
 }

 private void throughputSummary(View grid,List<?> positions)throws ReflectiveOperationException{
  sizeGrid(grid,12,7,TypeScale.rowDp(grid.getResources(),19,TypeScale.METRICS_TOTAL),1);
  for(Object position:positions){
   View view=(View)child.get(position);
   if(!(view instanceof TextView))continue;
   TextView text=(TextView)view;
   float y=row.getFloat(position),x=column.getFloat(position);
   if(y>=2)row.setFloat(position,y-0.5f);
   if(y==0){
    place(position,0,100);
    span.setFloat(position,1.35f);
    typography(text,TypeScale.CARD_TITLE, ()->ThemePalette.current().primary,Gravity.START,true);
    TitleIcon.attach(text,TitleIcon.Kind.STATS);
    continue;
   }
   int index=x==0?0:x<45?1:x<70?2:3;
   place(position,index==0?0:28+index*24-24,index==0?26:24);
   typography(text,y==2?TypeScale.LABEL:index==0?TypeScale.METRICS_VALUE:TypeScale.METRICS_TOTAL, ()->y==2?ThemePalette.current().onSurfaceVariant:index==0?ThemePalette.current().onSurface:index==1?0xffadd3e6:ThemePalette.current().primary,
     index==0?Gravity.START:Gravity.CENTER_HORIZONTAL,index==0||index==3);
   if(index>0&&y>2)MetricsColors.bindValue(text,true,y!=3);
   if(index==0&&y>2){
    PaletteBinding.decoration(text,()->MetricsColors.themeBackground(text,chip(text,y==3?ThemePalette.current().surfaceContainerHigh:ThemePalette.color(0xff302742))));
    text.setPaddingRelative(dp(text,6),0,dp(text,2),0);
    MetricsColors.bind(text,true);
   }
  }
 }

 private void directionSummary(View grid,List<?> positions,ChartCanvas.Profile profile)throws ReflectiveOperationException{
  sizeGrid(grid,12,7,TypeScale.rowDp(grid.getResources(),19,TypeScale.METRICS_TOTAL),1);
  for(Object position:positions){
   View view=(View)child.get(position);
   if(!(view instanceof TextView))continue;
   TextView text=(TextView)view;
   float y=row.getFloat(position),x=column.getFloat(position);
   if(y==0){
    place(position,0,100);
    span.setFloat(position,1.35f);
    typography(text,TypeScale.CARD_TITLE, ()->ThemePalette.current().primary,Gravity.START,true);
    TitleIcon.attach(text,TitleIcon.Kind.STATS);
    continue;
   }
   row.setFloat(position,y-0.5f);
   boolean label=profile==ChartCanvas.Profile.SA&&x==0;
   boolean uplink=x>=51;
   typography(text,label||y==2?TypeScale.LABEL:TypeScale.METRICS_TOTAL,
      ()->label?ThemePalette.current().onSurfaceVariant:uplink?0xffffb86b:profile==ChartCanvas.Profile.LTE?0xffadd3e6:ThemePalette.current().primary,
      label?Gravity.START:Gravity.CENTER_HORIZONTAL,y==2);
   if(y==2)PaletteBinding.decoration(text,()->MetricsColors.themeBackground(text,chip(text,ThemePalette.current().surfaceContainerHigh)));
   MetricsColors.bind(text,profile!=ChartCanvas.Profile.LTE);
   if(y>2&&!label)MetricsColors.bindValue(text,profile!=ChartCanvas.Profile.LTE,uplink);
  }
 }

 private void nativeGrid(View grid,List<?> positions,String page)throws ReflectiveOperationException{
  boolean graph=page.equals("mb0")||page.equals("h10")||page.equals("ya0");
  boolean matrix=MATRIX.contains(page);
  boolean lte=page.equals("v00")||page.equals("ua0")||page.equals("w00");
  boolean config=page.equals("fb0")||page.equals("z00");
  if(matrix){
   // The card starts 6dp in from the grid edge, with 13dp rounded corners.
   left.invoke(grid,Math.max(gridLeft.getInt(grid),14));
   right.invoke(grid,Math.max(gridRight.getInt(grid),14));
   bottom.invoke(grid,Math.max(gridBottom.getInt(grid),14));
  }else if(!graph)sizeGrid(grid,12,9,TypeScale.rowDp(grid.getResources(),19,TypeScale.METRICS_VALUE),2);
  for(Object position:positions){
   View view=(View)child.get(position);
   if(!(view instanceof TextView))continue;
   TextView text=(TextView)view;
   float y=row.getFloat(position),x=column.getFloat(position),w=width.getFloat(position);
   boolean label=labelClass.isInstance(position);
   boolean title=label&&y==0&&w>=65;
   if(title){
    // Preserve upstream matrix columns and carrier geometry.
    typographyPreservingLines(text,TypeScale.CARD_TITLE, ()->ThemePalette.current().primary,Gravity.START,true);
    text.setBackground(null);
    text.setPaddingRelative(0,0,0,0);
    TitleIcon.attach(text,config?TitleIcon.Kind.SETTINGS:TitleIcon.Kind.STATS);
    fitText(text,13,TypeScale.CARD_TITLE);
   }else{
    int size=label?TypeScale.LABEL:matrix&&!SignalRenderer.isProgressView(text)?TypeScale.VALUE:TypeScale.METRICS_VALUE;
    boolean heading=matrix&&label&&x>=29&&MATRIX_HEADINGS.contains(text.getText().toString());
    int gravity=label&&x==0&&!config?Gravity.START:Gravity.CENTER_HORIZONTAL;
    if(matrix&&!label)typographyPreservingLines(text,size,text.getCurrentTextColor(),gravity,false);
    else typographyPreservingLines(text,size,()->heading?(lte?0xffadd3e6:ThemePalette.current().primary):
       label?ThemePalette.current().onSurfaceVariant:ThemePalette.current().onSurface,gravity,heading);
    fitText(text,10,size);
    if(matrix){
     SignalRenderer.useCompactPill(text);
     if(heading)PaletteBinding.decoration(text,()->text.setBackground(chip(text,ThemePalette.current().surfaceContainerHigh)));
     if(label&&x==0&&y>=5)PaletteBinding.decoration(text,()->text.setForeground(rowRule(text)));
    }
   }
  }
 }

 private static android.graphics.drawable.Drawable rowRule(View view){
  android.graphics.drawable.LayerDrawable rules=new android.graphics.drawable.LayerDrawable(
    new android.graphics.drawable.Drawable[]{new android.graphics.drawable.ColorDrawable(divider())});
  rules.setLayerHeight(0,dp(view,1));
  rules.setLayerGravity(0,Gravity.BOTTOM|Gravity.FILL_HORIZONTAL);
  return rules;
 }

 private static void fitText(TextView text,int min,int max){
  text.setAutoSizeTextTypeUniformWithConfiguration(min,max,1,android.util.TypedValue.COMPLEX_UNIT_SP);
 }

 private void throughputChart(View grid,List<?> positions,ChartCanvas.Profile profile)throws ReflectiveOperationException{
  sizeGrid(grid,14,15,18,1);
  for(Object position:positions){
   View view=(View)child.get(position);
   if(view instanceof TextView){
    row.setFloat(position,0);
    place(position,1,26);
    typography((TextView)view,TypeScale.LABEL, ()->ThemePalette.current().primary,Gravity.START,true);
   }else if(view!=null&&HostProfile.matchesName(view.getClass().getName(),"sv")){
    place(position,0,100);
    DataMetricsLayout.chart(view,profile);
   }
  }
 }

 private static int dp(View view,int value){
  return Math.round(view.getResources().getDisplayMetrics().density*value);
 }

 private void sizeGrid(View grid,int horizontal,int vertical,int height,int spacing)throws ReflectiveOperationException{
  left.invoke(grid,horizontal);
  right.invoke(grid,horizontal);
  top.invoke(grid,vertical);
  bottom.invoke(grid,vertical);
  rowHeight.invoke(grid,height);
  rowDistance.invoke(grid,spacing);
 }

 private void place(Object position,float x,float span)throws IllegalAccessException{
  column.setFloat(position,x);
  width.setFloat(position,span);
 }

 private static void typographyPreservingLines(TextView text,float sp,int color,int gravity,boolean emphasis){
  int maxLines=text.getMaxLines();
  TextUtils.TruncateAt ellipsize=text.getEllipsize();
  typography(text,sp,color,gravity,emphasis);
  text.setMaxLines(maxLines);
  text.setEllipsize(ellipsize);
 }
 private static void typographyPreservingLines(TextView text,float sp,java.util.function.IntSupplier color,int gravity,boolean emphasis){
  typographyPreservingLines(text,sp,color.getAsInt(),gravity,emphasis);
  bindTextColor(text,color);
 }
 static void typography(TextView text,float sp,java.util.function.IntSupplier color,int gravity,boolean emphasis){
  typography(text,sp,color.getAsInt(),gravity,emphasis);
  bindTextColor(text,color);
 }
 private static void bindTextColor(TextView text,java.util.function.IntSupplier color){
  PaletteBinding.text(text,()->MetricsColors.themeTextColor(text,color.getAsInt()));
 }
 static void typography(TextView text,float sp,int color,int gravity,boolean emphasis){
  text.setTag(TEXT_TAG,Boolean.TRUE);
  text.setFontFeatureSettings("tnum");
  text.setTextSize(sp);
  text.setTextColor(color);
  text.setGravity(Gravity.CENTER_VERTICAL|gravity);
  ThemeFonts.apply(text,emphasis);
  text.setMaxLines(1);
  text.setEllipsize(TextUtils.TruncateAt.END);
  text.setIncludeFontPadding(false);
 }

 private static final class TableRules extends android.graphics.drawable.Drawable {
  private final android.graphics.Paint paint=new android.graphics.Paint();
  private final float density,inset,padding,height,pitch;

  TableRules(View view,int horizontal,int vertical,int rowHeight,int spacing){
   density=view.getResources().getDisplayMetrics().density;
   inset=horizontal*density;
   padding=vertical*density;
   height=rowHeight*density;
   pitch=(rowHeight+spacing)*density;
   paint.setStrokeWidth(density);
  }
  @Override public void draw(android.graphics.Canvas canvas){
   paint.setColor(ThemePalette.color(0x662e2d38));
   android.graphics.Rect b=getBounds();
   float end=b.bottom-padding-height;
   for(float y=b.top+padding+6*pitch-height/2-2.5f*density;y<=end;y+=4*pitch)
    canvas.drawLine(b.left+inset,y,b.right-inset,y,paint);
  }
  @Override public void setAlpha(int alpha){paint.setAlpha(alpha);invalidateSelf();}
  @Override public void setColorFilter(android.graphics.ColorFilter filter){paint.setColorFilter(filter);invalidateSelf();}
  @Override public int getOpacity(){return android.graphics.PixelFormat.TRANSLUCENT;}
 }

 private static GradientDrawable chip(View view,int color){
  GradientDrawable background=new GradientDrawable();
  background.setColor(color);
  background.setCornerRadius(8*view.getResources().getDisplayMetrics().density);
  return background;
 }
}
