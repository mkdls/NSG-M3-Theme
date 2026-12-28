package com.nsgm3;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.Canvas;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import io.github.libxposed.api.XposedInterface.Invoker;
import io.github.libxposed.api.XposedModule;
import io.github.libxposed.api.XposedModuleInterface.PackageReadyParam;

public final class ThemeModule extends XposedModule {
 static final String HOST="com.qtrun.QuickTest";
 private static final String TAG="NSGM3";
 private volatile Boolean supported;
 private boolean originalBars;
 private RangeColorResolver rangeColors;

 private ClassLoader hostLoader;
 private boolean hostAttempted;
 private HookTransaction pending;

 @Override public void onPackageReady(PackageReadyParam param){
  if(!HOST.equals(param.getPackageName()))return;
  hostLoader=param.getClassLoader();
  MaterialMotion.diagnostic=message->log(Log.INFO,TAG,message);
  feature("framework lifecycle",this::installFramework);
  // These guards use only module tags and framework APIs, not host member names.
  feature("tagged color roles",this::installTweaksColors);
  feature("Activity resource bridge",this::installResourceBridge);
 }

 private void installFramework()throws ReflectiveOperationException{
  plannedHook(android.content.ContextWrapper.class.getDeclaredMethod("attachBaseContext",Context.class)).intercept(chain->{
   Object result=chain.proceed();
   if(chain.getThisObject() instanceof android.app.Application)ensureHost((Context)chain.getArg(0));
   return result;
  });
  plannedHook(Activity.class.getDeclaredMethod("onCreate",android.os.Bundle.class)).intercept(chain->{
   Activity a=(Activity)chain.getThisObject();ThemePalette.initialize(a);ensureHost(a);
   Object result=chain.proceed();String name=a.getClass().getName();
   if(!name.equals("com.qtrun.nsg.AdvancedActivity")&&!name.equals("com.qtrun.nsg.NormalActivity"))apply(a,a.getWindow(),false);
   return result;
  });
  plannedHook(Activity.class.getDeclaredMethod("onPostResume")).intercept(chain->{
   Object result=chain.proceed();Activity a=(Activity)chain.getThisObject();apply(a,a.getWindow(),false);return result;
  });
  plannedHook(Activity.class.getDeclaredMethod("onDestroy")).intercept(chain->{
   Activity a=(Activity)chain.getThisObject();try{return chain.proceed();}finally{MaterialMotion.destroy(a);}
  });
  plannedHook(Dialog.class.getDeclaredMethod("onStart")).intercept(chain->{
   Object result=chain.proceed();Dialog d=(Dialog)chain.getThisObject();apply(d.getContext(),d.getWindow(),true);return result;
  });
  for(java.lang.reflect.Method method:android.widget.PopupWindow.class.getDeclaredMethods()){
   if(!java.lang.reflect.Modifier.isPublic(method.getModifiers())||!(method.getName().equals("showAsDropDown")||method.getName().equals("showAtLocation")))continue;
   plannedHook(method).intercept(chain->{
    android.widget.PopupWindow popup=(android.widget.PopupWindow)chain.getThisObject();View content=popup.getContentView();
    if(content!=null&&HOST.equals(content.getContext().getPackageName()))PopupMotion.prepare(popup);
    return chain.proceed();
   });
  }
  plannedHook(View.class.getDeclaredMethod("onAttachedToWindow")).intercept(chain->{
   Object result=chain.proceed();View v=(View)chain.getThisObject();
   if(v.getClass().getName().equals("android.widget.PopupWindow$PopupDecorView")&&supports(v.getContext()))M3ThemeHelper.attachPopup(v);
   return result;
  });
 }

