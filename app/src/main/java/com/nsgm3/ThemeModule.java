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
 private Boolean supported;
 private boolean originalBars;
 private RangeColorResolver rangeColors;

 @Override public void onPackageReady(PackageReadyParam param){
  if(!HOST.equals(param.getPackageName()))return;
  ClassLoader loader=param.getClassLoader();
  try{hook(loader.loadClass("ql").getDeclaredMethod("f0",String.class)).intercept(chain->{Object result=chain.proceed();try{ThemeSettings.inject(chain.getThisObject(),loader);}catch(ReflectiveOperationException|RuntimeException e){Log.w(TAG,"Theme settings unavailable",e);}return result;});}catch(ReflectiveOperationException|RuntimeException e){Log.w(TAG,"Display settings hook unavailable",e);}
  installTweaksColors();
  installSecondaryBinding(loader);
  MaterialMotion.diagnostic=message->log(Log.INFO,TAG,message);
  installMaterialMotion(loader);
  try{
   // Register window styling while the host is still creating its content, before traversal.
   hook(Activity.class.getDeclaredMethod("onCreate",android.os.Bundle.class)).intercept(chain->{
    Object result=chain.proceed();Activity activity=(Activity)chain.getThisObject();
    String name=activity.getClass().getName();
    if(!name.equals("com.qtrun.nsg.AdvancedActivity")&&!name.equals("com.qtrun.nsg.NormalActivity"))
     apply(activity,activity.getWindow(),false);
    return result;
   });
   hook(Activity.class.getDeclaredMethod("onPostResume")).intercept(chain->{
    Object result=chain.proceed();
    Activity activity=(Activity)chain.getThisObject();
    apply(activity,activity.getWindow(),false);
    return result;
   });
   hook(Dialog.class.getDeclaredMethod("onStart")).intercept(chain->{
    Object result=chain.proceed();
    Dialog dialog=(Dialog)chain.getThisObject();
    apply(dialog.getContext(),dialog.getWindow(),true);
    return result;
   });
  }catch(ReflectiveOperationException|RuntimeException error){Log.w(TAG,"Window lifecycle setup failed",error);}
  // Window presentation only; menu items, adapters and actions remain native.
  try{for(java.lang.reflect.Method method:android.widget.PopupWindow.class.getDeclaredMethods()){if(!java.lang.reflect.Modifier.isPublic(method.getModifiers())||!(method.getName().equals("showAsDropDown")||method.getName().equals("showAtLocation")))continue;hook(method).intercept(chain->{
   android.widget.PopupWindow popup=(android.widget.PopupWindow)chain.getThisObject();
   View content=popup.getContentView();
   if(content!=null&&supports(content.getContext()))PopupMotion.prepare(popup);
   return chain.proceed();
  });}}catch(RuntimeException error){Log.w(TAG,"Popup motion lifecycle unavailable",error);}
  // Generic popup view lifecycle only: no Menu/Presenter methods or click interception.
  try{hook(View.class.getDeclaredMethod("onAttachedToWindow")).intercept(chain->{
   Object result=chain.proceed();View view=(View)chain.getThisObject();
   if(view.getClass().getName().equals("android.widget.PopupWindow$PopupDecorView")&&supports(view.getContext()))
    M3ThemeHelper.attachPopup(view);
   return result;
  });}catch(ReflectiveOperationException|RuntimeException error){Log.w(TAG,"Popup surface lifecycle unavailable",error);}
  installHostActivity(loader,"com.qtrun.nsg.AdvancedActivity");
  installHostActivity(loader,"com.qtrun.nsg.NormalActivity");
  try{installRangeColors(loader);}
  catch(ReflectiveOperationException|RuntimeException error){Log.w(TAG,"Native range updates unavailable",error);}
  try{installSignalBars(loader);}
  catch(ReflectiveOperationException|RuntimeException error){Log.w(TAG,"Signal renderer setup failed",error);}
  try{installTelemetryLayouts(loader);}
  catch(ReflectiveOperationException|RuntimeException error){Log.w(TAG,"Telemetry layout setup failed",error);}
  try{installCellTables(loader);}
  catch(ReflectiveOperationException|RuntimeException error){Log.w(TAG,"Cell table setup failed",error);}
  try{installDataMetrics(loader);}
  catch(ReflectiveOperationException|RuntimeException error){Log.w(TAG,"Data Metrics setup failed",error);}
  try{installAppSurfaces(loader);}
  catch(ReflectiveOperationException|RuntimeException error){Log.w(TAG,"App surface setup failed",error);}
  try{installMetricNames(loader);installLabelRoles(loader);}
  catch(ReflectiveOperationException|RuntimeException error){Log.w(TAG,"Metric metadata unavailable",error);}
 }

 private void installMaterialMotion(ClassLoader loader){
  try{
   // No hidden API invocation: intercept the public Activity call's resource namespace.
   hook(android.content.ContextWrapper.class.getDeclaredMethod("getPackageName")).intercept(chain->{
    if(MaterialMotion.resourceRequest()&&chain.getThisObject() instanceof Activity)return "com.nsgm3";
    return chain.proceed();
   });
   deoptimize(Activity.class.getDeclaredMethod("overridePendingTransition",int.class,int.class));
   deoptimize(Activity.class.getDeclaredMethod("overridePendingTransition",int.class,int.class,int.class));
   hook(Activity.class.getDeclaredMethod("finish")).intercept(chain->{Object result=chain.proceed();Activity a=(Activity)chain.getThisObject();if(supports(a))MaterialMotion.close(a);return result;});
   MaterialMotion.enableResourceBridge();log(Log.INFO,TAG,"Activity animation namespace bridge ready");
  }catch(ReflectiveOperationException|RuntimeException error){log(Log.WARN,TAG,"Activity animation resource bridge unavailable",error);}
  try{
   // Resource-backed native effects: no separate property animation on Fragment roots.
   hook(android.view.animation.AnimationUtils.class.getDeclaredMethod("loadAnimation",Context.class,int.class)).intercept(chain->{
    android.view.animation.Animation animation=MaterialMotion.fragment((Context)chain.getArg(0),(Integer)chain.getArg(1));
    if(animation!=null)log(Log.INFO,TAG,"Fragment animation substituted "+chain.getArg(1));
    return animation==null?chain.proceed():animation;
   });
   // Bind only native Settings animation operations, before the controller wraps
   // exits in AnimationSet. No global draw hook or per-frame hierarchy traversal.
   Class<?> effect=loader.loadClass("androidx.fragment.app.c"),effectOperation=loader.loadClass("androidx.fragment.app.f");
   Field effectOwner=loader.loadClass("u5").getField("a"),fragment=effectOperation.getField("c");
   Field fragmentView=loader.loadClass("os").getField("G"),animationValue=loader.loadClass("lx").getField("b");
   deoptimize(loader.loadClass("androidx.fragment.app.d").getDeclaredMethod("b",java.util.ArrayList.class,boolean.class));
   hook(effect.getDeclaredMethod("j",Context.class)).intercept(chain->{
    Object result=chain.proceed();
    if(result!=null&&MaterialMotion.settings((Context)chain.getArg(0))){
     Object op=effectOwner.get(chain.getThisObject());
     View target=(View)fragmentView.get(fragment.get(op));
     if(target!=null)MaterialMotion.bindFragmentAnimation(animationValue.get(result),target);
    }
    return result;
   });
   // Restore clipping after native disappearing-view cleanup, not detach.
     Class<?> exitWrapper=loader.loadClass("rs");
     Field exitDone=exitWrapper.getField("d"),exitView=exitWrapper.getField("b");
     hook(exitWrapper.getDeclaredMethod("run")).intercept(chain->{
      Object result=chain.proceed();
      if(exitDone.getBoolean(chain.getThisObject()))MaterialMotion.nativeExitFinished((View)exitView.get(chain.getThisObject()));
      return result;
     });
     Class<?> transaction=loader.loadClass("ha"),manager=loader.loadClass("dt"),host=loader.loadClass("qs"),operation=loader.loadClass("mt");
   Field owner=transaction.getField("q"),attached=manager.getField("u"),context=host.getField("h"),operations=transaction.getField("a");
   Field[] animations={operation.getField("d"),operation.getField("e"),operation.getField("f"),operation.getField("g")};
   int[] resources={android.R.anim.slide_in_left,android.R.anim.fade_out,android.R.anim.fade_in,android.R.anim.slide_out_right};
   for(java.lang.reflect.Method method:loader.loadClass("com.qtrun.nsg.SettingsActivity").getDeclaredMethods())if(method.getName().equals("c"))deoptimize(method);
   hook(transaction.getDeclaredMethod("e",boolean.class)).intercept(chain->{
    Object controller=attached.get(owner.get(chain.getThisObject()));
    if(controller!=null){Context activity=(Context)context.get(controller);
     if(activity.getClass().getName().equals("com.qtrun.nsg.SettingsActivity")&&supports(activity)&&transaction.getField("g").getBoolean(chain.getThisObject())){
      MaterialMotion.register(activity);log(Log.INFO,TAG,"Settings native transaction slide registered");
      for(Object op:(java.util.List<?>)operations.get(chain.getThisObject())){
       boolean nativeEffect=false;for(Field field:animations)nativeEffect|=field.getInt(op)!=0;
       if(!nativeEffect)for(int i=0;i<animations.length;i++)animations[i].setInt(op,resources[i]);
      }
     }
    }
    return chain.proceed();
   });
  }catch(ReflectiveOperationException|RuntimeException error){log(Log.WARN,TAG,"Native motion integration unavailable",error);}
 }

 private void installSecondaryBinding(ClassLoader loader){
  try{
   Class<?> fragment=loader.loadClass("if0");
   Field decoration=fragment.getField("W");
   Field nativeDivider=loader.loadClass("gf0").getField("a"),dividerHeight=loader.loadClass("gf0").getField("b");
   hook(fragment.getDeclaredMethod("E",android.view.LayoutInflater.class,ViewGroup.class,android.os.Bundle.class)).intercept(chain->{
    Object result=chain.proceed();
    if(result instanceof View&&supports(((View)result).getContext())){
     Object divider=decoration.get(chain.getThisObject());nativeDivider.set(divider,null);dividerHeight.setInt(divider,0);
     SecondarySurfaces.preferencePage((View)result,(ViewGroup)chain.getArg(1));SecondarySurfaces.walk((View)result);
    }
    return result;
   });
   Class<?> adapter=loader.loadClass("lf0"),holder=loader.loadClass("sj0"),pref=loader.loadClass("androidx.preference.Preference");
   Field item=holder.getField("a"),target=pref.getField("n"),intent=pref.getField("m");
   java.lang.reflect.Method get=adapter.getDeclaredMethod("l",int.class);
   hook(adapter.getDeclaredMethod("f",holder,int.class)).intercept(chain->{
    Object result=chain.proceed();View row=(View)item.get(chain.getArg(0));
    if(supports(row.getContext())){
     Object preference=get.invoke(chain.getThisObject(),chain.getArg(1));
     SecondarySurfaces.boundPreference(row,target.get(preference)!=null||intent.get(preference)!=null);
    }
    return result;
   });
   hook(loader.loadClass("h20").getDeclaredMethod("getView",int.class,View.class,ViewGroup.class)).intercept(chain->{
    Object result=chain.proceed();if(result instanceof View&&supports(((View)result).getContext()))SecondarySurfaces.walk((View)result);return result;
   });
  }catch(ReflectiveOperationException|RuntimeException error){Log.w(TAG,"Secondary binding lifecycle unavailable",error);}
 }

 private void installTweaksColors(){
  try{
   hook(TextView.class.getDeclaredMethod("setTextColor",int.class)).intercept(chain->{
    Integer color=TweaksCompat.colorRole((TextView)chain.getThisObject());
    return color==null?chain.proceed():chain.proceed(new Object[]{color.intValue()});
   });
   hook(TextView.class.getDeclaredMethod("setTextColor",android.content.res.ColorStateList.class)).intercept(chain->{
    Integer color=TweaksCompat.colorRole((TextView)chain.getThisObject());
    return color==null?chain.proceed():chain.proceed(new Object[]{TweaksCompat.colorList((TextView)chain.getThisObject())});
   });
  }catch(ReflectiveOperationException|RuntimeException error){Log.w(TAG,"Tweaks color role guard unavailable",error);}
 }
 private void installTelemetryLayouts(ClassLoader loader)throws ReflectiveOperationException{
  TelemetryLayouts layouts=new TelemetryLayouts(loader);
  hook(layouts.createPage).intercept(chain->{
   Object result=chain.proceed();
   if(result instanceof View&&supports(((View)result).getContext()))try{
    layouts.stylePage(chain.getThisObject(),(View)result);
   }catch(ReflectiveOperationException|RuntimeException error){Log.w(TAG,"Telemetry layout unavailable",error);}
   return result;
  });
  Class<?> value=loader.loadClass("dh0");
  Field text=loader.loadClass("xg0").getField("a");
  for(String method:new String[]{"e","h"}){
   hook(value.getDeclaredMethod(method)).intercept(chain->{
    Object result=chain.proceed();
    try{TelemetryLayouts.styleConfigurationValue((View)text.get(chain.getThisObject()));}
    catch(IllegalAccessException|RuntimeException ignored){ /* Keep NSG's value rendering. */ }
    return result;
   });
  }
 }

 private void installCellTables(ClassLoader loader)throws ReflectiveOperationException{
  hook(android.view.LayoutInflater.class.getDeclaredMethod("inflate",int.class,ViewGroup.class,boolean.class))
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
   hook(loader.loadClass(fragment).getDeclaredMethod("E",android.view.LayoutInflater.class,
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
   hook(loader.loadClass(fragment).getDeclaredMethod("E",android.view.LayoutInflater.class,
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
  hook(android.widget.ListView.class.getDeclaredMethod("addHeaderView",View.class,Object.class,boolean.class))
     .intercept(chain->{
   DataMetricsLayout.alignLteColumns((View)chain.getThisObject(),(View)chain.getArg(0));
   return chain.proceed();
  });
  hook(loader.loadClass("a10").getDeclaredMethod("getView",int.class,View.class,ViewGroup.class))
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
  hook(metrics.drawChart).intercept(chain->{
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
  Class<?> signaling=loader.loadClass("x80");
  Field details=signaling.getField("e0");
  for(Class<?> fragment:new Class<?>[]{signaling,loader.loadClass("tp")}){
   hook(fragment.getDeclaredMethod("E",android.view.LayoutInflater.class,ViewGroup.class,android.os.Bundle.class))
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
   Class<?> activity=loader.loadClass(name);
   hook(activity.getDeclaredMethod("onResume")).intercept(chain->{
    Object result=chain.proceed();
    Activity screen=(Activity)chain.getThisObject();
    apply(screen,screen.getWindow(),false);
    return result;
   });
  }catch(ReflectiveOperationException|RuntimeException error){Log.w(TAG,"NSG screen lifecycle unavailable: "+name,error);}
 }

 private void installSignalBars(ClassLoader loader)throws ReflectiveOperationException{
  SignalRenderer renderer=new SignalRenderer(loader);
  Invoker<?,?> textDraw=getInvoker(TextView.class.getDeclaredMethod("onDraw",Canvas.class))
    .setType(Invoker.Type.ORIGIN);
  hook(renderer.hostDraw).intercept(chain->{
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
  rangeColors=colors;
  android.os.Handler main=new android.os.Handler(android.os.Looper.getMainLooper());
  for(java.lang.reflect.Method event:new java.lang.reflect.Method[]{colors.save,colors.reload}){
   hook(event).intercept(chain->{
    Object result=chain.proceed();
    if(android.os.Looper.myLooper()==main.getLooper())colors.rangesChanged();
    else main.post(colors::rangesChanged);
    return result;
   });
  }
 }

 private void installMetricNames(ClassLoader loader)throws ReflectiveOperationException{
  Class<?> cell=loader.loadClass("ch0");
  Field descriptor=cell.getField("g");
  Field property=descriptor.getType().getField("a");
  Field range=cell.getField("j");
  hook(cell.getDeclaredMethod("c",ViewGroup.class)).intercept(chain->{
   Object result=chain.proceed();
   if(result instanceof View&&supports(((View)result).getContext()))try{
    Object field=descriptor.get(chain.getThisObject());
    if(field!=null){
     String name=(String)property.get(field);
     SignalRenderer.markMetric((View)result,name);
     if(name!=null&&name.contains("_CQI"))range.setFloat(chain.getThisObject(),15f);
    }
   }catch(IllegalAccessException|RuntimeException ignored){ /* The original scale and colors still work. */ }
   return result;
  });
  Field renderedView=loader.loadClass("xg0").getField("a");
  Field sample=cell.getField("f");
  Field fixed=cell.getField("h");
  Class<?> progressView=loader.loadClass("com.qtrun.widget.textview.ProgressTextView");
  java.lang.reflect.Method extract=descriptor.getType().getMethod("a",Object.class);
  hook(cell.getDeclaredMethod("e")).intercept(chain->{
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
   Class<?> adapter=loader.loadClass(target[0]);
   hook(adapter.getDeclaredMethod(target[1],Object.class,descriptor.getType(),TextView.class)).intercept(chain->{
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
  Class<?> label=loader.loadClass("bh0");
  Field appearance=label.getField("g");
  hook(label.getDeclaredMethod("c",ViewGroup.class)).intercept(chain->{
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

 private boolean supports(Context context){
  if(!HOST.equals(context.getPackageName()))return false;
  if(supported!=null)return supported;
  try{
   PackageInfo host=context.getPackageManager().getPackageInfo(HOST,0);
   supported=("4.8.14".equals(host.versionName)&&host.getLongVersionCode()==4081430)||("4.8.15".equals(host.versionName)&&host.getLongVersionCode()==4081530);
   return supported;
  }catch(Exception error){Log.w(TAG,"Unable to identify host build",error);return false;}
 }

 private void apply(Context context,Window window,boolean dialog){
  if(window==null||!supports(context))return;
  try{M3ThemeHelper.attach(window,dialog,context.getClass().getName().equals("com.qtrun.nsg.AdvancedActivity"));}
  catch(RuntimeException error){Log.w(TAG,"Cannot style NSG window",error);}
 }
}
