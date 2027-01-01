package com.nsgm3;

import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.EditText;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import android.widget.TextView;

// IDs refer to the supported host APK, not this module's resource table.
@android.annotation.SuppressLint("ResourceType")
final class M3ThemeHelper implements ViewTreeObserver.OnGlobalLayoutListener,
    ViewTreeObserver.OnScrollChangedListener,View.OnAttachStateChangeListener {
 // Private keyed tags leave the host's ordinary row and fragment tags intact.
 private static final int STYLE_PALETTE_TAG=0x7e4d33d1,WARNING_TAG=0x7e4d33d2;
 private static final int WATCHER_TAG=0x7e4d3301,STYLE_TAG=0x7e4d3302,ROW_DRAWABLES_TAG=0x7e4d3303,LABEL_TAG=0x7e4d3304;
 private static final int PLAIN=1,CONTENT=2,CHROME=3,SCROLLER=4,ROW=5,ALT_ROW=6,BADGE=7,HEADER=8,PANEL=9,TONAL=10,SECTION=11,SUMMARY=12,SUMMARY_CONTENT=13,SUMMARY_TEXT=14,PLAYBACK_ICON=15,PLAYBACK_TIME=16,PLAYBACK_BODY=17,TOOLBAR_TITLE=18,TOOLBAR_SUBTITLE=19,TOOLBAR_ICON=20,EDGE_HEADER=21,EDGE_DRAWER=22,DRAWER_SURFACE=23,MESSAGE_LIST=24,APP_SECTION=25,TEST_SURFACE=26,TEST_ICON=27;
 private static final int MESSAGES_TAG=0x7e4d3330;
 private final View root;
 private final float density;
 private final boolean dialog;
 private final boolean auxiliary;
 private Window secondaryWindow,ownerWindow;
 private final WindowChrome windowChrome;
 private final int[] rootLocation=new int[2],toolbarLocation=new int[2];
 private final SparseArray<String> names=new SparseArray<>();
 private ViewTreeObserver observer;
 private boolean queued,detailOnly,preDrawQueued;
 private final ViewTreeObserver.OnPreDrawListener beforeDraw=()->{
  if(preDrawQueued){preDrawQueued=false;
   if(observer!=null&&observer.isAlive())observer.removeOnPreDrawListener(beforeDrawListener());
   refresh();
  }
  return true; // Never suppress a frame or hide a native view.
 };
 private ViewTreeObserver.OnPreDrawListener beforeDrawListener(){return beforeDraw;}
 private static final WeakRegistry<M3ThemeHelper> WINDOWS=new WeakRegistry<>();
 private int paletteRevision=-1;
 private final Runnable restyle=this::refresh;
 static void paletteChanged(){
  for(M3ThemeHelper window:WINDOWS.live())window.refresh();
  MetricsColors.paletteChanged();
 }
 private void refresh(){
  queued=false;
  if(root.isAttachedToWindow())try{
   boolean changed=paletteRevision!=ThemePalette.revision();
   paletteRevision=ThemePalette.revision();
   if(auxiliary){
    if(secondaryWindow!=null)SecondarySurfaces.updateWindow(secondaryWindow,dialog);
    SecondarySurfaces.walk(root);
    return;
   }
   if(changed&&ownerWindow!=null&&windowChrome==null){
    ownerWindow.setBackgroundDrawable(new ColorDrawable(ThemePalette.current().surface));
    ownerWindow.setStatusBarColor(ThemePalette.current().surfaceContainer);
   }
   if(detailOnly)TweaksCompat.walkExtras(root);else walk(root,0,false,false,false);
   int drawerId=root.getResources().getIdentifier("navigation_drawer","id",root.getContext().getPackageName());
   View drawer=drawerId==0?null:root.findViewById(drawerId);
   if(drawer==null)drawer=root.findViewById(0x7f090202);
   SecondarySurfaces.drawer(drawer);
   updateWindowChrome();
  }catch(RuntimeException error){android.util.Log.w("NSGM3","View styling interrupted",error);}
 };

 static void attachPopup(View root){
  if(root.getTag(WATCHER_TAG)!=null)return;
  M3ThemeHelper watcher=new M3ThemeHelper(root,true,false);
  root.setTag(WATCHER_TAG,watcher);root.addOnAttachStateChangeListener(watcher);
  WINDOWS.add(watcher);
  SecondarySurfaces.popup(root);
  if(root.isAttachedToWindow())watcher.onViewAttachedToWindow(root);
 }
 static void attach(Window window,boolean dialog,boolean advanced){
  View decor=window.getDecorView();
  if(decor.getTag(WATCHER_TAG) instanceof M3ThemeHelper){
   M3ThemeHelper existing=(M3ThemeHelper)decor.getTag(WATCHER_TAG);
   if(existing.auxiliary)SecondarySurfaces.updateWindow(window,dialog);
   return;
  }
  M3ThemeHelper watcher=new M3ThemeHelper(decor,dialog,advanced);
  decor.setTag(WATCHER_TAG,watcher);watcher.ownerWindow=window;
  WINDOWS.add(watcher);
  decor.addOnAttachStateChangeListener(watcher);
  window.setBackgroundDrawable(dialog?watcher.rounded(ThemePalette.current().surfaceContainer,20):
    watcher.windowChrome!=null?watcher.windowChrome:new ColorDrawable(ThemePalette.current().surface));
  if(watcher.auxiliary){watcher.secondaryWindow=window;SecondarySurfaces.window(window,dialog);MaterialMotion.window(window,dialog);}
  if(watcher.windowChrome!=null){
   // NSG's DrawerLayout keeps its existing fitSystemWindows dispatch and safe areas.
   window.setStatusBarColor(Color.TRANSPARENT);
   window.setNavigationBarColor(Color.TRANSPARENT);
   window.setStatusBarContrastEnforced(false);
   if(android.os.Build.VERSION.SDK_INT>=30){
    android.view.WindowInsetsController insets=window.getInsetsController();
    if(insets!=null)insets.setSystemBarsAppearance(0,
      android.view.WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS|
      android.view.WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS);
   }
  }else if(!dialog&&!watcher.auxiliary)window.setStatusBarColor(ThemePalette.current().surfaceContainer);
  if(decor.isAttachedToWindow())watcher.onViewAttachedToWindow(decor);
 }

 private M3ThemeHelper(View root,boolean dialog,boolean advanced){
  this.root=root;
  this.dialog=dialog;
  auxiliary=dialog||(!advanced&&!root.getContext().getClass().getName().equals("com.qtrun.nsg.NormalActivity"));
  windowChrome=advanced&&!dialog?new WindowChrome():null;
  density=root.getResources().getDisplayMetrics().density;
 }

 @Override public void onViewAttachedToWindow(View view){
  observer=view.getViewTreeObserver();
  observer.addOnGlobalLayoutListener(this);
  observer.addOnScrollChangedListener(this);
  if(auxiliary){refresh();beforeFirstDraw();}else schedule();
 }
 @Override public void onViewDetachedFromWindow(View view){
  if(observer!=null&&observer.isAlive()){
   observer.removeOnGlobalLayoutListener(this);
   observer.removeOnScrollChangedListener(this);
   observer.removeOnPreDrawListener(beforeDraw);
  }
  observer=null;
  view.removeCallbacks(restyle);
  queued=false;preDrawQueued=false;
 }
 @Override public void onGlobalLayout(){if(auxiliary)beforeFirstDraw();else schedule();}
 @Override public void onScrollChanged(){if(!auxiliary)schedule();}
 private void beforeFirstDraw(){
  if(preDrawQueued||observer==null||!observer.isAlive())return;
  preDrawQueued=true;observer.addOnPreDrawListener(beforeDraw);
 }

 private void schedule(){
  if(queued)return;
  queued=true;
  // Batch scroll/layout notifications. Text-only redraws need no hierarchy discovery.
  root.postDelayed(restyle,80);
 }

 private void updateWindowChrome(){
  if(android.os.Build.VERSION.SDK_INT<30)return;
  if(windowChrome==null)return;
  View toolbar=root.findViewById(0x7f090302);
  if(toolbar==null||!name(toolbar).equals("toolbar")){
   int id=root.getResources().getIdentifier("toolbar","id",root.getContext().getPackageName());
   toolbar=root.findViewById(id);
  }
  if(toolbar==null||!toolbar.isLaidOut())return;
  android.view.WindowInsets insets=root.getRootWindowInsets();
  if(insets==null)return;
  int safeTop=insets.getInsetsIgnoringVisibility(android.view.WindowInsets.Type.statusBars()|
     android.view.WindowInsets.Type.displayCutout()).top;
  root.getLocationInWindow(rootLocation);
  toolbar.getLocationInWindow(toolbarLocation);
  windowChrome.update(root.getResources().getDisplayMetrics().density,
     Math.max(safeTop,toolbarLocation[1]-rootLocation[1]+toolbar.getHeight()));
 }

 private String name(View view){
  int id=view.getId();
  if(id==View.NO_ID)return "";
  String result=names.get(id);
  if(result==null){
   try{result=view.getResources().getResourceEntryName(id);}
   catch(Resources.NotFoundException ignored){result="";}
   names.put(id,result);
  }
  return result;
 }

 private void walk(View view,int rowStyle,boolean technical,boolean snapshot,boolean toolbar){
  if(view.getVisibility()!=View.VISIBLE)return;
  PaletteBinding.refresh(view);
  TweaksCompat.style(view);
  String id=name(view);
  String type=view.getClass().getName();
  boolean indicator=type.equals("com.qtrun.widget.viewpagerindicator.CirclePageIndicator");
  boolean tabs=type.equals("com.google.android.material.tabs.TabLayout");
  boolean list=view instanceof AbsListView||type.equals("androidx.recyclerview.widget.RecyclerView")
    ||type.endsWith(".RecyclerView");
  boolean dataList=id.equals("list_ca")||id.equals("list_1")||id.equals("list_2")||id.equals("list_lte");
  boolean themedText=Boolean.TRUE.equals(view.getTag(TelemetryLayouts.TEXT_TAG));
  boolean table=Boolean.TRUE.equals(view.getTag(CellTableLayout.SECTION_TAG));
  int role=rowStyle!=0?rowStyle:PLAIN;
  if(windowChrome!=null&&(id.equals("toolbar")||type.equals("com.google.android.material.appbar.AppBarLayout")))role=EDGE_HEADER;
  else if(windowChrome!=null&&type.equals("androidx.drawerlayout.widget.DrawerLayout"))role=EDGE_DRAWER;
  else if(id.equals("navigation_drawer")||type.equals("com.google.android.material.navigation.NavigationView"))role=DRAWER_SURFACE;
  else if(Boolean.TRUE.equals(view.getTag(MESSAGES_TAG)))role=MESSAGE_LIST;
  else if(id.equals("fragment_preference"))role=APP_SECTION;
  else if(toolbar&&view instanceof android.widget.ImageView)role=TOOLBAR_ICON;
  else if(toolbar&&view instanceof TextView&&view.getParent() instanceof View
       &&name((View)view.getParent()).equals("toolbar"))
   role=toolbarTextRole((TextView)view);
  else if(id.equals("snapshot_header"))role=SUMMARY;
  else if(snapshot&&view instanceof TextView)role=SUMMARY_TEXT;
  else if(snapshot&&(view instanceof ScrollView||HostProfile.matchesName(type,"ah0")))role=SUMMARY_CONTENT;
  else if(id.equals("playback_art")&&view instanceof android.widget.ImageView)role=PLAYBACK_ICON;
  else if(id.equals("description")&&view instanceof TextView&&isPlaybackTime(view))role=PLAYBACK_TIME;
  else if(id.equals("playback_control_fragment_id"))role=PLAYBACK_BODY;
  else if(id.equals("testcase_control_fragment_id"))role=TEST_SURFACE;
  else if(id.equals("testcase_control_fragment_container"))role=CONTENT;
  else if(id.equals("testcase_art")||id.equals("testcase_close")||id.equals("start_stop"))role=TEST_ICON;
  else if(table||themedText)role=PLAIN;
  else if(indicator||tabs||id.equals("toolbar")||id.equals("action_bar")||id.equals("action_bar_container"))role=CHROME;
  else if(dataList||HostProfile.matchesName(type,"ah0")||id.equals("playback_control_fragment_container"))role=PANEL;
  else if(id.equals("playback_reward_500ms")||id.equals("playback_forward_500ms"))role=TONAL;
  else if(list||view instanceof ScrollView||view instanceof HorizontalScrollView)role=SCROLLER;
  else if(view.getId()==android.R.id.content&&!dialog)role=CONTENT;
  else if(id.equals("tv_type"))role=BADGE;
  else if(id.equals("status_title"))role=HEADER;
  else if(!themedText&&Boolean.TRUE.equals(view.getTag(LABEL_TAG)))role=SECTION;
  else if(id.equals("tvRowBand")||id.equals("tvBand"))role=BADGE;

  if(role==DRAWER_SURFACE){SecondarySurfaces.drawer(view);return;}
  if(role==TOOLBAR_TITLE||role==TOOLBAR_SUBTITLE)toneToolbarStatus((TextView)view);
  Object last=view.getTag(STYLE_TAG);
  int revision=ThemePalette.revision();
  boolean recolor=!Integer.valueOf(revision).equals(view.getTag(STYLE_PALETTE_TAG));
  if(!(last instanceof Integer)||((Integer)last)!=role||recolor){
   apply(view,role,id,technical,last==null,recolor&&last!=null);
   view.setTag(STYLE_TAG,role);
   view.setTag(STYLE_PALETTE_TAG,revision);
   if(role==CHROME&&(indicator||tabs)){
    if(indicator)background(view,new ColorDrawable(ThemePalette.current().surface));
    styleIndicator(view,indicator);
   }
   if(id.equals("seekBarPlay")&&view instanceof android.widget.SeekBar)stylePlayback((android.widget.SeekBar)view);
  }
  if(view instanceof ViewGroup){
   ViewGroup group=(ViewGroup)view;
   boolean containsData=technical||dataList||role==PANEL||role==DRAWER_SURFACE||role==MESSAGE_LIST||role==APP_SECTION;
   int first=view instanceof AbsListView?((AbsListView)view).getFirstVisiblePosition():0;
   for(int i=0;i<group.getChildCount();i++){
    View child=group.getChildAt(i);
    int childRole=(dataList||role==MESSAGE_LIST)&&!table&&child instanceof ViewGroup
      ?((first+i)%2==0?ROW:ALT_ROW):0;
    walk(child,childRole,containsData,snapshot||role==SUMMARY,toolbar||id.equals("toolbar"));
   }
  }
 }

 private int toolbarTextRole(TextView view){
  Object previous=view.getTag(STYLE_TAG);
  if(Integer.valueOf(TOOLBAR_TITLE).equals(previous))return TOOLBAR_TITLE;
  if(Integer.valueOf(TOOLBAR_SUBTITLE).equals(previous))return TOOLBAR_SUBTITLE;
  // Classify the original AppCompat toolbar text, before applying the theme size.
  return view.getTextSize()>=TypeScale.sp(view.getResources(),20)?TOOLBAR_TITLE:TOOLBAR_SUBTITLE;
 }

 private static void toneToolbarStatus(TextView text){
  int old=text.getCurrentTextColor();
  if(old!=ThemePalette.color(0xffffb4ab)&&Color.red(old)>150&&Color.red(old)>Color.green(old)+55&&Color.red(old)>Color.blue(old)+35)
   text.setTextColor(ThemePalette.color(0xffffb4ab));
 }

 private void apply(View view,int role,String id,boolean technical,boolean first,boolean recolor){
  switch(role){
   case EDGE_DRAWER:
    try{
     view.getClass().getMethod("setStatusBarBackgroundColor",int.class).invoke(view,Color.TRANSPARENT);
    }catch(ReflectiveOperationException|RuntimeException ignored){}
    break;
   case DRAWER_SURFACE:
    background(view,new ColorDrawable(ThemePalette.current().surfaceContainer));
    break;
   case MESSAGE_LIST:
    background(view,new InsetDrawable(rounded(ThemePalette.current().surfaceContainer,16),dp(4),0,dp(4),dp(4)));
    ((android.widget.ListView)view).setDivider(new ColorDrawable(ThemePalette.current().outlineVariant));
    ((android.widget.ListView)view).setDividerHeight(dp(1));
    break;
   case EDGE_HEADER:
    background(view,null);
    view.setElevation(0);
    break;
   case TOOLBAR_TITLE:
   case TOOLBAR_SUBTITLE:
    TextView toolbarText=(TextView)view;
    ThemeFonts.apply(toolbarText,role==TOOLBAR_TITLE);
    toolbarText.setTextSize(role==TOOLBAR_TITLE?TypeScale.TOOLBAR_TITLE:TypeScale.TOOLBAR_SUBTITLE);
    toolbarText.setIncludeFontPadding(false);
    break;
   case TOOLBAR_ICON:
    android.widget.ImageView toolbarIcon=(android.widget.ImageView)view;
    toolbarIcon.setImageTintList(new android.content.res.ColorStateList(
       new int[][]{new int[]{-android.R.attr.state_enabled},new int[0]},
       new int[]{ThemePalette.current().onSurfaceVariant,ThemePalette.current().primary}));
    if(toolbarIcon.isEnabled())toolbarIcon.setColorFilter(ThemePalette.current().primary);
    break;
   case SUMMARY:
    clearSnapshotBacking(view);
    background(view,panel());
    view.setPaddingRelative(dp(7),dp(5),dp(7),dp(5));
    view.setElevation(0);
    break;
   case SUMMARY_CONTENT:
    background(view,null);
    ((ViewGroup)view).setClipToPadding(false);
    view.setElevation(0);
    break;
   case SUMMARY_TEXT:
    TextView signal=(TextView)view;
    boolean label=Boolean.FALSE.equals(signal.getTag(LABEL_TAG));
    boolean pill=SignalRenderer.isProgressView(signal);
    TelemetryLayouts.typography(signal,label?TypeScale.SMALL_LABEL:pill?TypeScale.SIGNAL_VALUE:TypeScale.SUMMARY_VALUE,
       label?ThemePalette.current().onSurfaceVariant:ThemePalette.current().onSurface,android.view.Gravity.CENTER_HORIZONTAL,!label&&!pill);
    if(!label)SignalRenderer.usePill(signal);
    break;
   case TEST_SURFACE:
    background(view,rounded(ThemePalette.current().surfaceContainer,12));view.setElevation(0);
    break;
   case TEST_ICON:
    if(view instanceof android.widget.ImageView)((android.widget.ImageView)view).setImageTintList(
      new android.content.res.ColorStateList(new int[][]{{-android.R.attr.state_enabled},{}},new int[]{ThemePalette.current().onSurfaceVariant,ThemePalette.current().primary}));
    break;
   case PLAYBACK_BODY:
    view.setPaddingRelative(dp(12),dp(7),dp(12),dp(9));
    break;
   case PLAYBACK_ICON:
    android.widget.ImageView icon=(android.widget.ImageView)view;
    background(icon,new InsetDrawable(tonal(ThemePalette.current().primary),dp(4),dp(4),dp(4),dp(4)));
    icon.setImageTintList(android.content.res.ColorStateList.valueOf(ThemePalette.current().onPrimary));
    icon.setPadding(dp(13),dp(13),dp(13),dp(13));
    sizePlaybackButton(icon,48,6);
    break;
   case PLAYBACK_TIME:
    TextView time=(TextView)view;
    TelemetryLayouts.typography(time,TypeScale.PLAYBACK_TIME,ThemePalette.current().onSurface,android.view.Gravity.END,true);
    time.setPaddingRelative(dp(5),0,dp(2),0);
    break;
   case CONTENT:
   case SCROLLER:
    background(view,role==CONTENT&&windowChrome!=null?null:new ColorDrawable(ThemePalette.current().surface));
    break;
   case CHROME:
    LayerDrawable line=new LayerDrawable(new Drawable[]{new ColorDrawable(ThemePalette.current().surfaceContainer),new ColorDrawable(ThemePalette.current().outlineVariant)});
    line.setLayerHeight(1,dp(1));
    line.setLayerGravity(1,android.view.Gravity.BOTTOM|android.view.Gravity.FILL_HORIZONTAL);
    background(view,line);
    view.setElevation(0);
    break;
   case PANEL:
    background(view,new InsetDrawable(panel(),dp(6),dp(4),dp(6),dp(4)));
    if(view instanceof AbsListView||id.equals("playback_control_fragment_container")){
     view.setPaddingRelative(Math.max(view.getPaddingStart(),dp(12)),
        Math.max(view.getPaddingTop(),dp(12)),Math.max(view.getPaddingEnd(),dp(12)),
        Math.max(view.getPaddingBottom(),dp(12)));
     if(view instanceof android.widget.ListView){
      ((android.widget.ListView)view).setDivider(new ColorDrawable(ThemePalette.current().outlineVariant));
      ((android.widget.ListView)view).setDividerHeight(dp(1));
     }
    }
    view.setElevation(0);
    break;
   case SECTION:
    background(view,new InsetDrawable(round(ThemePalette.current().surfaceContainerHigh,8),dp(2),dp(1),dp(2),dp(1)));
    break;
   case TONAL:
    view.setBackgroundTintList(null);
    background(view,new InsetDrawable(tonal(ThemePalette.current().primary),0,dp(5),0,dp(5)));
    sizePlaybackButton(view,48,id.equals("playback_forward_500ms")?4:6);
    if(view instanceof TextView){
     TextView control=(TextView)view;
     control.setTextSize(TypeScale.BUTTON);
     ThemeFonts.apply(control,true);
     control.setMinWidth(0);
     control.setPaddingRelative(dp(12),0,dp(12),0);
    }
    view.setElevation(0);
    break;
   case ROW:
   case ALT_ROW:
    Drawable[] rows=(Drawable[])view.getTag(ROW_DRAWABLES_TAG);
    if(rows==null){
     rows=new Drawable[]{new ColorDrawable(Color.TRANSPARENT),
        new InsetDrawable(round(ThemePalette.current().surfaceContainerHigh,8),dp(8),dp(1),dp(8),dp(1))};
     view.setTag(ROW_DRAWABLES_TAG,rows);
    }
    background(view,rows[role==ROW?0:1]);
    break;
   case BADGE:
    background(view,rounded(ThemePalette.current().surfaceContainerHigh,8));
    break;
   case HEADER:
    background(view,rounded(ThemePalette.current().surfaceContainer,16));
    view.setElevation(0);
    break;
   default:
    break;
  }
  if(view instanceof TextView&&(first||recolor)&&!Boolean.TRUE.equals(view.getTag(TelemetryLayouts.TEXT_TAG))){
   TextView text=(TextView)view;
   if(role==TOOLBAR_TITLE||role==TOOLBAR_SUBTITLE)return;
   if(technical||role==HEADER||role==SECTION)ThemeFonts.apply(text,role==HEADER||role==SECTION);
   else text.setFontFeatureSettings("tnum");
   if(text instanceof EditText)return;
   int old=text.getCurrentTextColor();
   int red=Color.red(old),green=Color.green(old),blue=Color.blue(old);
   if(first)view.setTag(WARNING_TAG,red>150&&red>green+55&&red>blue+35);
   boolean warning=Boolean.TRUE.equals(view.getTag(WARNING_TAG));
   int color;
   if(role==TONAL)color=ThemePalette.current().onPrimary;
   else if(role==HEADER||role==SECTION||id.equals("tvBand")||id.equals("tvRowBand")||id.equals("tv_bandwidth")||id.equals("action_bar_title")||id.equals("header_title"))color=ThemePalette.current().primary;
   else if(warning)color=ThemePalette.color(0xffffb4ab);
   else if(role==BADGE||Boolean.FALSE.equals(view.getTag(LABEL_TAG))||id.endsWith("_label")||id.equals("action_bar_subtitle"))color=ThemePalette.current().onSurfaceVariant;
   else color=ThemePalette.current().onSurface;
   if(text.isEnabled()&&(role==TONAL||technical||!text.getTextColors().isStateful()))text.setTextColor(color);
  }
 }

 /** Bind before ListView measures scrap rows; post-layout typography is too late for wrap_content. */
 static void bindMessageRow(View row,ViewGroup parent,int position){
  if(!(parent instanceof android.widget.ListView)||!Boolean.TRUE.equals(parent.getTag(MESSAGES_TAG)))return;
  // One synchronous pass only: no listeners, retained owners, selection or height overrides.
  new M3ThemeHelper(row,false,false).walk(row,position%2==0?ROW:ALT_ROW,true,false,false);
 }

 static void markMessagePage(View page){
  View list=page.findViewById(android.R.id.list);
  if(list instanceof android.widget.ListView)list.setTag(MESSAGES_TAG,Boolean.TRUE);
 }

 static void styleMessageDetail(View content){
  if(content==null||content.getTag(WATCHER_TAG)!=null)return;
  M3ThemeHelper style=new M3ThemeHelper(content,true,false);
  content.setTag(WATCHER_TAG,style);
  background(content,style.rounded(ThemePalette.current().surfaceContainer,20));
  style.detailOnly=true;
  content.addOnAttachStateChangeListener(style);
  if(content.isAttachedToWindow())style.onViewAttachedToWindow(content);
  // Preserve the decoder text's font and the host's popup anchor, size and click targets.
 }

 static void markLabel(TextView label,boolean heading){
  label.setTag(LABEL_TAG,Boolean.valueOf(heading));
 }

 private static void clearSnapshotBacking(View header){
  if(!(header.getParent() instanceof android.widget.RelativeLayout))return;
  View shell=(View)header.getParent();
  if(!(shell.getParent() instanceof View))return;
  View card=(View)shell.getParent();
  Class<?> type=card.getClass();
  if(!type.getName().equals("androidx.cardview.widget.CardView"))return;
  try{
   type.getMethod("setCardBackgroundColor",int.class).invoke(card,Color.TRANSPARENT);
   type.getMethod("setCardElevation",float.class).invoke(card,0f);
  }catch(ReflectiveOperationException|RuntimeException ignored){ /* The summary retains its own surface. */ }
 }

 private static boolean isPlaybackTime(View view){
  return view.getParent() instanceof View&&((View)view.getParent()).getParent() instanceof View
     &&((View)((View)view.getParent()).getParent()).getId()==0x7f09023c;
 }

 private Drawable tonal(int fill){
  return new android.graphics.drawable.RippleDrawable(
    android.content.res.ColorStateList.valueOf(ThemePalette.color(0x33381e72)),rounded(fill,12),null);
 }

 private void sizePlaybackButton(View view,int height,int gap){
  if(!(view.getLayoutParams() instanceof android.widget.LinearLayout.LayoutParams))return;
  android.widget.LinearLayout.LayoutParams params=(android.widget.LinearLayout.LayoutParams)view.getLayoutParams();
  params.height=dp(height);
  if(view instanceof android.widget.ImageView)params.width=dp(height);
  params.setMarginEnd(dp(gap));
  view.setLayoutParams(params);
 }

 private static void stylePlayback(android.widget.SeekBar playback){
  android.content.res.ColorStateList accent=android.content.res.ColorStateList.valueOf(ThemePalette.current().primary);
  playback.setProgressTintList(accent);
  playback.setThumbTintList(accent);
  playback.setProgressBackgroundTintList(android.content.res.ColorStateList.valueOf(ThemePalette.current().outlineVariant));
 }

 private void styleIndicator(View view,boolean circle){
  try{
   String method=circle?"setFillColor":"setSelectedTabIndicatorColor";
   view.getClass().getMethod(method,int.class).invoke(view,ThemePalette.current().primary);
   if(circle)view.getClass().getMethod("setRadius",float.class).invoke(view,3f*density);
   else view.getClass().getMethod("setTabTextColors",int.class,int.class).invoke(view,ThemePalette.current().onSurfaceVariant,ThemePalette.current().primary);
  }catch(ReflectiveOperationException|RuntimeException ignored){ /* Other host widgets retain their indicator. */ }
 }

 private int dp(int value){return Math.max(1,Math.round(value*density));}
 private GradientDrawable panel(){
  return cardSurface(density);
 }
 static GradientDrawable cardSurface(float density){
  GradientDrawable surface=new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,
     new int[]{ThemePalette.color(0xff22212c),ThemePalette.color(0xff1c1b24)});
  surface.setCornerRadius(13*density);
  surface.setStroke(Math.max(1,Math.round(density*0.5f)),ThemePalette.color(0xff282631));
  return surface;
 }
 private GradientDrawable rounded(int fill,int radius){
  GradientDrawable shape=round(fill,radius);
  shape.setStroke(dp(1),ThemePalette.current().outlineVariant);
  return shape;
 }
 private GradientDrawable round(int fill,int radius){
  GradientDrawable shape=new GradientDrawable();
  shape.setColor(fill);
  shape.setCornerRadius(dp(radius));

  return shape;
 }

 static void background(View view,Drawable replacement){
  int start=view.getPaddingStart(),top=view.getPaddingTop(),end=view.getPaddingEnd(),bottom=view.getPaddingBottom();
  view.setBackground(replacement);
  view.setPaddingRelative(start,top,end,bottom);
 }
}