 private synchronized void ensureHost(Context context){
  if(hostAttempted||!HOST.equals(context.getPackageName()))return;
  hostAttempted=true;
  ThemePalette.initialize(context);
  if(!supports(context)){Log.w(TAG,"Unsupported host: native member hooks skipped");return;}
  feature("display preference",()->{HostContract.settings(hostLoader);plannedHook(HostProfile.type(hostLoader,"ql").getDeclaredMethod("f0",String.class)).intercept(chain->{Object result=chain.proceed();try{ThemeSettings.inject(chain.getThisObject(),hostLoader);}catch(ReflectiveOperationException|RuntimeException e){Log.w(TAG,"Theme settings unavailable",e);}return result;});});
  feature("preference binding",()->{HostContract.preferences(hostLoader);installSecondaryBinding(hostLoader);});
  feature("native navigation",()->{HostContract.motion(hostLoader);installMaterialMotion(hostLoader);});
  feature("main lifecycle",()->{installHostActivity(hostLoader,"com.qtrun.nsg.AdvancedActivity");installHostActivity(hostLoader,"com.qtrun.nsg.NormalActivity");});
  feature("range colors",()->installRangeColors(hostLoader));
  feature("signal renderer",()->installSignalBars(hostLoader));
  feature("telemetry layout",()->{HostContract.telemetry(hostLoader);installTelemetryLayouts(hostLoader);});
  feature("cell tables",()->installCellTables(hostLoader));
  feature("data metrics",()->{HostContract.chart(hostLoader);installDataMetrics(hostLoader);});
  feature("message surfaces",()->installAppSurfaces(hostLoader));
  feature("metric metadata",()->{HostContract.metrics(hostLoader);installMetricNames(hostLoader);installLabelRoles(hostLoader);});
 }

 @FunctionalInterface private interface Setup{void prepare()throws ReflectiveOperationException;}
 private synchronized void feature(String name,Setup setup){
  HookTransaction batch=new HookTransaction();pending=batch;
  try{setup.prepare();batch.commit();Log.i(TAG,"Hook group ready: "+name);}
  catch(ReflectiveOperationException|RuntimeException|LinkageError|io.github.libxposed.api.error.XposedFrameworkError error){batch.abort();Log.w(TAG,"Hook group skipped: "+name,error);}
  finally{pending=null;}
 }
 private PlannedHook plannedHook(java.lang.reflect.Executable member){
  if(pending==null)throw new IllegalStateException("Hook outside a validated batch");
  return new PlannedHook(member,pending);
 }
 private final class PlannedHook{
  final java.lang.reflect.Executable member;final HookTransaction batch;
  PlannedHook(java.lang.reflect.Executable member,HookTransaction batch){this.member=member;this.batch=batch;}
  void intercept(io.github.libxposed.api.XposedInterface.Hooker callback){
   batch.stage(()->{io.github.libxposed.api.XposedInterface.HookHandle handle=hook(member).intercept(chain->batch.active()?callback.intercept(chain):chain.proceed());return handle::unhook;});
  }
 }
 private void plannedDeoptimize(java.lang.reflect.Executable member){pending.stage(()->{deoptimize(member);return ()->{};});}

 private void installResourceBridge()throws ReflectiveOperationException{
  if(android.os.Build.VERSION.SDK_INT<34)return;
  MaterialMotion.moduleResources(getModuleApplicationInfo());
  plannedHook(android.content.ContextWrapper.class.getDeclaredMethod("getPackageName")).intercept(chain->{
   return MaterialMotion.resourceRequest(chain.getThisObject())?"com.nsgm3":chain.proceed();
  });
  plannedDeoptimize(Activity.class.getDeclaredMethod("overridePendingTransition",int.class,int.class));
  plannedDeoptimize(Activity.class.getDeclaredMethod("overridePendingTransition",int.class,int.class,int.class));
  plannedHook(Activity.class.getDeclaredMethod("finish")).intercept(chain->{Object result=chain.proceed();Activity a=(Activity)chain.getThisObject();if(supports(a))MaterialMotion.close(a);return result;});
  pending.stage(()->{MaterialMotion.enableResourceBridge();return MaterialMotion::disableResourceBridge;});
 }

