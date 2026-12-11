package com.nsgm3;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import android.view.animation.Animation;
import java.lang.ref.WeakReference;

/** Java lifecycle contract tests using deliberately small framework doubles. Not UI acceptance. */
public final class MotionSafetyTest {
 static int checks;
 static void check(boolean ok,String why){checks++;if(!ok)throw new AssertionError(why);}
 static Animation slide(Activity a){MaterialMotion.register(a);Animation s=MaterialMotion.fragment(a,android.R.anim.fade_out);s.initialize(100,200,100,200);return s;}
 static WeakReference<View> unreachable(Activity a){View v=new View(a);MaterialMotion.bindFragmentAnimation(slide(a),v);return new WeakReference<>(v);}
 public static class WrongDivider { public String a; public int b; }
 public static void main(String[] args)throws Exception{
  ClassLoader missing=new ClassLoader(null){};
  try{HostContract.preferences(missing);throw new AssertionError("Missing contract accepted");}catch(ClassNotFoundException expected){checks++;}
  ClassLoader wrong=new ClassLoader(){@Override public Class<?> loadClass(String name)throws ClassNotFoundException{return name.equals("gf0")?WrongDivider.class:super.loadClass(name);}};
  try{HostContract.preferences(wrong);throw new AssertionError("Wrong field type accepted");}catch(NoSuchFieldException expected){checks++;}
  check(MaterialMotion.preferenceActivity("com.qtrun.nsg.SettingsActivity"),"Settings route excluded");
  check(MaterialMotion.preferenceActivity("com.qtrun.forcing.ForcingActivity"),"Shared Forcing route excluded");
  check(!MaterialMotion.preferenceActivity("com.qtrun.nsg.AdvancedActivity"),"Telemetry route animated");
  check(!MaterialMotion.preferenceActivity("other.ForcingActivity"),"Foreign route animated");
  check(!MaterialMotion.preferenceActivity(null),"Null route animated");
  check(MaterialMotion.fragment(new Activity(),android.R.anim.slide_in_left)==null,"Unregistered context animated");
  Activity activity=new Activity();View v=new View(activity);Animation a=slide(activity);
  check(a.getDuration()==260,"Motion duration changed");MaterialMotion.bindFragmentAnimation(a,v);
  check(MaterialMotion.activeExitCount()==1,"Exit not tracked");Object oldWrapper=new Object();MaterialMotion.trackExit(oldWrapper,a);
  Animation next=slide(activity);MaterialMotion.bindFragmentAnimation(next,v);
  MaterialMotion.nativeExitFinished(oldWrapper);check(MaterialMotion.activeExitCount()==1,"Old completion removed new exit");
  next.cancel();next.cancel();check(MaterialMotion.activeExitCount()==0&&v.getClipBounds()==null&&v.listenerCount()==0,"Cancel not idempotent/restored");
  Animation detached=slide(activity);MaterialMotion.bindFragmentAnimation(detached,v);v.detach();
  check(MaterialMotion.activeExitCount()==0&&v.getClipBounds().empty(),"Detached final-draw occlusion lost");
  v.attach();check(v.getClipBounds()==null&&v.listenerCount()==0,"Reattach did not restore clip");
  Animation finished=slide(activity);MaterialMotion.bindFragmentAnimation(finished,v);Object wrapper=new Object();MaterialMotion.trackExit(wrapper,finished);
  MaterialMotion.nativeExitFinished(wrapper);MaterialMotion.nativeExitFinished(wrapper);check(v.listenerCount()==0&&MaterialMotion.activeExitCount()==0,"Normal completion not cleaned");
  MaterialMotion.bindFragmentAnimation(slide(activity),v);MaterialMotion.destroy(activity);check(v.listenerCount()==0&&MaterialMotion.activeExitCount()==0,"Destroy not cleaned");
  android.provider.Settings.Global.scale=0;check(slide(activity).getDuration()==0,"Disabled transition ignored");android.provider.Settings.Global.scale=0.5f;check(slide(activity).getDuration()==130,"Scale ignored");android.provider.Settings.Global.scale=1;
  for(int i=0;i<10000;i++){Animation s=slide(activity);MaterialMotion.bindFragmentAnimation(s,v);s.cancel();}check(MaterialMotion.activeExitCount()==0&&v.listenerCount()==0,"Stress registry/listeners grew");
  WeakReference<View> weak=unreachable(activity);for(int i=0;i<40&&weak.get()!=null;i++){System.gc();Thread.sleep(25);}check(weak.get()==null&&MaterialMotion.activeExitCount()==0,"Registry retains View cycle");
  android.content.pm.ApplicationInfo identity=new android.content.pm.ApplicationInfo();identity.packageName="wrong.module";
  try{MaterialMotion.moduleResources(identity);throw new AssertionError("Wrong module accepted");}catch(IllegalArgumentException expected){checks++;}
  Activity noIdentity=new Activity();MaterialMotion.enableResourceBridge();MaterialMotion.window(new Window(noIdentity),false);check(noIdentity.calls==0&&noIdentity.clears==0,"Missing identity touched native transitions");
  identity.packageName="com.nsgm3";MaterialMotion.moduleResources(identity);identity.packageName="mutated.after.copy";
  Activity visibleByInfo=new Activity();MaterialMotion.window(new Window(visibleByInfo),false);check(visibleByInfo.calls==1&&visibleByInfo.clears==2,"Framework identity failed with package-name lookup denied / defensive copy broken");
  Activity nested=new Activity();final boolean[] nesting={false};
  activity.callback=()->{check(MaterialMotion.resourceRequest(activity)&&!MaterialMotion.resourceRequest(nested),"Bridge identity leaked");nested.callback=()->check(MaterialMotion.resourceRequest(nested)&&!MaterialMotion.resourceRequest(activity),"Nested bridge wrong owner");MaterialMotion.window(new Window(nested),false);nesting[0]=MaterialMotion.resourceRequest(activity);};
  MaterialMotion.window(new Window(activity),false);check(nesting[0]&&!MaterialMotion.resourceRequest(activity)&&!MaterialMotion.resourceRequest(nested),"Nested bridge not restored");
  Activity failed=new Activity();failed.fail=true;MaterialMotion.window(new Window(failed),false);check(!MaterialMotion.resourceRequest(failed)&&failed.clears==0,"Failed bridge cleared native override");
  android.content.res.Resources.fail=true;Activity absent=new Activity();MaterialMotion.window(new Window(absent),false);check(absent.calls==0&&absent.clears==0,"Missing resource touched transitions");android.content.res.Resources.fail=false;
  System.out.println("Motion lifecycle checks passed: "+checks+" (framework doubles; no rendering/device claim)");
 }
}
