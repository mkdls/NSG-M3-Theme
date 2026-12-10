package com.nsgm3;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import java.util.WeakHashMap;
/** Application-scoped selection; system resources are re-read on resume (no wallpaper access). */
final class ThemePalette {
 static final String KEY="color_scheme";
 private static volatile PaletteSpec.Colors current=PaletteSpec.DEFAULT;
 private static PaletteSpec.Scheme selected=PaletteSpec.Scheme.DEFAULT;
 private static boolean initialized;
 private static int revision;
 private static final WeakHashMap<Activity,Integer> activities=new WeakHashMap<>();
 private ThemePalette(){}
 static PaletteSpec.Colors current(){return current;}
 static int revision(){return revision;}
 static synchronized void initialize(Context context){
  if(initialized)return;
  Context app=context.getApplicationContext();if(!(app instanceof Application))return;
  try{selected=PaletteSpec.parse(MetricsColors.preferences(app).getString(KEY,"DEFAULT"));}
  catch(RuntimeException error){selected=PaletteSpec.Scheme.DEFAULT;android.util.Log.w("NSGM3","Palette preference unavailable; using Default",error);}
  current=resolve(app);revision++;initialized=true;
  ((Application)app).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks(){
   public void onActivityCreated(Activity a,Bundle state){activities.put(a,revision);}
   public void onActivityStarted(Activity a){}
   public void onActivityResumed(Activity a){
    if(selected!=PaletteSpec.Scheme.SYSTEM_DYNAMIC)return;
    PaletteSpec.Colors next=resolve(a);
    if(!next.same(current)){current=next;revision++;}
    Integer previous=activities.get(a);
    if(previous==null){activities.put(a,revision);return;}
    if(previous!=revision&&!a.isFinishing()&&!a.isDestroyed()){
     activities.put(a,revision);
     a.getWindow().getDecorView().post(()->{if(!a.isFinishing()&&!a.isDestroyed())try{a.recreate();}catch(RuntimeException error){android.util.Log.w("NSGM3","Palette recreation deferred until restart",error);}});
    }
   }
   public void onActivityPaused(Activity a){}
   public void onActivityStopped(Activity a){}
   public void onActivitySaveInstanceState(Activity a,Bundle b){}
   public void onActivityDestroyed(Activity a){activities.remove(a);}
  });
 }
 private static PaletteSpec.Colors resolve(Context context){
  if(selected!=PaletteSpec.Scheme.SYSTEM_DYNAMIC)return PaletteSpec.preset(selected);
  if(Build.VERSION.SDK_INT<31)return PaletteSpec.DEFAULT;
  Resources resources=context.getResources();
  return PaletteSpec.dynamic(name->{int id=resources.getIdentifier(name,"color","android");if(id==0)throw new Resources.NotFoundException(name);return resources.getColor(id,null);});
 }
 /** Legacy decorative tokens mapped here; unknown colours and all data colours pass through. */
 static int color(int original){
  PaletteSpec.Colors p=current;
  if(p==PaletteSpec.DEFAULT)return original;
  return switch(original){
   case 0xff111115 -> p.surface;
   case 0xff1c1b22,0xff1c1b24 -> p.surfaceContainer;
   case 0xff272530,0xff25232e,0xff22212c -> p.surfaceContainerHigh;
   case 0xffd0bcff -> p.primary;
   case 0xff381e72 -> p.onPrimary;
   case 0xffe6e1e5 -> p.onSurface;
   case 0xffb5afbd,0xffd1cad8 -> p.onSurfaceVariant;
   case 0xff49454f -> p.outline;
   case 0xff2e2d38,0xff282631 -> p.outlineVariant;
   case 0x552e2d38 -> (p.outlineVariant&0xffffff)|0x55000000;
   case 0x662e2d38 -> (p.outlineVariant&0xffffff)|0x66000000;
   case 0x33381e72 -> (p.onPrimary&0xffffff)|0x33000000;
   case 0xff77717e,0xff827c8b -> PaletteSpec.mix(p.surface,p.onSurface,.45f);
   case 0xff302742,0xff35272f -> PaletteSpec.mix(p.surfaceContainer,p.primary,.14f);
   case 0xff252133 -> selected==PaletteSpec.Scheme.AMOLED_BLACK?p.surface:PaletteSpec.mix(p.surface,p.primary,.10f);
   case 0xff554270 -> PaletteSpec.mix(p.surface,p.primary,.32f);
   case 0xff362b49 -> PaletteSpec.mix(p.surface,p.primary,.18f);
   default -> original;
  };
 }
}