 private void installMaterialMotion(ClassLoader loader){
  try{
   // Resource-backed native effects: no separate property animation on Fragment roots.
   plannedHook(android.view.animation.AnimationUtils.class.getDeclaredMethod("loadAnimation",Context.class,int.class)).intercept(chain->{
    android.view.animation.Animation animation=MaterialMotion.fragment((Context)chain.getArg(0),(Integer)chain.getArg(1));
    if(animation!=null)log(Log.INFO,TAG,"Fragment animation substituted "+chain.getArg(1));
    return animation==null?chain.proceed():animation;
   });
   // Bind only native preference-navigation animation operations, before the controller wraps
   // exits in AnimationSet. No global draw hook or per-frame hierarchy traversal.
   Class<?> effect=HostProfile.type(loader,"androidx.fragment.app.c"),effectOperation=HostProfile.type(loader,"androidx.fragment.app.f"),animationWrapper=HostProfile.type(loader,"lx");
   Field effectOwner=HostProfile.type(loader,"u5").getField("a"),fragment=effectOperation.getField("c");
   Field fragmentView=HostProfile.type(loader,"os").getField("G"),animationValue=HostProfile.type(loader,"lx").getField("b");
   plannedDeoptimize(HostProfile.type(loader,"androidx.fragment.app.d").getDeclaredMethod("b",java.util.ArrayList.class,boolean.class));
   plannedHook(effect.getDeclaredMethod("j",Context.class)).intercept(chain->{
    Object result=chain.proceed();
    if(result!=null&&MaterialMotion.navigation((Context)chain.getArg(0))){
     Object op=effectOwner.get(chain.getThisObject());
     if(!effectOperation.isInstance(op)||!animationWrapper.isInstance(result))return result;
     View target=(View)fragmentView.get(fragment.get(op));
     if(target!=null)MaterialMotion.bindFragmentAnimation(animationValue.get(result),target);
    }
    return result;
   });
   // Restore clipping after native disappearing-view cleanup, not detach.
     Class<?> exitWrapper=HostProfile.type(loader,"rs");
     Field exitDone=exitWrapper.getField("d");
     plannedHook(exitWrapper.getDeclaredConstructor(android.view.animation.Animation.class,ViewGroup.class,View.class)).intercept(chain->{
      Object result=chain.proceed();MaterialMotion.trackExit(chain.getThisObject(),chain.getArg(0));return result;
     });
     plannedHook(exitWrapper.getDeclaredMethod("run")).intercept(chain->{
      Object result=chain.proceed();
      if(exitDone.getBoolean(chain.getThisObject()))MaterialMotion.nativeExitFinished(chain.getThisObject());
      return result;
     });
     Class<?> transaction=HostProfile.type(loader,"ha"),manager=HostProfile.type(loader,"dt"),host=HostProfile.type(loader,"qs"),operation=HostProfile.type(loader,"mt");
   Field added=transaction.getField("g");
   Field owner=transaction.getField("q"),attached=manager.getField("u"),context=host.getField(HostProfile.pick("h","d")),operations=transaction.getField("a");
   Field[] animations={operation.getField("d"),operation.getField("e"),operation.getField("f"),operation.getField("g")};
   int[] resources={android.R.anim.slide_in_left,android.R.anim.fade_out,android.R.anim.fade_in,android.R.anim.slide_out_right};
   // Both activities dispatch preference subpages through the same native back stack.
   // Resolve both exact callback contracts before any hook plan is committed.
   for(String name:new String[]{"com.qtrun.nsg.SettingsActivity","com.qtrun.forcing.ForcingActivity"}){
    java.lang.reflect.Method navigation=HostProfile.type(loader,name).getDeclaredMethod("c",HostProfile.type(loader,"if0"),HostProfile.type(loader,"androidx.preference.Preference"));
    if(navigation.getReturnType()!=boolean.class||java.lang.reflect.Modifier.isStatic(navigation.getModifiers()))throw new NoSuchMethodException("Preference navigation contract");
    plannedDeoptimize(navigation);
   }
   plannedHook(transaction.getDeclaredMethod("e",boolean.class)).intercept(chain->{
    Object controller=attached.get(owner.get(chain.getThisObject()));
    if(controller!=null){Context activity=(Context)context.get(controller);
     if(MaterialMotion.preferenceActivity(activity.getClass().getName())&&supports(activity)&&added.getBoolean(chain.getThisObject())){
      MaterialMotion.register(activity);log(Log.INFO,TAG,"Preference native transaction slide registered "+activity.getClass().getName());
      for(Object op:(java.util.List<?>)operations.get(chain.getThisObject())){
       boolean nativeEffect=false;for(Field field:animations)nativeEffect|=field.getInt(op)!=0;
       if(!nativeEffect)for(int i=0;i<animations.length;i++)animations[i].setInt(op,resources[i]);
      }
     }
    }
    return chain.proceed();
   });
  }catch(ReflectiveOperationException|RuntimeException error){throw new IllegalStateException("Native motion preflight failed",error);}
 }

