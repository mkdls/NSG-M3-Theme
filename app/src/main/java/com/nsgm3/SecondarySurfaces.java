package com.nsgm3;


import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsetsController;
import android.widget.*;

/** Shared MD3 presentation for auxiliary windows. Never replaces host views or listeners. */
final class SecondarySurfaces {
 private static final int TAG=0x7e4d3381,ROW_TAG=0x7e4d3382,NEUTRAL_TAG=0x7e4d3383,TOOLBAR_ROLE_TAG=0x7e4d3384;
 private static final int[][] STATES={{-android.R.attr.state_enabled},{android.R.attr.state_checked},{}};
 // One NSG-only palette. Never changes UiModeManager or persisted host preferences.
 private static Palette cached;
 private static int cachedRevision=-1;
 private static Palette palette(View view){if(cached==null||cachedRevision!=ThemePalette.revision()){cached=new Palette(ThemePalette.current().primary);cachedRevision=ThemePalette.revision();}return cached;}
 static int background(View view){return palette(view).background;}
 static void popup(View root){Palette p=palette(root);root.setBackgroundColor(Color.TRANSPARENT);root.setClipToOutline(false);walk(root,p,false,false);TweaksCompat.walkExtras(root);}
 private static final int WINDOW_PALETTE_TAG=0x7e4d3385,DIALOG_TAG=0x7e4d33a0;
 static void updateWindow(Window window,boolean dialog){
  if(window==null)return;
  Palette p=palette(window.getDecorView());
  if(window.getDecorView().getTag(WINDOW_PALETTE_TAG)!=p)window(window,dialog);
  else systemBars(window,p);
 }
 static void window(Window window,boolean dialog){
  Palette p=palette(window.getDecorView());
  window.getDecorView().setTag(WINDOW_PALETTE_TAG,p);
  window.getDecorView().setTag(DIALOG_TAG,dialog);
  window.setBackgroundDrawable(shape(dialog?p.surface:p.background,dialog?28:0,window.getDecorView()));
  if(!dialog){window.setStatusBarColor(p.background);window.setNavigationBarColor(p.background);}
  else window.setElevation(dp(window.getDecorView(),6));
  window.getDecorView().setForceDarkAllowed(false);
  window.setNavigationBarContrastEnforced(false);
  window.setStatusBarContrastEnforced(false);
  systemBars(window,p);
 }
 private static void systemBars(Window window,Palette p){
  if(Build.VERSION.SDK_INT>=30){
   WindowInsetsController c=window.getInsetsController();
   int mask=WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS|WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS;
   int appearance=0;
   if(c!=null&&(c.getSystemBarsAppearance()&mask)!=appearance)c.setSystemBarsAppearance(appearance,mask);
  }else{
   int mask=View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR|View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
   int flags=window.getDecorView().getSystemUiVisibility();
   window.getDecorView().setSystemUiVisibility(flags&~mask);
  }
 }
 private static final class Palette {
  final int background,surface,text,secondary,primary,outline,container,disabled,pressed,selected;
  final ColorStateList labels,secondaryLabels,checks,thumbs,tracks;
  Palette(int primary){
   this.primary=primary;
   background=ThemePalette.current().surface;
   surface=ThemePalette.current().surfaceContainer;
   text=ThemePalette.current().onSurface;secondary=ThemePalette.current().onSurfaceVariant;
   outline=ThemePalette.current().outline;disabled=ThemePalette.color(0xff77717e);
   container=mix(background,primary,0.10f);
   selected=mix(background,primary,0.20f);
   pressed=Color.argb(38,Color.red(primary),Color.green(primary),Color.blue(primary));
   labels=new ColorStateList(new int[][]{{-android.R.attr.state_enabled},{}},new int[]{disabled,text});
   secondaryLabels=new ColorStateList(new int[][]{{-android.R.attr.state_enabled},{}},new int[]{disabled,secondary});
   checks=new ColorStateList(STATES,new int[]{disabled,primary,outline});
   thumbs=new ColorStateList(STATES,new int[]{disabled,ThemePalette.color(0xff35272f),secondary});
   tracks=new ColorStateList(STATES,new int[]{mix(background,outline,.25f),primary,mix(background,outline,.55f)});
  }
 }
 static void drawer(View view){
  if(view==null)return;
  if(view.getTag(0x7e4d3394)==null){DrawerBinding binding=new DrawerBinding(view);view.setTag(0x7e4d3394,binding);binding.attach();}
  drawer(view,palette(view),true);
 }
 /** Only visible drawer labels are checked before draw; telemetry is never traversed here. */
 private static final class DrawerBinding implements android.view.ViewTreeObserver.OnPreDrawListener,
     android.view.ViewTreeObserver.OnGlobalLayoutListener,View.OnAttachStateChangeListener {
  final View root;final java.util.ArrayList<TextView> labels=new java.util.ArrayList<>();
  android.view.ViewTreeObserver observer;boolean dirty=true;
  DrawerBinding(View root){this.root=root;root.addOnAttachStateChangeListener(this);}
  void attach(){if(!root.isAttachedToWindow()||observer!=null)return;observer=root.getViewTreeObserver();observer.addOnPreDrawListener(this);observer.addOnGlobalLayoutListener(this);}
  void collect(View view){if(view instanceof TextView)labels.add((TextView)view);if(view instanceof ViewGroup){ViewGroup g=(ViewGroup)view;for(int i=0;i<g.getChildCount();i++)collect(g.getChildAt(i));}}
  @Override public boolean onPreDraw(){if(root.isShown()){if(dirty){labels.clear();collect(root);dirty=false;}Palette p=palette(root);for(TextView label:labels)drawer(label,p,false);}return true;}
  @Override public void onGlobalLayout(){dirty=true;}
  @Override public void onViewAttachedToWindow(View view){dirty=true;attach();}
  @Override public void onViewDetachedFromWindow(View view){if(observer!=null&&observer.isAlive()){observer.removeOnPreDrawListener(this);observer.removeOnGlobalLayoutListener(this);}observer=null;labels.clear();dirty=true;}
 }
 private static void drawer(View view,Palette p,boolean root){
  int marker=System.identityHashCode(p);
  if(root&&!Integer.valueOf(marker).equals(view.getTag(0x7e4d3387))){
   GradientDrawable surface=shape(p.surface,0,view);float r=dp(view,16);boolean rtl=view.getLayoutDirection()==View.LAYOUT_DIRECTION_RTL;
   surface.setCornerRadii(rtl?new float[]{r,r,0,0,0,0,r,r}:new float[]{0,0,r,r,r,r,0,0});
   view.setBackground(surface);
   // A round rect extended past the inner edge is hardware-clippable on all supported APIs.
   // Non-uniform GradientDrawable corners alone do not reliably clip NavigationView children.
   view.setOutlineProvider(new android.view.ViewOutlineProvider(){@Override public void getOutline(View v,android.graphics.Outline outline){
    int radius=dp(v,20);boolean right=v.getLayoutDirection()==View.LAYOUT_DIRECTION_RTL;
    outline.setRoundRect(right?0:-radius,0,right?v.getWidth()+radius:v.getWidth(),v.getHeight(),radius);
   }});view.setClipToOutline(true);view.setTag(0x7e4d3387,marker);
   for(String method:new String[]{"setDividerInsetStart","setDividerInsetEnd"})try{view.getClass().getMethod(method,int.class).invoke(view,dp(view,16));}catch(ReflectiveOperationException ignored){}
   try{view.getClass().getMethod("setItemHorizontalPadding",int.class).invoke(view,dp(view,16));}catch(ReflectiveOperationException ignored){}
   try{view.getClass().getMethod("setScrimInsetForeground",android.graphics.drawable.Drawable.class).invoke(view,new android.graphics.drawable.ColorDrawable(p.surface));}catch(ReflectiveOperationException ignored){}
  }
  if(!(view instanceof ViewGroup)&&!(view instanceof TextView)&&view.getBackground()!=null&&view.getLayoutParams()!=null&&view.getLayoutParams().height>0&&view.getLayoutParams().height<=dp(view,2))
   view.setBackgroundColor(mix(p.surface,p.outline,.32f));
  if(view instanceof TextView){
   TextView text=(TextView)view;String label=text.getText().toString();int key=31*marker+label.hashCode();
   if(!Integer.valueOf(key).equals(text.getTag(0x7e4d3388))||!(text.getCompoundDrawablesRelative()[0] instanceof SymbolPath)){
    String icon=label.equals("Load Logfile")?"description":label.equals("Mount Cell File")?"cell_tower":label.equals("Clear Cell Database")?"database":label.equals("Testing Scripts")?"code":label.equals("Customize Ranges")?"palette":null;
    if(icon!=null){text.setCompoundDrawablesRelative(MaterialSymbols.icon(view,icon,p.labels,24),null,null,null);text.setCompoundDrawablePadding(dp(view,16));}
    if(icon!=null){ThemeFonts.apply(text,false);text.setTextSize(14);text.setTextColor(p.labels);text.setTag(0x7e4d3388,key);
    }
    if(icon!=null&&text.getParent() instanceof View){View row=(View)text.getParent();row.setBackground(actionFeedback(p,row));}
   }
  }
  if(view instanceof ViewGroup){ViewGroup group=(ViewGroup)view;for(int i=0;i<group.getChildCount();i++)drawer(group.getChildAt(i),p,false);}
 }
 static void walk(View root){Palette p=palette(root);walk(root,p,false,false);signalingPopup(root,p);TweaksCompat.walkExtras(root);}
 /** Decorate only the existing decoder popup; keep search, spans, offsets and actions native. */
 private static void signalingPopup(View root,Palette p){
  if(!root.getClass().getName().equals("android.widget.PopupWindow$PopupDecorView"))return;
  int detailId=root.getResources().getIdentifier("detail","id",root.getContext().getPackageName());
  View detail=detailId==0?null:root.findViewById(detailId);
  if(!(detail instanceof TextView)||!(detail.getParent() instanceof ScrollView))return;
  ScrollView scroll=(ScrollView)detail.getParent();
  if(!(scroll.getParent() instanceof FrameLayout))return;
  FrameLayout content=(FrameLayout)scroll.getParent();
  if(content.getTag(0x7e4d338c)!=p){content.setTag(0x7e4d338c,p);content.setBackground(shape(p.surface,12,content));scroll.setBackgroundColor(p.surface);}
  // Tweaks adds controls after the host creates its popup. Style each newly attached strip once.
  for(int i=0;i<content.getChildCount();i++){
   View child=content.getChildAt(i);if(child.getTag(0x7e4d338d)==p)continue;
   if(child instanceof LinearLayout){child.setBackgroundColor(p.surface);child.setTag(0x7e4d338d,p);}
   else if(child instanceof SeekBar){((SeekBar)child).setThumbTintList(ColorStateList.valueOf(p.primary));child.setTag(0x7e4d338d,p);}
  }
 }
 private static void walk(View view,Palette p,boolean heading,boolean toolbar){
  if(view.getVisibility()==View.GONE)return;
  String type=view.getClass().getName(),id=id(view);
  // Do not restyle popup menu presenters or native signal/quality drawing.
  if(type.contains("ProgressTextView"))return;
  boolean bar=toolbar||id.equals("toolbar")||type.endsWith(".Toolbar");
  boolean section=heading||view.isAccessibilityHeading();

  int marker=31*(31*(31*System.identityHashCode(p)+(section?1:0))+(bar?1:0))+(inDialog(view)?1:0);
  if(view instanceof CheckedTextView)marker=31*marker+(view.getParent() instanceof AbsListView?((AbsListView)view.getParent()).getChoiceMode():-1);
  if(view instanceof TextView&&(id.equals("title")||id.equals("summary"))){
   TextView text=(TextView)view;ColorStateList expected=section?p.labels:id.equals("summary")?p.secondaryLabels:p.labels;
   if(section)expected=ColorStateList.valueOf(p.primary);
   if(!text.getTextColors().equals(expected))text.setTextColor(expected);
  }
  if(!Integer.valueOf(marker).equals(view.getTag(TAG))){style(view,p,section,bar,id);view.setTag(TAG,marker);}
  if(view instanceof ViewGroup){
   ViewGroup group=(ViewGroup)view;
   if(type.endsWith("RecyclerView")&&id.equals("recycler_view"))preferenceRows(group,p);
   for(int i=0;i<group.getChildCount();i++)walk(group.getChildAt(i),p,section,bar);
   if(view instanceof ListView&&forcingContext(view.getContext()))forcingRows((ListView)view,p);
  }
 }
 /** A fixed Surface keeps the compact bar and transparent status inset continuous, including while scrolling. */
 private static boolean isAppBar(View view){
  String type=view.getClass().getName(),name=id(view);
  return type.endsWith(".Toolbar")||type.endsWith(".AppBarLayout")||name.equals("toolbar")||name.equals("action_bar")||name.equals("action_bar_container");
 }
 private static boolean inPopup(View view){
  for(android.view.ViewParent parent=view.getParent();parent instanceof View;parent=parent.getParent())
   if(parent.getClass().getName().equals("android.widget.PopupWindow$PopupDecorView"))return true;
  return false;
 }
 private static boolean inDialog(View view){return Boolean.TRUE.equals(view.getRootView().getTag(DIALOG_TAG));}
 private static void style(View view,Palette p,boolean heading,boolean toolbar,String id){
  boolean dialog=inDialog(view);
  // Fixed compact search actions must not inherit generic 16dp button insets.
  if(SignalingSearchChrome.control(view))return;
  if(view.getClass().getName().equals("com.google.android.material.textfield.TextInputLayout"))outlinedHost(view,p);

  if(view.getClass().getName().equals("android.widget.PopupWindow$PopupBackgroundView")){
   view.setBackground(shape(p.surface,18,view));view.setClipToOutline(true);
   if(view instanceof ViewGroup)((ViewGroup)view).setTransitionGroup(true);
  }
  if(view.getId()==android.R.id.content||id.equals("fragment_preference")||(view instanceof AbsListView&&!id.equals("select_dialog_listview"))||view instanceof ScrollView||view.getClass().getName().endsWith("RecyclerView"))view.setBackgroundColor(dialog?p.surface:p.background);
  if(dialog&&view.getId()==android.R.id.content)view.setBackgroundColor(Color.TRANSPARENT);
  if(view instanceof AbsListView&&inPopup(view)){
   view.setBackgroundColor(Color.TRANSPARENT);
   if(view.getClass().getName().contains("Menu")){
    AbsListView menu=(AbsListView)view;menu.setPadding(menu.getPaddingLeft(),dp(view,6),menu.getPaddingRight(),dp(view,6));
    menu.setSelector(actionFeedback(p,view));
   }
  }
  if(inPopup(view)&&view.getClass().getSimpleName().equals("ListMenuItemView")){
   view.setMinimumHeight(dp(view,48));view.setBackground(actionFeedback(p,view));
  }
  if(isAppBar(view)){view.setBackgroundColor(p.background);view.setStateListAnimator(null);view.setElevation(0);}
  if(view.getClass().getName().endsWith(".AppBarLayout")){view.setStateListAnimator(null);view.setElevation(0);}
  if(toolbar&&view instanceof ImageView)((ImageView)view).setImageTintList(p.labels);
  if(view instanceof TextView){
   TextView text=(TextView)view;
   boolean code=Typeface.MONOSPACE.equals(text.getTypeface());
   if(!code)ThemeFonts.apply(text,heading||toolbar||(view instanceof Button&&!(view instanceof CompoundButton)));
   int c=text.getCurrentTextColor();
   int spread=Math.max(Color.red(c),Math.max(Color.green(c),Color.blue(c)))-Math.min(Color.red(c),Math.min(Color.green(c),Color.blue(c)));
   if(spread<40||Boolean.TRUE.equals(text.getTag(NEUTRAL_TAG))){text.setTextColor(p.labels);text.setTag(NEUTRAL_TAG,true);}
   if(toolbar){
    Object role=text.getTag(TOOLBAR_ROLE_TAG);
    if(role==null){role=text.getTextSize()>=TypeScale.sp(view.getResources(),20)?Boolean.TRUE:Boolean.FALSE;text.setTag(TOOLBAR_ROLE_TAG,role);}
    boolean title=Boolean.TRUE.equals(role);text.setTextSize(title?TypeScale.TOOLBAR_TITLE:TypeScale.TOOLBAR_SUBTITLE);
    text.setTextColor(title?p.labels:p.secondaryLabels);ThemeFonts.apply(text,title);
    text.setCompoundDrawableTintList(p.labels);compatTint(text,"setSupportCompoundDrawablesTintList",p.labels);
   }
   else if(heading){text.setTextSize(12);text.setTextColor(p.primary);}
   else if(id.equals("title")){text.setTextSize(15);ThemeFonts.apply(text,true);}
   else if(id.equals("alertTitle")){text.setTextSize(18);text.setTextColor(p.labels);ThemeFonts.apply(text,true);}
   if(id.equals("summary")){text.setTextSize(12);text.setTextColor(p.secondaryLabels);}
   if(text instanceof EditText){
    text.setTextSize(TypeScale.VALUE);text.setTextColor(p.labels);((EditText)text).setHintTextColor(p.secondaryLabels);
    text.setBackgroundTintList(null);compatTint(text,"setSupportBackgroundTintList",null);text.setBackground(field(p,view));
    // Tint native cursor/selection assets without changing input type or IME state.
    EditText editor=(EditText)text;
    android.graphics.drawable.Drawable cursor=editor.getTextCursorDrawable();
    if(cursor!=null){cursor=cursor.mutate();cursor.setTint(p.primary);editor.setTextCursorDrawable(cursor);}
    text.setHighlightColor(p.selected);
    // Preserve vertical padding: native fixed-height editors must retain their text area.
    int end=text.getPaddingEnd();
    View host=inputHost(view);
    if(host!=null&&named(host,"text_input_end_icon")!=null)end=Math.max(end,dp(view,48));
    text.setPaddingRelative(dp(view,16),host!=null?dp(view,12):text.getPaddingTop(),Math.max(dp(view,16),end),host!=null?dp(view,12):text.getPaddingBottom());
   }else if(text instanceof Button&&!(text instanceof CompoundButton)&&text.length()>0&&!toolbar){
    button((Button)text,p,dialog);
   }
   if(dialog&&!(text instanceof EditText)){
    links(text,p);
    if(id.equals("message")&&account(view)&&view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams){
     ViewGroup.MarginLayoutParams lp=(ViewGroup.MarginLayoutParams)view.getLayoutParams();
     lp.bottomMargin=dp(view,12);view.setLayoutParams(lp);
    }

   }
  }
  if(view instanceof CompoundButton&&!isSwitch(view)){
   ((CompoundButton)view).setButtonTintList(p.checks);
   compatTint(view,"setSupportButtonTintList",p.checks);
  }
  if(view instanceof CheckedTextView){
   CheckedTextView choice=(CheckedTextView)view;choice.setCheckMarkTintList(null);compatTint(view,"setSupportCheckMarkTintList",null);
   // Spinner dropdown width is measured before popup attachment. Keep its native glyph and padding.
   boolean compactPopup=inPopup(choice);
   boolean multiple=!compactPopup&&choice.getParent() instanceof AbsListView&&((AbsListView)choice.getParent()).getChoiceMode()==AbsListView.CHOICE_MODE_MULTIPLE;
   if(!compactPopup&&choice.getParent() instanceof AbsListView&&((AbsListView)choice.getParent()).getChoiceMode()==AbsListView.CHOICE_MODE_SINGLE){
    ControlGlyph radio=new ControlGlyph(view,p.primary,p.secondary,p.disabled,0);
    radio.setState(view.getDrawableState());
    android.graphics.drawable.Drawable[] existing=choice.getCompoundDrawablesRelative();
    if(existing[0]!=null){
     radio.setBounds(0,0,radio.getIntrinsicWidth(),radio.getIntrinsicHeight());
     choice.setCompoundDrawableTintList(null);compatTint(view,"setSupportCompoundDrawablesTintList",null);
     choice.setCompoundDrawablesRelative(radio,existing[1],existing[2],existing[3]);choice.setCheckMarkDrawable(null);
    }else choice.setCheckMarkDrawable(radio);
   }else if(multiple){
    // Preserve the native CheckedTextView state and events; only replace its indicator.
    // A legacy palette outline may be too dim for an unchecked control.
   int checkboxOutline=PaletteSpec.contrast(p.outline,p.surface)>=3?p.outline:p.secondary;
   ControlGlyph checkbox=new ControlGlyph(view,p.primary,checkboxOutline,p.disabled,3,ThemePalette.current().onPrimary);
    checkbox.setState(view.getDrawableState());
    android.graphics.drawable.Drawable[] existing=choice.getCompoundDrawablesRelative();
    choice.setCompoundDrawableTintList(null);compatTint(view,"setSupportCompoundDrawablesTintList",null);
    if(existing[0]!=null){
     checkbox.setBounds(0,0,checkbox.getIntrinsicWidth(),checkbox.getIntrinsicHeight());
     choice.setCompoundDrawablesRelative(checkbox,existing[1],existing[2],existing[3]);choice.setCheckMarkDrawable(null);
    }else choice.setCheckMarkDrawable(checkbox);
   }else {choice.setCheckMarkTintList(p.checks);compatTint(view,"setSupportCheckMarkTintList",p.checks);}
   choice.setTextSize(14);choice.setTextColor(p.labels);
   if(multiple){choice.setBackgroundTintList(null);compatTint(view,"setSupportBackgroundTintList",null);}
   choice.setBackground(multiple?actionFeedback(p,view):interactive(p,view,8,Color.TRANSPARENT));
   if(!compactPopup){
    choice.setPaddingRelative(dp(view,16),Math.max(choice.getPaddingTop(),dp(view,8)),dp(view,16),Math.max(choice.getPaddingBottom(),dp(view,8)));
    choice.setMinHeight(dp(view,48));
   }
  }
  if(isSwitch(view))try{
   // Keep native checked state, hit target and thumb animation; replace only visual assets.
   android.graphics.drawable.Drawable track=new ControlGlyph(view,p.primary,p.outline,p.disabled,1);
   android.graphics.drawable.Drawable thumb=new ControlGlyph(view,p.primary,p.secondary,p.disabled,2);
   view.getClass().getMethod("setTrackTintList",ColorStateList.class).invoke(view,new Object[]{null});
   view.getClass().getMethod("setThumbTintList",ColorStateList.class).invoke(view,new Object[]{null});
   view.getClass().getMethod("setTrackDrawable",android.graphics.drawable.Drawable.class).invoke(view,track);
   view.getClass().getMethod("setThumbDrawable",android.graphics.drawable.Drawable.class).invoke(view,thumb);
   // Drawable setters do not consistently propagate an already-checked widget state.
   track.setState(view.getDrawableState());thumb.setState(view.getDrawableState());
   try{view.getClass().getMethod("setSplitTrack",boolean.class).invoke(view,false);}catch(ReflectiveOperationException ignored){}
  }catch(ReflectiveOperationException ignored){}
  if(view instanceof ImageView&&view.getClass().getName().contains("FloatingActionButton")){
   view.setBackgroundTintList(ColorStateList.valueOf(p.selected));((ImageView)view).setImageTintList(p.labels);view.setElevation(dp(view,2));
  }
  if(view instanceof ProgressBar){ProgressBar bar=(ProgressBar)view;bar.setProgressTintList(ColorStateList.valueOf(p.primary));bar.setProgressBackgroundTintList(ColorStateList.valueOf(p.container));bar.setIndeterminateTintList(ColorStateList.valueOf(p.primary));}
  if(id.equals("parentPanel")){view.setBackground(shape(p.surface,28,view));view.setClipToOutline(true);view.setElevation(0);}
  if(id.equals("customPanel")||id.equals("topPanel")||id.equals("buttonPanel")||id.equals("contentPanel")||id.equals("select_dialog_listview"))view.setBackgroundColor(p.surface);
  if(id.equals("column_1"))rangeLayout(view);
  if(id.equals("choose_title")){TextView t=(TextView)view;t.setTextSize(14);t.setTextColor(p.primary);ThemeFonts.apply(t,true);}
  if(id.equals("choose_summary")){TextView t=(TextView)view;t.setTextSize(13);t.setTextColor(p.secondaryLabels);}
  if(id.equals("choose_title")&&view.getParent() instanceof View){View selector=(View)view.getParent();selector.setBackground(new RippleDrawable(ColorStateList.valueOf(p.pressed),new PreferenceSurface(selector,shape(p.container,20,view),null,MaterialSymbols.icon(view,"expand_more",p.secondaryLabels,20),false,p.outline),null));selector.setPaddingRelative(dp(view,12),dp(view,8),dp(view,40),dp(view,8));}
  if(id.equals("category_text")&&view instanceof TextView&&filterContext(view)){
   TextView label=(TextView)view;label.setTextSize(14);label.setTextColor(p.labels);ThemeFonts.apply(label,false);
   if(view.getParent() instanceof View){View row=(View)view.getParent();row.setBackground(interactive(p,row,0,Color.TRANSPARENT));}
  }
  if(id.equals("mainList")&&view instanceof ExpandableListView&&filterContext(view)){
   ListView list=(ListView)view;list.setBackground(new ListSurface(list,p.surface,dp(view,10)));
   list.setPaddingRelative(dp(view,8),dp(view,8),dp(view,8),dp(view,8));
   list.setDivider(new android.graphics.drawable.ColorDrawable(mix(p.surface,p.outline,.35f)));
   list.setDividerHeight(Math.max(1,dp(view,.5f)));
  }
  if(id.equals("color_list")&&view instanceof ListView){
   ListView list=(ListView)view;view.setBackground(new ListSurface(list,p.surface,dp(view,20)));
   list.setDivider(new android.graphics.drawable.InsetDrawable(new android.graphics.drawable.ColorDrawable(mix(p.surface,p.outline,.32f)),dp(view,12),0,dp(view,12),0));
   list.setDividerHeight(Math.max(1,dp(view,.5f)));list.setFooterDividersEnabled(false);
  }
  if(id.equals("color_range")){TextView t=(TextView)view;t.setTextSize(12);t.setTextColor(p.primary);ThemeFonts.apply(t,true);}
  if(id.equals("textViewValue")){
   TextView t=(TextView)view;t.setTextSize(14);t.setTextColor(p.labels);t.setBackground(null);
   if(view.getParent() instanceof View&&((View)view.getParent()).getParent() instanceof View){View row=(View)((View)view.getParent()).getParent();row.setBackgroundColor(Color.TRANSPARENT);}
  }
  if(id.equals("tvLegendColor")){view.setStateListAnimator(null);view.setElevation(0);rangeControls(view);}
  if(id.equals("tvDetails")&&view instanceof TextView){((TextView)view).setTextColor(p.secondaryLabels);((TextView)view).setTextSize(13);}
  // Preserve native range swatches; action icons share the theme icon role.
  if(id.equals("ivLegendNodeAdd")||id.equals("ivLegendNodeRemove")){view.setBackgroundTintList(null);view.setBackground(interactive(p,view,20,p.container));
   if(view instanceof ImageView){ImageView image=(ImageView)view;image.setScaleType(ImageView.ScaleType.CENTER);image.setImageTintList(null);image.setImageDrawable(MaterialSymbols.icon(view,id.equals("ivLegendNodeAdd")?"add_circle":"delete",p.labels,22));}
  }
 }
 private static void horizontalMargin(View view,int margin){
  if(!(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams))return;
  ViewGroup.MarginLayoutParams lp=(ViewGroup.MarginLayoutParams)view.getLayoutParams();
  if(lp.getMarginStart()==margin&&lp.getMarginEnd()==margin)return;
  lp.leftMargin=margin;lp.rightMargin=margin;lp.setMarginStart(margin);lp.setMarginEnd(margin);view.setLayoutParams(lp);
 }
 private static void rangeLayout(View selector){
  if(!(selector.getParent() instanceof ViewGroup))return;
  ViewGroup page=(ViewGroup)selector.getParent();
  int listId=selector.getResources().getIdentifier("color_list","id",selector.getContext().getPackageName());
  View list=page.findViewById(listId);
  if(!(list instanceof ListView)||!(list.getParent() instanceof ViewGroup))return;
  ViewGroup panel=(ViewGroup)list.getParent();
  if(panel.getParent()!=page)return; // Preserve unfamiliar host structures.
  page.setPaddingRelative(dp(page,12),page.getPaddingTop(),dp(page,12),page.getPaddingBottom());
  horizontalMargin(selector,0);horizontalMargin(panel,0);horizontalMargin(list,0);
  panel.setPaddingRelative(0,panel.getPaddingTop(),0,panel.getPaddingBottom());
 }
 private static void rangeControls(View swatch){
  if(!(swatch.getParent() instanceof LinearLayout))return;
  LinearLayout strip=(LinearLayout)swatch.getParent();
  if(strip.getTag(0x7e4d3392)!=null)return;
  strip.setTag(0x7e4d3392,true);strip.setGravity(android.view.Gravity.CENTER_VERTICAL);
  strip.setPaddingRelative(dp(strip,16),dp(strip,2),dp(strip,16),dp(strip,2));
  // Keep the native boundary row above its interval and the final boundary below the list.
  // Only redistribute the existing action/swatch strip; native order, tags and listeners survive.
  for(int i=0;i<strip.getChildCount();i++){
   View child=strip.getChildAt(i);String name=id(child);
   if(!(child.getLayoutParams() instanceof LinearLayout.LayoutParams))continue;
   LinearLayout.LayoutParams lp=(LinearLayout.LayoutParams)child.getLayoutParams();
   if(name.equals("tvLegendColor")){lp.width=0;lp.weight=1;lp.setMarginStart(dp(strip,12));lp.setMarginEnd(dp(strip,12));}
   else if(name.equals("ivLegendNodeAdd")||name.equals("ivLegendNodeRemove")){lp.width=dp(strip,40);lp.height=dp(strip,40);lp.weight=0;lp.setMarginStart(0);lp.setMarginEnd(0);}
   else continue;
   child.setLayoutParams(lp);
  }
 }
 private static boolean filterContext(View view){
  android.content.Context context=view.getContext();
  while(context instanceof android.content.ContextWrapper&&!(context instanceof android.app.Activity)){
   android.content.Context next=((android.content.ContextWrapper)context).getBaseContext();if(next==context)break;context=next;
  }
  return context.getClass().getName().equals("com.qtrun.widget.FilterActivity");
 }
 /** Unwrap only local Context wrappers; never alter package identity or platform. */
 static boolean forcingContext(android.content.Context context){
  for(int depth=0;context!=null&&depth<16;depth++){
   if(context.getClass().getName().equals("com.qtrun.forcing.ForcingActivity"))return true;
   if(!(context instanceof android.content.ContextWrapper))return false;
   android.content.Context next=((android.content.ContextWrapper)context).getBaseContext();
   if(next==context)return false;context=next;
  }
  return false;
 }
 /** ArrayAdapter binding can precede attachment, just like Preference binding. */
 static void boundForcingRow(View row,ViewGroup parent,int position){
  if(!(parent instanceof ListView)||!forcingConsole((ListView)parent))return;
  // Establish the generic style marker before the console-specific final pass.
  walk(row);Palette p=palette(parent);forcingRows((ListView)parent,p);
  if(row instanceof TextView)forcingRow((TextView)row,p,position);
 }
 /** Preserve the native console's strings, row order and item-index protocol. */
 private static boolean forcingConsole(ListView list){
  return forcingContext(list.getContext())&&list.getChoiceMode()==AbsListView.CHOICE_MODE_NONE&&!inDialog(list)&&!inPopup(list);
 }
 private static void forcingRows(ListView list,Palette p){
  if(!forcingConsole(list))return;
  if(list.getTag(0x7e4d338a)!=p){
   list.setTag(0x7e4d338a,p);list.setBackground(new ListSurface(list,p.surface,dp(list,10)));
   list.setPaddingRelative(dp(list,8),list.getPaddingTop(),dp(list,8),list.getPaddingBottom());
   list.setDivider(new android.graphics.drawable.ColorDrawable(mix(p.surface,p.outline,.4f)));list.setDividerHeight(Math.max(1,dp(list,.5f)));
  }
  for(int i=0;i<list.getChildCount();i++)if(list.getChildAt(i) instanceof TextView)
   forcingRow((TextView)list.getChildAt(i),p,list.getFirstVisiblePosition()+i);
 }
 private static void forcingRow(TextView text,Palette p,int position){
  String value=text.getText().toString();boolean heading=position==0;
  int marker=31*(31*System.identityHashCode(p)+value.hashCode())+(heading?1:0);
  if(Integer.valueOf(marker).equals(text.getTag(0x7e4d338b)))return;
  text.setTag(0x7e4d338b,marker);boolean separator=value.matches("[=\\s-]+");
  text.setTextSize(14);ThemeFonts.apply(text,heading);text.setTextColor(separator?p.outline:heading?p.primary:p.text);
  text.setBackground(interactive(p,text,0,Color.TRANSPARENT));
 }
 private static final int BINDING_TAG=0x7e4d3392,ATTACH_TAG=0x7e4d3393,UPDATE_TAG=0x7e4d3394;
 static void boundPreference(View row,PreferenceGroupBinding binding){
  row.setTag(BINDING_TAG,binding);row.setTag(ROW_TAG,null);
  if(row.getTag(ATTACH_TAG)==null){
   View.OnAttachStateChangeListener listener=new View.OnAttachStateChangeListener(){
    @Override public void onViewAttachedToWindow(View v){schedulePreferences(v);}
    @Override public void onViewDetachedFromWindow(View v){/* No row callback or strong owner to retain. */}
   };
   row.setTag(ATTACH_TAG,listener);row.addOnAttachStateChangeListener(listener);
  }
  // Binding may run before RecyclerView attaches this row. The attach callback
  // completes grouping using the adapter's full flattened visible model.
  walk(row);schedulePreferences(row);
 }
 private static void schedulePreferences(View row){
  if(!(row.getParent() instanceof ViewGroup))return;
  ViewGroup parent=(ViewGroup)row.getParent();
  PreferenceUpdate update=(PreferenceUpdate)parent.getTag(UPDATE_TAG);
  if(update==null){update=new PreferenceUpdate(parent);parent.setTag(UPDATE_TAG,update);parent.addOnAttachStateChangeListener(update);}
  update.schedule();
 }
 private static final class PreferenceUpdate implements Runnable,View.OnAttachStateChangeListener {
  private final java.lang.ref.WeakReference<ViewGroup> owner;private boolean pending;
  PreferenceUpdate(ViewGroup parent){owner=new java.lang.ref.WeakReference<>(parent);}
  void schedule(){ViewGroup parent=owner.get();if(parent!=null&&parent.isAttachedToWindow()&&!pending){pending=true;parent.postOnAnimation(this);}}
  @Override public void run(){pending=false;ViewGroup parent=owner.get();if(parent!=null&&parent.isAttachedToWindow())preferenceRows(parent,palette(parent));}
  @Override public void onViewAttachedToWindow(View view){schedule();}
  @Override public void onViewDetachedFromWindow(View view){view.removeCallbacks(this);pending=false;}
 }
 static void preferencePage(View root,ViewGroup container){
  // Settings' wrap-content FrameLayout shrank to the incoming list while the
  // outgoing page was still animating. Retain one full opaque page viewport.
  if(container!=null&&id(container).equals("fragment_preference")){
   ViewGroup.LayoutParams cp=container.getLayoutParams();
   if(cp!=null&&cp.height!=ViewGroup.LayoutParams.MATCH_PARENT){cp.height=ViewGroup.LayoutParams.MATCH_PARENT;container.setLayoutParams(cp);}
   ViewGroup.LayoutParams rp=root.getLayoutParams();
   if(rp!=null&&rp.height!=ViewGroup.LayoutParams.MATCH_PARENT){rp.height=ViewGroup.LayoutParams.MATCH_PARENT;root.setLayoutParams(rp);}
  }
  // The entering Fragment must cover the outgoing text throughout a horizontal slide.
  root.setBackgroundColor(palette(root).background);
  int id=root.getResources().getIdentifier("recycler_view","id",root.getContext().getPackageName());
  View list=root.findViewById(id);
  if(list!=null&&list.getTag(0x7e4d3391)==null){
   list.setTag(0x7e4d3391,true);list.setPaddingRelative(0,dp(list,6),0,list.getPaddingBottom());
  }
 }
 private static void preferenceRows(ViewGroup list,Palette p){
  for(int i=0;i<list.getChildCount();i++){
   View row=list.getChildAt(i);if(!preferenceRow(row))continue;
   Object metadata=row.getTag(BINDING_TAG);
   int edge=metadata instanceof PreferenceGroupBinding?((PreferenceGroupBinding)metadata).role():0;
   boolean known=(edge&PreferenceGroupBinding.KNOWN)!=0;
   boolean heading=known?(edge&PreferenceGroupBinding.HEADING)!=0:preferenceHeading(row);
   // Unknown rows get neutral inner corners; viewport edges are not group edges.
   boolean top=known&&(edge&PreferenceGroupBinding.TOP)!=0;
   boolean bottom=known&&(edge&PreferenceGroupBinding.BOTTOM)!=0;
   boolean navigation=known&&(edge&PreferenceGroupBinding.NAVIGATION)!=0;
   TextView title=(TextView)row.findViewById(android.R.id.title);
   // Long native/Tweaks preference names wrap with their original row measurement.
   if(title.getMaxLines()==1||title.getEllipsize()!=null){title.setSingleLine(false);title.setMaxLines(Integer.MAX_VALUE);title.setEllipsize(null);}
   int role=heading?1:2+(top?2:0)+(bottom?4:0)+(navigation?8:0)+(hasToggle(row)?16:0)+(nativeIcon(row)?32:0),marker=31*(31*System.identityHashCode(p)+role)+title.getText().toString().hashCode();
   if(Integer.valueOf(marker).equals(row.getTag(ROW_TAG))&&row.getBackground()==row.getTag(0x7e4d3389))continue;
   row.setTag(ROW_TAG,marker);
   if(heading){row.setBackgroundColor(p.background);continue;}
   // Shared Expressive segments: 22dp outer / 5dp inner corners, 2dp visual gap.
   GradientDrawable group=shape(p.container,0,row);float outer=dp(row,22),inner=dp(row,5);
   float upper=top?outer:inner,lower=bottom?outer:inner;
   group.setCornerRadii(new float[]{upper,upper,upper,upper,lower,lower,lower,lower});
   boolean controls=hasToggle(row);
   String symbol=MaterialSymbols.preference(title.getText().toString());
   android.graphics.drawable.Drawable icon=nativeIcon(row)?null:MaterialSymbols.icon(row,symbol,new ColorStateList(new int[][]{{-android.R.attr.state_enabled},{}},new int[]{p.disabled,p.primary}),22);
   android.graphics.drawable.Drawable arrow=navigation&&!controls?MaterialSymbols.icon(row,"chevron_right",p.secondaryLabels,20):null;
   android.graphics.drawable.Drawable inset=new android.graphics.drawable.InsetDrawable(group,0,dp(row,1),0,dp(row,1));
   PreferenceSurface surface=new PreferenceSurface(row,inset,icon,arrow,false,p.outline,p.selected);
   row.setBackground(new RippleDrawable(ColorStateList.valueOf(p.pressed),surface,null));row.setTag(0x7e4d3389,row.getBackground());
   if(!(row.getTag(0x7e4d3386) instanceof int[]))row.setTag(0x7e4d3386,new int[]{row.getPaddingStart(),row.getPaddingEnd()});
   int[] padding=(int[])row.getTag(0x7e4d3386);
   row.setPaddingRelative(padding[0]+(icon!=null?dp(row,40):0),row.getPaddingTop(),padding[1]+(arrow!=null?dp(row,20):0),row.getPaddingBottom());
   ViewGroup.LayoutParams raw=row.getLayoutParams();
   if(raw instanceof ViewGroup.MarginLayoutParams){ViewGroup.MarginLayoutParams lp=(ViewGroup.MarginLayoutParams)raw;int margin=dp(row,12);
    if(lp.getMarginStart()!=margin||lp.getMarginEnd()!=margin||lp.topMargin!=0||lp.bottomMargin!=0){lp.setMarginStart(margin);lp.setMarginEnd(margin);lp.topMargin=0;lp.bottomMargin=0;row.setLayoutParams(lp);}}
  }
 }
 /** Native brand icons own their slot; the Theme never tints or duplicates them. */
 private static boolean nativeIcon(View row){
  View icon=row.findViewById(android.R.id.icon);
  return icon instanceof ImageView&&icon.getVisibility()==View.VISIBLE&&((ImageView)icon).getDrawable()!=null;
 }
 private static View named(View root,String name){int key=root.getResources().getIdentifier(name,"id",root.getContext().getPackageName());return key==0?null:root.findViewById(key);}
 private static boolean account(View v){return named(v.getRootView(),"input_username")!=null&&named(v.getRootView(),"input_password")!=null;}
 private static View inputHost(View v){
  for(android.view.ViewParent parent=v.getParent();parent instanceof View;parent=parent.getParent())
   if(parent.getClass().getName().equals("com.google.android.material.textfield.TextInputLayout"))return (View)parent;
  return null;
 }
 /** Keep the original EditText, end icon, IME, error handling and listeners. Avoid two box owners. */
 private static void outlinedHost(View host,Palette p){
  try{
   host.getClass().getMethod("setBoxBackgroundMode",int.class).invoke(host,0);
   host.getClass().getMethod("setHintEnabled",boolean.class).invoke(host,false);
   host.getClass().getMethod("setEndIconTintList",ColorStateList.class).invoke(host,p.secondaryLabels);
   host.getClass().getMethod("setErrorTextColor",ColorStateList.class).invoke(host,ColorStateList.valueOf(0xffffb4ab));
  }catch(ReflectiveOperationException ignored){}
  if(host.getLayoutParams() instanceof ViewGroup.MarginLayoutParams){
   ViewGroup.MarginLayoutParams lp=(ViewGroup.MarginLayoutParams)host.getLayoutParams();
   lp.topMargin=dp(host,12);host.setLayoutParams(lp);
  }
 }
 private enum ButtonRole { FILLED, TONAL, TEXT, OUTLINED }
 private static void button(Button button,Palette p,boolean dialog){
  boolean primary=dialog&&button.getId()==android.R.id.button1&&account(button);
  ButtonRole role=primary?ButtonRole.FILLED:dialog?ButtonRole.TEXT:ButtonRole.TONAL;
  if(!dialog&&button.getClass().getName().equals("com.google.android.material.button.MaterialButton"))
   try{if(((Number)button.getClass().getMethod("getStrokeWidth").invoke(button)).intValue()>0)role=ButtonRole.OUTLINED;}catch(ReflectiveOperationException ignored){}
  int fill=role==ButtonRole.FILLED?p.primary:role==ButtonRole.TONAL?p.container:Color.TRANSPARENT;
  int ink=primary?ThemePalette.current().onPrimary:p.primary;
  android.graphics.drawable.StateListDrawable content=new android.graphics.drawable.StateListDrawable();
  content.addState(new int[]{-android.R.attr.state_enabled},shape(primary?p.container:Color.TRANSPARENT,28,button));
  GradientDrawable normal=shape(fill,28,button);
  if(role==ButtonRole.OUTLINED)normal.setStroke(dp(button,1),p.outline);
  content.addState(new int[]{},normal);
  button.setBackgroundTintList(null);compatTint(button,"setSupportBackgroundTintList",null);
  button.setBackground(new RippleDrawable(ColorStateList.valueOf(p.pressed),content,shape(Color.WHITE,28,button)));
  button.setTextColor(new ColorStateList(new int[][]{{-android.R.attr.state_enabled},{}},new int[]{p.disabled,ink}));
  button.setAllCaps(false);button.setTextSize(14);button.setLetterSpacing(.02f);
  button.setStateListAnimator(null);button.setElevation(0);
  button.setPaddingRelative(dp(button,16),button.getPaddingTop(),dp(button,16),button.getPaddingBottom());
 }
 private static void links(TextView text,Palette p){
  text.setLinkTextColor(p.primary);
  CharSequence value=text.getText();
  if(!(value instanceof android.text.Spanned))return;
  android.text.Spanned source=(android.text.Spanned)value;
  android.text.style.ClickableSpan[] links=source.getSpans(0,source.length(),android.text.style.ClickableSpan.class);
  if(links.length==0)return;
  android.text.SpannableString styled=new android.text.SpannableString(value);
  for(android.text.style.ClickableSpan link:links)
   styled.setSpan(new android.text.style.ForegroundColorSpan(p.primary),source.getSpanStart(link),source.getSpanEnd(link),android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE|(255<<android.text.Spanned.SPAN_PRIORITY_SHIFT));
  text.setText(styled); // Original link span identities, targets, underlines and movement method remain intact.
 }
 private static boolean hasToggle(View view){if(view instanceof CompoundButton)return true;if(view instanceof ViewGroup){ViewGroup g=(ViewGroup)view;for(int i=0;i<g.getChildCount();i++)if(hasToggle(g.getChildAt(i)))return true;}return false;}
 private static boolean preferenceRow(View view){return view instanceof ViewGroup&&view.findViewById(android.R.id.title)!=null;}
 private static boolean preferenceHeading(View row){View title=row.findViewById(android.R.id.title);return row.isAccessibilityHeading()||(title!=null&&title.isAccessibilityHeading());}
 private static boolean isSwitch(View view){return view instanceof Switch||view.getClass().getSimpleName().contains("Switch");}
 private static void compatTint(View view,String method,ColorStateList colors){
  try{view.getClass().getMethod(method,ColorStateList.class).invoke(view,colors);}catch(ReflectiveOperationException ignored){}
 }
 private static android.graphics.drawable.Drawable field(Palette p,View v){
  return new OutlinedField((EditText)v,p.surface,p.secondary,p.primary,p.disabled,dp(v,10));
 }
 /** Action rows retain checked/selected accessibility state without implying a current destination. */
 private static RippleDrawable actionFeedback(Palette p,View view){
  ColorStateList feedback=new ColorStateList(new int[][]{{android.R.attr.state_focused},{}},
    new int[]{p.pressed,p.pressed});
  return new RippleDrawable(feedback,shape(Color.TRANSPARENT,24,view),shape(Color.WHITE,24,view));
 }
 private static RippleDrawable interactive(Palette p,View view,float radius,int base){
  android.graphics.drawable.StateListDrawable content=new android.graphics.drawable.StateListDrawable();
  content.addState(new int[]{android.R.attr.state_checked},shape(p.selected,radius,view));
  content.addState(new int[]{android.R.attr.state_selected},shape(p.selected,radius,view));
  content.addState(new int[]{},shape(base,radius,view));
  return new RippleDrawable(ColorStateList.valueOf(p.pressed),content,shape(Color.WHITE,radius,view));
 }
 private static GradientDrawable shape(int color,float radius,View v){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(dp(v,radius));return d;}
 private static int dp(View v,float value){return Math.round(value*v.getResources().getDisplayMetrics().density);}
 private static String id(View v){try{return v.getResources().getResourceEntryName(v.getId());}catch(Resources.NotFoundException e){return "";}}
 private static int mix(int a,int b,float f){return Color.rgb(Math.round(Color.red(a)*(1-f)+Color.red(b)*f),Math.round(Color.green(a)*(1-f)+Color.green(b)*f),Math.round(Color.blue(a)*(1-f)+Color.blue(b)*f));}
 private SecondarySurfaces(){}
}
