package com.nsgm3;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.provider.Settings;
import android.view.Window;
import android.view.animation.*;

/** A single native animation owner per route. No decor animators or alpha crossfades. */
final class MaterialMotion {
 static java.util.function.Consumer<String> diagnostic=message->{};
 private static final Interpolator EASING=new PathInterpolator(.2f,0,0,1);
 private static final java.util.Set<Context> NAVIGATION=java.util.Collections.newSetFromMap(new java.util.WeakHashMap<>());
 static boolean preferenceActivity(String name){
  return "com.qtrun.nsg.SettingsActivity".equals(name)||"com.qtrun.forcing.ForcingActivity".equals(name);
 }
 static void register(Context context){NAVIGATION.add(context);}
 static Activity activity(Context context){
  while(context instanceof ContextWrapper&&!(context instanceof Activity)){
   Context next=((ContextWrapper)context).getBaseContext();if(next==context)break;context=next;
  }
  return context instanceof Activity?(Activity)context:null;
 }
 static boolean navigation(Context context){Activity a=activity(context);return a!=null&&NAVIGATION.contains(a);}
 static float scale(Context context,String setting){
  // Fragment View animations belong to the transition scale, not the process's
  // ValueAnimator scale. Those channels can differ (observed: 1.0 vs disabled).
  // Reading the independent animator flag here collapsed valid slides to 0ms.
  float value=Settings.Global.getFloat(context.getContentResolver(),setting,1f);
  return Float.isFinite(value)?Math.max(0,value):1;
 }
 static Animation fragment(Context context,int resource){
  if(!navigation(context))return null;
  float from,to;boolean foreground;
  if(resource==android.R.anim.slide_in_left){from=1;to=0;foreground=true;}
  else if(resource==android.R.anim.fade_out){from=0;to=-.22f;foreground=false;}
  else if(resource==android.R.anim.fade_in){from=-.22f;to=0;foreground=false;}
  else if(resource==android.R.anim.slide_out_right){from=0;to=1;foreground=true;}
  else return null;
  TranslateAnimation move=new NavigationSlide(Animation.RELATIVE_TO_PARENT,from,Animation.RELATIVE_TO_PARENT,to,Animation.ABSOLUTE,0,Animation.ABSOLUTE,0);
  ((NavigationSlide)move).clipOutgoing=resource==android.R.anim.fade_out;
  move.setInterpolator(EASING);move.setDuration(Math.round(260*scale(context,Settings.Global.TRANSITION_ANIMATION_SCALE)));
  move.setZAdjustment(foreground?Animation.ZORDER_TOP:Animation.ZORDER_BOTTOM);
  // Native FragmentManager cancels/removes views and manages pop order. Roots remain opaque.
  return move;
 }
 // The public Activity API uses the host resource package; the scoped bridge changes
 // only this module's own requests to our animation-resource namespace.
 private static final ThreadLocal<Activity> RESOURCE_REQUEST=new ThreadLocal<>();
 private static boolean resourceBridge;
 private static android.content.pm.ApplicationInfo moduleInfo;
 static void moduleResources(android.content.pm.ApplicationInfo info){
  if(info==null||!"com.nsgm3".equals(info.packageName))throw new IllegalArgumentException("Unexpected module resource identity");
  moduleInfo=new android.content.pm.ApplicationInfo(info);
 }
 static void enableResourceBridge(){resourceBridge=true;}
 static void disableResourceBridge(){resourceBridge=false;}
 static boolean resourceRequest(Object context){return RESOURCE_REQUEST.get()==context;}
 private static void transition(Activity a,int enter,int exit){
  if(android.os.Build.VERSION.SDK_INT<34)return;
  // Validate both module-owned XML resources before touching native transition overrides.
  try{
   // Use the framework-supplied module identity: a host package-name lookup may
   // be filtered by Android package visibility. No host identity/query change.
   if(moduleInfo==null)throw new IllegalStateException("Module resources unavailable");
   android.content.res.Resources resources=a.getPackageManager().getResourcesForApplication(moduleInfo);
   resources.getAnimation(enter).close();resources.getAnimation(exit).close();
   Activity previous=RESOURCE_REQUEST.get();RESOURCE_REQUEST.set(a);
   try{a.overridePendingTransition(enter,exit);}
   finally{if(previous==null)RESOURCE_REQUEST.remove();else RESOURCE_REQUEST.set(previous);}
   // Only retire higher-priority native overrides after our resource-backed call
   // succeeds. Resource/bridge failure above leaves the original overrides intact.
   a.clearOverrideActivityTransition(Activity.OVERRIDE_TRANSITION_OPEN);
   a.clearOverrideActivityTransition(Activity.OVERRIDE_TRANSITION_CLOSE);
  }catch(android.content.pm.PackageManager.NameNotFoundException|RuntimeException error){
   diagnostic.accept("Activity animation unavailable ("+error.getClass().getSimpleName()+"): native transition retained");
  }
 }
 static void window(Window window,boolean dialog){
  if(dialog){window.setWindowAnimations(android.R.style.Animation_Dialog);return;}
  Activity a=activity(window.getContext());
  if(a==null||android.os.Build.VERSION.SDK_INT<34||!resourceBridge)return;
  String name=a.getClass().getName();
  if(name.equals("com.qtrun.nsg.AdvancedActivity")||name.equals("com.qtrun.nsg.NormalActivity")||name.equals("com.qtrun.nsg.LauncherActivity"))return;
  transition(a,R.anim.m3_push_enter,R.anim.m3_push_exit);
 }
 static void close(Activity a){
  String n=a.getClass().getName();
  if(android.os.Build.VERSION.SDK_INT<34||!resourceBridge||!n.startsWith("com.qtrun.")||n.endsWith("AdvancedActivity")||n.endsWith("NormalActivity")||n.endsWith("LauncherActivity"))return;
  transition(a,R.anim.m3_pop_enter,R.anim.m3_pop_exit);
 }
 static void bindFragmentAnimation(Object animation,android.view.View target){
  if(animation instanceof NavigationSlide)((NavigationSlide)animation).bind(target);
 }
 private static final int CLIP_OWNER=0x7e4d3351;
 private static final WeakIdentityRegistry<android.view.View,NavigationSlide> EXITS=new WeakIdentityRegistry<>();
 private static final WeakIdentityRegistry<Object,NavigationSlide> COMPLETIONS=new WeakIdentityRegistry<>();
 static void trackExit(Object wrapper,Object animation){
  if(animation instanceof NavigationSlide)COMPLETIONS.put(wrapper,(NavigationSlide)animation);
 }
 static void nativeExitFinished(Object wrapper){
  NavigationSlide slide=COMPLETIONS.get(wrapper);COMPLETIONS.remove(wrapper);
  if(slide!=null)slide.nativeFinished();
 }
 static void destroy(Activity activity){
  NAVIGATION.remove(activity);
  for(NavigationSlide slide:EXITS.values()){
   android.view.View view=slide.view();
   if(view!=null&&activity(view.getContext())==activity)slide.release(true);
  }
 }
 static int activeExitCount(){return EXITS.size();}
 private static final class NavigationSlide extends TranslateAnimation {
  boolean clipOutgoing;private int width,height;
  private java.lang.ref.WeakReference<android.view.View> target;
  private android.graphics.Rect originalClip;
  private final android.graphics.Rect clip=new android.graphics.Rect();
  private final android.view.View.OnAttachStateChangeListener detached=new android.view.View.OnAttachStateChangeListener(){
   public void onViewAttachedToWindow(android.view.View v){release(true);}
   public void onViewDetachedFromWindow(android.view.View v){release(false);}
  };
  android.view.View view(){return target==null?null:target.get();}
  private boolean owns(android.view.View v){return v!=null&&v.getTag(CLIP_OWNER)==this;}
  void bind(android.view.View view){
   if(!clipOutgoing||target!=null)return;
   Object old=view.getTag(CLIP_OWNER);if(old instanceof NavigationSlide)((NavigationSlide)old).release(true);
   target=new java.lang.ref.WeakReference<>(view);originalClip=view.getClipBounds();
   view.setTag(CLIP_OWNER,this);EXITS.put(view,this);view.addOnAttachStateChangeListener(detached);
  }
  private void nativeFinished(){
   android.view.View view=view();if(!owns(view))return;
   if(view.getParent()!=null)release(true);else release(false);
  }
  private void release(boolean restore){
   android.view.View view=view();if(view==null){target=null;return;}
   EXITS.remove(view,this);
   if(!owns(view)){target=null;return;}
   if(!restore){
    // Detached disappearing roots can receive one final native draw. A View-owned
    // weak lease keeps that occlusion, then restores on reattach; no static root.
    clip.setEmpty();view.setClipBounds(clip);return;
   }
   view.setClipBounds(originalClip);view.setTag(CLIP_OWNER,null);
   view.removeOnAttachStateChangeListener(detached);target=null;
  }
  @Override public void cancel(){try{super.cancel();}finally{release(true);}}
  @Override public void initialize(int w,int h,int pw,int ph){super.initialize(w,h,pw,ph);width=w;height=h;}
  @Override protected void applyTransformation(float t,Transformation out){
   super.applyTransformation(t,out);
   // Plain FrameLayout draws disappearing views last. Keep the outgoing page
   // visible only outside the entering opaque page's moving coverage.
   android.view.View target=view();
   if(owns(target)){
    if(t>=1f)clip.setEmpty();else clip.set(0,0,(int)Math.floor(width*(1-.78f*t)),height);
    if(originalClip!=null&&!clip.intersect(originalClip))clip.setEmpty();
    target.setClipBounds(clip);
   }
  }
  @Override public boolean willChangeBounds(){return clipOutgoing||super.willChangeBounds();}
  private int frames;private long first,last;private boolean logged;
  NavigationSlide(int a,float b,int c,float d,int e,float f,int g,float h){super(a,b,c,d,e,f,g,h);}
  @Override public boolean getTransformation(long now,Transformation out){
   if(first==0)first=now;last=now;frames++;
   boolean more=super.getTransformation(now,out);
   android.view.View view=view();
    if(!more&&owns(view)){clip.setEmpty();view.setClipBounds(clip);}
   if(!more&&!logged){logged=true;android.util.Log.i("NSGM3","Slide timing duration="+getDuration()+" span="+(last-first)+" frames="+frames+" start="+getStartTime());}
   return more;
  }
 }
 private MaterialMotion(){}
}