 private void installSecondaryBinding(ClassLoader loader){
  try{
   Class<?> fragment=HostProfile.type(loader,"if0");
   Field decoration=fragment.getField("W");
   Field nativeDivider=HostProfile.type(loader,"gf0").getField("a"),dividerHeight=HostProfile.type(loader,"gf0").getField("b");
   plannedHook(fragment.getDeclaredMethod("E",android.view.LayoutInflater.class,ViewGroup.class,android.os.Bundle.class)).intercept(chain->{
    Object result=chain.proceed();
    if(result instanceof View&&supports(((View)result).getContext())){
     Object divider=decoration.get(chain.getThisObject());nativeDivider.set(divider,null);dividerHeight.setInt(divider,0);
     SecondarySurfaces.preferencePage((View)result,(ViewGroup)chain.getArg(1));SecondarySurfaces.walk((View)result);
    }
    return result;
   });
   Class<?> adapter=HostProfile.type(loader,"lf0"),holder=HostProfile.type(loader,"sj0"),pref=HostProfile.type(loader,"androidx.preference.Preference");
   Field item=holder.getField("a"),target=pref.getField("n"),intent=pref.getField("m"),items=adapter.getField("e");
   Class<?> category=HostProfile.type(loader,"androidx.preference.PreferenceCategory");
   java.lang.reflect.Method get=adapter.getDeclaredMethod(HostProfile.pick("l","k"),int.class);
   plannedHook(adapter.getDeclaredMethod(HostProfile.pick("f","e"),holder,int.class)).intercept(chain->{
    Object result=chain.proceed();View row=(View)item.get(chain.getArg(0));
    if(supports(row.getContext())){
     Object preference=get.invoke(chain.getThisObject(),chain.getArg(1));
     SecondarySurfaces.boundPreference(row,new PreferenceGroupBinding(chain.getThisObject(),preference,items,category,target.get(preference)!=null||intent.get(preference)!=null));
    }
    return result;
   });
   // Shannon's pp uses the framework ArrayAdapter, outside wd0's Preference path.
   plannedHook(android.widget.ArrayAdapter.class.getDeclaredMethod("getView",int.class,View.class,ViewGroup.class)).intercept(chain->{
    Object result=chain.proceed();ViewGroup parent=(ViewGroup)chain.getArg(2);
    if(result instanceof View&&parent!=null&&supports(parent.getContext()))
     SecondarySurfaces.boundForcingRow((View)result,parent,(Integer)chain.getArg(0));
    return result;
   });
   plannedHook(HostProfile.type(loader,"h20").getDeclaredMethod("getView",int.class,View.class,ViewGroup.class)).intercept(chain->{
    Object result=chain.proceed();if(result instanceof View&&supports(((View)result).getContext()))SecondarySurfaces.walk((View)result);return result;
   });
  }catch(ReflectiveOperationException|RuntimeException error){throw new IllegalStateException("Preference preflight failed",error);}
 }

