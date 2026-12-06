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
 private static final java.util.Set<Context> SETTINGS=java.util.Collections.newSetFromMap(new java.util.WeakHashMap<>());
 static void register(Context context){SETTINGS.add(context);}
 static Activity activity(Context context){
  while(context instanceof ContextWrapper&&!(context instanceof Activity)){
   Context next=((ContextWrapper)context).getBaseContext();if(next==context)break;context=next;
  }
  return context instanceof Activity?(Activity)context:null;
 }
 static boolean settings(Context context){Activity a=activity(context);return a!=null&&SETTINGS.contains(a);}
 static float scale(Context context,String setting){
  // Fragment View animations belong to the transition scale, not the process's
  // ValueAnimator scale. Those channels can differ (observed: 1.0 vs disabled).
  // Reading the independent animator flag here collapsed valid slides to 0ms.
  float value=Settings.Global.getFloat(context.getContentResolver(),setting,1f);
  return Float.isFinite(value)?Math.max(0,value):1;
 }
 static Animation fragment(Context context,int resource){
  if(!settings(context))return null;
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
 private static final ThreadLocal<Boolean> RESOURCE_REQUEST=new ThreadLocal<>();
 private static boolean resourceBridge;
 static void enableResourceBridge(){resourceBridge=true;}
 static boolean resourceRequest(){return Boolean.TRUE.equals(RESOURCE_REQUEST.get());}
 static void window(Window window,boolean dialog){
  if(dialog){window.setWindowAnimations(android.R.style.Animation_Dialog);return;}
  Activity a=activity(window.getContext());
  if(a==null||android.os.Build.VERSION.SDK_INT<34||!resourceBridge)return;
  String name=a.getClass().getName();
  if(name.equals("com.qtrun.nsg.AdvancedActivity")||name.equals("com.qtrun.nsg.NormalActivity")||name.equals("com.qtrun.nsg.LauncherActivity"))return;
  RESOURCE_REQUEST.set(true);
  try{
   a.clearOverrideActivityTransition(Activity.OVERRIDE_TRANSITION_OPEN);
   a.clearOverrideActivityTransition(Activity.OVERRIDE_TRANSITION_CLOSE);
   a.overridePendingTransition(R.anim.m3_push_enter,R.anim.m3_push_exit);
  }finally{RESOURCE_REQUEST.remove();}

 }
 static void close(Activity a){
  String n=a.getClass().getName();
  if(!resourceBridge||!n.startsWith("com.qtrun.")||n.endsWith("AdvancedActivity")||n.endsWith("NormalActivity")||n.endsWith("LauncherActivity"))return;
  RESOURCE_REQUEST.set(true);
  try{a.overridePendingTransition(R.anim.m3_pop_enter,R.anim.m3_pop_exit);}finally{RESOURCE_REQUEST.remove();}
 }
 static void bindFragmentAnimation(Object animation,android.view.View target){
  if(animation instanceof NavigationSlide)((NavigationSlide)animation).bind(target);
 }
 private static final java.util.Map<android.view.View,NavigationSlide> EXITS=new java.util.WeakHashMap<>();
 static void nativeExitFinished(android.view.View view){NavigationSlide slide=EXITS.remove(view);if(slide!=null)slide.nativeFinished();}
 private static final class NavigationSlide extends TranslateAnimation {
  boolean clipOutgoing;private int width,height;
  private android.view.View target;private android.graphics.Rect originalClip;
  private final android.graphics.Rect clip=new android.graphics.Rect();
  private final android.view.View.OnAttachStateChangeListener detached=new android.view.View.OnAttachStateChangeListener(){
   public void onViewAttachedToWindow(android.view.View v){restoreClip();}
   public void onViewDetachedFromWindow(android.view.View v){/* Native disappearing-view transition still owns drawing. */}
  };
  void bind(android.view.View view){
   if(!clipOutgoing||target!=null)return;
   target=view;EXITS.put(view,this);originalClip=view.getClipBounds();view.addOnAttachStateChangeListener(detached);
  }
  private void nativeFinished(){
   if(target==null)return;
   if(target.getParent()!=null){restoreClip();return;}
   // Detached disappearing roots may get a final identity-transform draw.
   // Keep their completed occlusion until native reattachment restores it.
   clip.setEmpty();target.setClipBounds(clip);
  }
  private void restoreClip(){
   if(target==null)return;android.view.View old=target;target=null;
   EXITS.remove(old);old.setClipBounds(originalClip);old.removeOnAttachStateChangeListener(detached);
  }
  // The native exit wrapper removes its disappearing view after animation end.
  // Keep occlusion through that final draw; restore on actual detach/cancel.
  @Override public void cancel(){super.cancel();if(target!=null&&target.isAttachedToWindow())restoreClip();}
  @Override public void initialize(int w,int h,int pw,int ph){super.initialize(w,h,pw,ph);width=w;height=h;}
  @Override protected void applyTransformation(float t,Transformation out){
   super.applyTransformation(t,out);
   // Plain FrameLayout draws disappearing views last. Keep the outgoing page
   // visible only outside the entering opaque page's moving coverage.
   if(target!=null){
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
   if(!more&&target!=null){clip.setEmpty();target.setClipBounds(clip);}
   if(!more&&!logged){logged=true;android.util.Log.i("NSGM3","Slide timing duration="+getDuration()+" span="+(last-first)+" frames="+frames+" start="+getStartTime());}
   return more;
  }
 }
 private MaterialMotion(){}
}
