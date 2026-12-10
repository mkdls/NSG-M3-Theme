package com.nsgm3;
import android.app.*;import android.content.res.Resources;
public final class ThemePaletteLifecycleTest {
 static void check(boolean value,String name){if(!value)throw new AssertionError(name);}
 public static void main(String[] args)throws Exception{
  String mode=args[0];MetricsColors.selection=mode;
  if(mode.equals("API29")){android.os.Build.VERSION.SDK_INT=29;MetricsColors.selection="SYSTEM_DYNAMIC";}
  if(mode.equals("MISSING"))MetricsColors.selection="SYSTEM_DYNAMIC";
  if(mode.equals("SYSTEM_DYNAMIC")){
   String[] names={"system_accent1_200","system_accent1_800","system_neutral1_900","system_neutral1_800","system_neutral1_100","system_neutral2_200","system_neutral2_400","system_neutral2_700"};
   int[] values={0xffa7c8f5,0xff073159,0xff0d131c,0xff222e3d,0xffe0e6ef,0xffbdc7d6,0xff8793a3,0xff354253};
   for(int i=0;i<names.length;i++)Resources.COLORS.put(names[i],values[i]);
  }
  Application app=new Application();ThemePalette.initialize(app);int first=ThemePalette.revision();ThemePalette.initialize(app);
  check(first==ThemePalette.revision(),"idempotent initialization");
  if(mode.equals("API29")||mode.equals("MISSING"))check(ThemePalette.current()==PaletteSpec.DEFAULT,"unsupported fallback");
  if(mode.equals("GREEN"))check(ThemePalette.current().primary==0xffb1d0b4,"persisted preset");
  if(mode.equals("DEFAULT")){
   int[] legacy={0xff111115,0xff1c1b22,0xff1c1b24,0xff272530,0xff25232e,0xff22212c,0xffd0bcff,0xff381e72,0xffe6e1e5,0xffb5afbd,0xff49454f,0xff2e2d38,0xff282631,0x552e2d38,0x662e2d38,0x33381e72,0xff77717e,0xff827c8b,0xff302742,0xff35272f,0xff252133,0xff554270,0xff362b49};
   for(int color:legacy)check(ThemePalette.color(color)==color,"exact Default decorative token");
  }
  int[] data={0xff4dd5ec,0xffffd166,0xff57a6cf,0xffc7a6e8,0xffffb4ab};
  for(int c:data)check(ThemePalette.color(c)==c,"semantic colour preserved");
  Activity a=new Activity();a.app=app;app.callbacks.onActivityCreated(a,null);app.callbacks.onActivityResumed(a);
  check(a.recreations==0,"no redundant recreation");
  if(mode.equals("SYSTEM_DYNAMIC")){
   var oldStops=GradientColorFactory.from(0x8033aa55);
   check(oldStops==GradientColorFactory.from(0x8033aa55),"same surface gradient cache hit");
   Resources.COLORS.put("system_accent1_200",0xffb1d0b4);Resources.COLORS.put("system_neutral1_800",0xff252d27);app.callbacks.onActivityResumed(a);
   var newStops=GradientColorFactory.from(0x8033aa55);
   check(oldStops!=newStops,"gradient composite cache includes new surface");
   check(oldStops.start==newStops.start&&oldStops.end==newStops.end,"signal gradient colours preserved");
   check(a.recreations==1,"changed system resources recreate once");
   check(ThemePalette.current().primary==0xffb1d0b4,"fresh resource values");
   app.callbacks.onActivityResumed(a);check(a.recreations==1,"stable palette no loop");
   a.finishing=true;Resources.COLORS.put("system_accent1_200",0xffedc16e);app.callbacks.onActivityResumed(a);check(a.recreations==1,"finishing activity protected");
  }
  app.callbacks.onActivityDestroyed(a);
  var f=ThemePalette.class.getDeclaredField("activities");f.setAccessible(true);check(((java.util.Map<?,?>)f.get(null)).isEmpty(),"destroy cleanup");
  System.out.println("PASS: palette lifecycle "+mode);
 }
}