 private void installTweaksColors(){
  try{
   plannedHook(TextView.class.getDeclaredMethod("setTextColor",int.class)).intercept(chain->{
    Integer color=TweaksCompat.colorRole((TextView)chain.getThisObject());
    return color==null?chain.proceed():chain.proceed(new Object[]{color.intValue()});
   });
   plannedHook(TextView.class.getDeclaredMethod("setTextColor",android.content.res.ColorStateList.class)).intercept(chain->{
    Integer color=TweaksCompat.colorRole((TextView)chain.getThisObject());
    return color==null?chain.proceed():chain.proceed(new Object[]{TweaksCompat.colorList((TextView)chain.getThisObject())});
   });
  }catch(ReflectiveOperationException|RuntimeException error){throw new IllegalStateException("Color guard preflight failed",error);}
 }
 private void installTelemetryLayouts(ClassLoader loader)throws ReflectiveOperationException{
  TelemetryLayouts layouts=new TelemetryLayouts(loader);
  plannedHook(layouts.createPage).intercept(chain->{
   Object result=chain.proceed();
   if(result instanceof View&&supports(((View)result).getContext()))try{
    layouts.stylePage(chain.getThisObject(),(View)result);
   }catch(ReflectiveOperationException|RuntimeException error){Log.w(TAG,"Telemetry layout unavailable",error);}
   return result;
  });
  Class<?> value=HostProfile.type(loader,"dh0");
  Field text=HostProfile.type(loader,"xg0").getField("a");
  for(String method:new String[]{"e","h"}){
   plannedHook(value.getDeclaredMethod(method)).intercept(chain->{
    Object result=chain.proceed();
    try{TelemetryLayouts.styleConfigurationValue((View)text.get(chain.getThisObject()));}
    catch(IllegalAccessException|RuntimeException ignored){ /* Keep NSG's value rendering. */ }
    return result;
   });
  }
 }

 private void installCellTables(ClassLoader loader)throws ReflectiveOperationException{
  plannedHook(android.view.LayoutInflater.class.getDeclaredMethod("inflate",int.class,ViewGroup.class,boolean.class))
    .intercept(chain->{
   Object result=chain.proceed();
   int layout=(int)chain.getArg(0);
   if((CellTableLayout.isRow(layout)||layout==0x7f0c00b7||layout==0x7f0c00b9)
     &&!(boolean)chain.getArg(2)&&result instanceof View
     &&supports(((View)result).getContext()))try{
    if(CellTableLayout.isRow(layout))CellTableLayout.row(layout,(View)result);
    else DataMetricsLayout.row(layout,(View)result);
   }catch(RuntimeException error){Log.w(TAG,"Cell table row layout unavailable",error);}
   return result;
  });
  for(String fragment:new String[]{"oa0","gb0","y00"}){
   plannedHook(HostProfile.type(loader,fragment).getDeclaredMethod("E",android.view.LayoutInflater.class,
      ViewGroup.class,android.os.Bundle.class)).intercept(chain->{
    Object result=chain.proceed();
    if(result instanceof View&&supports(((View)result).getContext()))try{
     CellTableLayout.section((View)result);
    }catch(RuntimeException error){Log.w(TAG,"Cell table section layout unavailable",error);}
    return result;
   });
  }
 }

