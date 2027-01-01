package com.nsgm3;
import android.app.AlertDialog;
import android.content.Context;
import java.lang.reflect.*;
final class ThemeSettings {
 static void inject(Object fragment,ClassLoader loader)throws ReflectiveOperationException{
  injectItem(fragment,loader,false);injectItem(fragment,loader,true);
 }
 private static void injectItem(Object fragment,ClassLoader loader,boolean scheme)throws ReflectiveOperationException{
  Object manager=HostProfile.type(loader,"if0").getField("X").get(fragment);Object screen=null;
  Class<?> screenType=HostProfile.type(loader,"androidx.preference.PreferenceScreen"),pref=HostProfile.type(loader,"androidx.preference.Preference");
  for(Class<?> type=manager.getClass();type!=null;type=type.getSuperclass())for(Field f:type.getDeclaredFields())if(f.getType()==screenType){f.setAccessible(true);screen=f.get(manager);}
  if(screen==null)return;
  String key=scheme?"nsg_m3_color_scheme":"nsg_m3_metrics_colors";
  Object existing=fragment.getClass().getMethod("e0",String.class).invoke(fragment,key);
  if(existing!=null)return;
  Context context=(Context)fragment.getClass().getMethod("o").invoke(fragment);
  Constructor<?> constructor=pref.getConstructor(Context.class,android.util.AttributeSet.class);
  Object item=constructor.newInstance(context,null);
  // Inherit native row layout and icon-space policy rather than imposing an offset.
  Field nativeRows=HostProfile.type(loader,"androidx.preference.PreferenceGroup").getDeclaredField("P");nativeRows.setAccessible(true);
  for(Object sibling:(java.util.List)nativeRows.get(screen))if(sibling.getClass()==pref){
   pref.getField("E").setInt(item,pref.getField("E").getInt(sibling));
   Field reserved=pref.getDeclaredField("B");reserved.setAccessible(true);reserved.setBoolean(item,reserved.getBoolean(sibling));break;
  }
  Field field=pref.getDeclaredField("l");field.setAccessible(true);field.set(item,key);
  String language=context.getResources().getConfiguration().getLocales().get(0).getLanguage();
  String title=language.equals("zh")?"Data Metrics 配色":language.equals("ja")?"Data Metrics の配色":"Data Metrics colors";
  if(scheme)title=language.equals("zh")?"主題配色":"Theme / Color scheme";
  final String dialogTitle=title;
  pref.getField("h").set(item,title);
  pref.getField("i").set(item,scheme?PaletteSpec.NAMES[PaletteSpec.parse(MetricsColors.preferences(context).getString(ThemePalette.KEY,"DEFAULT")).ordinal()]:"Default / Match Cell Colors · NSG M3 Theme");
  Method setSummary=scheme?pref.getMethod("x",CharSequence.class):null;
  Class<?> click=HostProfile.type(loader,"bf0");
  pref.getField("f").set(item,Proxy.newProxyInstance(loader,new Class<?>[]{click},(proxy,m,args)->{
   if(m.getName().equals(HostProfile.pick("d","c"))){
    if(scheme){
     int selected=PaletteSpec.parse(MetricsColors.preferences(context).getString(ThemePalette.KEY,"DEFAULT")).ordinal();
     new AlertDialog.Builder(context).setTitle(dialogTitle).setSingleChoiceItems(PaletteSpec.NAMES,selected,(dialog,which)->{
      PaletteSpec.Scheme selection=PaletteSpec.Scheme.values()[which];
      MetricsColors.preferences(context).edit().putString(ThemePalette.KEY,selection.name()).apply();
      dialog.dismiss();
      if(ThemePalette.select(context,selection))M3ThemeHelper.paletteChanged();
      try{setSummary.invoke(item,PaletteSpec.NAMES[which]);}
      catch(ReflectiveOperationException error){android.util.Log.w("NSGM3","Unable to update the scheme summary",error);}
     }).setNegativeButton(android.R.string.cancel,null).show();return null;
    }
    boolean enabled=MetricsColors.preferences(context).getBoolean(MetricsColors.KEY,false);
    new AlertDialog.Builder(context).setTitle(dialogTitle).setSingleChoiceItems(new String[]{"Default","Match Cell Colors"},enabled?1:0,(dialog,which)->{MetricsColors.preferences(context).edit().putBoolean(MetricsColors.KEY,which==1).apply();dialog.dismiss();}).setNegativeButton(android.R.string.cancel,null).show();return null;
   }
   if(m.getName().equals("hashCode"))return System.identityHashCode(proxy);
   if(m.getName().equals("equals"))return proxy==args[0];return "M3 metrics color preference";
  }));
  Class<?> group=HostProfile.type(loader,"androidx.preference.PreferenceGroup");
  Field children=group.getDeclaredField("P"); children.setAccessible(true);
  pref.getMethod("l",manager.getClass()).invoke(item,manager);
  Field parent=pref.getDeclaredField("I");parent.setAccessible(true);parent.set(item,screen);
  ((java.util.List)children.get(screen)).add(item);
 }
}