 private void installDataMetrics(ClassLoader loader)throws ReflectiveOperationException{
  for(String fragment:new String[]{"qa0","za0","wa0","ab0","xa0","ib0","nb0","ob0","e10","b10","c10"}){
   plannedHook(HostProfile.type(loader,fragment).getDeclaredMethod("E",android.view.LayoutInflater.class,
      ViewGroup.class,android.os.Bundle.class)).intercept(chain->{
    Object result=chain.proceed();
    if(result instanceof View&&supports(((View)result).getContext()))try{
     if(fragment.equals("qa0")||fragment.equals("ib0")||fragment.equals("e10"))
      DataMetricsLayout.page((View)result,fragment.equals("qa0"));
     else DataMetricsLayout.carrierSection((View)result,
        fragment.equals("ab0")||fragment.equals("xa0")||fragment.equals("ob0")||fragment.equals("c10"),
        fragment.equals("b10")||fragment.equals("c10"));
    }catch(RuntimeException error){Log.w(TAG,"Data Metrics layout unavailable",error);}
    return result;
   });
  }
  plannedHook(android.widget.ListView.class.getDeclaredMethod("addHeaderView",View.class,Object.class,boolean.class))
     .intercept(chain->{
   DataMetricsLayout.alignLteColumns((View)chain.getThisObject(),(View)chain.getArg(0));
   return chain.proceed();
  });
  plannedHook(HostProfile.type(loader,"a10").getDeclaredMethod("getView",int.class,View.class,ViewGroup.class))
    .intercept(chain->{
   Object result=chain.proceed();
   View list=(View)chain.getArg(2);
   if(result instanceof View&&list!=null&&Boolean.TRUE.equals(list.getTag(CellTableLayout.SECTION_TAG))){
    View row=(View)result;
    DataMetricsLayout.alignLteColumns(list,row);
    DataMetricsLayout.formatLteThroughput(list,row);
    DataMetricsLayout.technology(row,list);
   }
   return result;
  });
  DataMetricsLayout metrics=new DataMetricsLayout(loader);
  plannedHook(metrics.drawChart).intercept(chain->{
   try{
    if(metrics.drawEmpty((View)chain.getThisObject(),(Canvas)chain.getArg(0)))return null;
   }catch(IllegalAccessException|RuntimeException ignored){ /* Keep the native graph on unsupported state. */ }
   ChartCanvas canvas=DataMetricsLayout.chartCanvas((View)chain.getThisObject(),(Canvas)chain.getArg(0));
   if(canvas==null)return chain.proceed();
   try{return chain.proceed(new Object[]{canvas});}
   finally{canvas.end();}
  });
 }

 private void installAppSurfaces(ClassLoader loader)throws ReflectiveOperationException{
  Class<?> signaling=HostProfile.type(loader,"x80");
  Field details=signaling.getField("e0");
  Class<?> adapter=HostProfile.type(loader,"messageAdapter"),base=HostProfile.type(loader,"messageAdapterBase");
  if(adapter.getSuperclass()!=base||!android.widget.BaseAdapter.class.isAssignableFrom(base)
      ||adapter.getDeclaredField("h").getType()!=byte.class
      ||adapter.getDeclaredField("i").getType()!=HostProfile.type(loader,"id0"))
   throw new NoSuchFieldException("Message adapter contract");
  java.lang.reflect.Method bind=adapter.getDeclaredMethod("getView",int.class,View.class,ViewGroup.class);
  if(bind.getReturnType()!=View.class)throw new NoSuchMethodException("Message row return type");
  plannedHook(bind).intercept(chain->{
   Object result=chain.proceed();
   if(result instanceof View&&chain.getArg(2) instanceof ViewGroup parent){
    try{M3ThemeHelper.bindMessageRow((View)result,parent,(Integer)chain.getArg(0));}
    catch(RuntimeException error){Log.w(TAG,"Message row styling unavailable",error);}
   }
   return result;
  });
  for(Class<?> fragment:new Class<?>[]{signaling,HostProfile.type(loader,"tp")}){
   plannedHook(fragment.getDeclaredMethod("E",android.view.LayoutInflater.class,ViewGroup.class,android.os.Bundle.class))
      .intercept(chain->{
    Object result=chain.proceed();
    if(result instanceof View&&supports(((View)result).getContext()))try{
     M3ThemeHelper.markMessagePage((View)result);
     if(fragment==signaling){
      android.widget.PopupWindow popup=(android.widget.PopupWindow)details.get(chain.getThisObject());
      if(popup!=null)M3ThemeHelper.styleMessageDetail(popup.getContentView());
     }
    }catch(IllegalAccessException|RuntimeException error){Log.w(TAG,"Message styling unavailable",error);}
    return result;
   });
  }
 }

 private void installHostActivity(ClassLoader loader,String name){
  try{
   Class<?> activity=HostProfile.type(loader,name);
   plannedHook(activity.getDeclaredMethod("onResume")).intercept(chain->{
    Object result=chain.proceed();
    Activity screen=(Activity)chain.getThisObject();
    apply(screen,screen.getWindow(),false);
    return result;
   });
  }catch(ReflectiveOperationException|RuntimeException error){throw new IllegalStateException("Activity preflight failed",error);}
 }

 private void installSignalBars(ClassLoader loader)throws ReflectiveOperationException{
  SignalRenderer renderer=new SignalRenderer(loader);
  Invoker<?,?> textDraw=getInvoker(TextView.class.getDeclaredMethod("onDraw",Canvas.class))
    .setType(Invoker.Type.ORIGIN);
  plannedHook(renderer.hostDraw).intercept(chain->{
   TextView view=(TextView)chain.getThisObject();
   if(originalBars||!supports(view.getContext()))return chain.proceed();
   Canvas canvas=(Canvas)chain.getArg(0);
   try{
    float outline=renderer.draw(view,canvas,rangeColors);
    if(outline>0)drawSignalOutline(view,canvas,outline);
    return textDraw.invokeSpecial(view,canvas);
   }catch(IllegalAccessException|InvocationTargetException|RuntimeException error){
    originalBars=true;
    Log.w(TAG,"Falling back to NSG's signal renderer",error);
    return chain.proceed();
   }
  });
 }

 private static void drawSignalOutline(TextView view,Canvas canvas,float widthDp){
  if(android.os.Build.VERSION.SDK_INT<34)return;
  android.text.Layout layout=view.getLayout();
  if(layout==null||layout.getLineCount()!=1||view.getText().length()==0)return;
  android.text.TextPaint paint=layout.getPaint();
  android.graphics.Paint.Style style=paint.getStyle();
  android.graphics.Paint.Join join=paint.getStrokeJoin();
  float width=paint.getStrokeWidth();
  int color=paint.getColor(), save=canvas.save();
  try{
   canvas.translate(view.getCompoundPaddingLeft(),view.getBaseline()-layout.getLineBaseline(0));
   paint.setStyle(android.graphics.Paint.Style.STROKE);
   paint.setStrokeJoin(android.graphics.Paint.Join.ROUND);
   paint.setStrokeWidth(widthDp*view.getResources().getDisplayMetrics().density);
   paint.setColor(0xff141018);
   layout.drawText(canvas);
  }finally{
   paint.setColor(color);
   paint.setStrokeWidth(width);
   paint.setStrokeJoin(join);
   paint.setStyle(style);
   canvas.restoreToCount(save);
  }
 }

 private void installRangeColors(ClassLoader loader)throws ReflectiveOperationException{
  RangeColorResolver colors=new RangeColorResolver(loader);
  RangeColorResolver previous=rangeColors;
  pending.stage(()->{rangeColors=colors;return ()->rangeColors=previous;});
  android.os.Handler main=new android.os.Handler(android.os.Looper.getMainLooper());
  for(java.lang.reflect.Method event:new java.lang.reflect.Method[]{colors.save,colors.reload}){
   plannedHook(event).intercept(chain->{
    Object result=chain.proceed();
    if(android.os.Looper.myLooper()==main.getLooper())colors.rangesChanged();
    else main.post(colors::rangesChanged);
    return result;
   });
  }
 }

 private void installMetricNames(ClassLoader loader)throws ReflectiveOperationException{
  Class<?> cell=HostProfile.type(loader,"ch0");
  Field descriptor=cell.getField("g");
  Field property=descriptor.getType().getField("a");
  Field range=cell.getField("j");
  plannedHook(cell.getMethod("c",ViewGroup.class)).intercept(chain->{
   Object result=chain.proceed();
   if(cell.isInstance(chain.getThisObject())&&result instanceof View&&supports(((View)result).getContext()))try{
    Object field=descriptor.get(chain.getThisObject());
    if(field!=null){
     String name=(String)property.get(field);
     SignalRenderer.markMetric((View)result,name);
     if(name!=null&&name.contains("_CQI"))range.setFloat(chain.getThisObject(),15f);
    }
   }catch(IllegalAccessException|RuntimeException ignored){ /* The original scale and colors still work. */ }
   return result;
  });
  Field renderedView=HostProfile.type(loader,"xg0").getField("a");
  Field sample=cell.getField("f");
  Field fixed=cell.getField("h");
  Class<?> progressView=HostProfile.type(loader,"com.qtrun.widget.textview.ProgressTextView");
  java.lang.reflect.Method extract=descriptor.getType().getMethod("a",Object.class);
  plannedHook(cell.getDeclaredMethod("e")).intercept(chain->{
   Object result=chain.proceed();
   try{
    Object target=chain.getThisObject();
    Object view=renderedView.get(target);
    if(progressView.isInstance(view)){
     Object value=sample.get(target);
     Object field=descriptor.get(target);
     Object raw=value==null||field==null?null:extract.invoke(field,value);
     if(SignalRenderer.isBler((View)view))SignalRenderer.bindBler((View)view,raw);
     if(rangeColors!=null)rangeColors.bind((TextView)view,field,raw,fixed.getBoolean(target));
    }
   }catch(ReflectiveOperationException|RuntimeException ignored){}
   return result;
  });
  for(String[] target:new String[][]{{"a10","h"},{"nc","k"}}){
   Class<?> adapter=HostProfile.type(loader,target[0]);
   plannedHook(adapter.getDeclaredMethod(HostProfile.modern()&&target[0].equals("a10")?"i":target[1],Object.class,descriptor.getType(),TextView.class)).intercept(chain->{
    Object result=chain.proceed();
    TextView view=(TextView)chain.getArg(2);
    if(progressView.isInstance(view)){
     Object raw=chain.getArg(0);
     if(SignalRenderer.isBler(view))SignalRenderer.bindBler(view,raw);
     try{if(rangeColors!=null)rangeColors.bind(view,chain.getArg(1),raw,false);}
     catch(ReflectiveOperationException|RuntimeException ignored){}
    }
    return result;
   });
  }
 }

 private void installLabelRoles(ClassLoader loader)throws ReflectiveOperationException{
  Class<?> label=HostProfile.type(loader,"bh0");
  Field appearance=label.getField("g");
  plannedHook(label.getMethod("c",ViewGroup.class)).intercept(chain->{
   Object result=chain.proceed();
   if(result instanceof TextView&&supports(((TextView)result).getContext()))try{
    TextView text=(TextView)result;
    CharSequence value=text.getText();
    boolean groupName=value!=null&&("Master (LTE)".contentEquals(value)||"Secondary (NR)".contentEquals(value));
    M3ThemeHelper.markLabel(text,appearance.getInt(chain.getThisObject())==2||groupName);
   }catch(IllegalAccessException|RuntimeException ignored){}
   return result;
  });
 }

 private synchronized boolean supports(Context context){
  if(!HOST.equals(context.getPackageName()))return false;
  if(supported!=null)return supported;
  try{
   PackageInfo host=context.getPackageManager().getPackageInfo(HOST,0);
   supported=HostVersion.accepts(host.versionName,host.getLongVersionCode());
   if(supported)HostProfile.select(host.versionName,host.getLongVersionCode());
   return supported;
  }catch(Exception error){Log.w(TAG,"Unable to identify host build",error);return false;}
 }

 private void apply(Context context,Window window,boolean dialog){
  if(window==null||!supports(context))return;
  try{M3ThemeHelper.attach(window,dialog,context.getClass().getName().equals("com.qtrun.nsg.AdvancedActivity"));}
  catch(RuntimeException error){Log.w(TAG,"Cannot style NSG window",error);}
 }
}
