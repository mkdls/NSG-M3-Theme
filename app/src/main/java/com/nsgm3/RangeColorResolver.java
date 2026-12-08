package com.nsgm3;

import android.widget.TextView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.WeakHashMap;

/** Retains native binding inputs only so a paused view can redraw after a range edit. */
final class RangeColorResolver {
 private static final int BINDING_TAG=0x7e4d3315;
 private final WeakHashMap<TextView,Boolean> bound=new WeakHashMap<>();
 private final Object manager;
 private final Field properties,propertyName;
 private final Method selectColor;
 final Method save,reload;
 private int revision;

 RangeColorResolver(ClassLoader loader)throws ReflectiveOperationException{
  Class<?> type=HostProfile.type(loader,"com.qtrun.legend.LegendManager");
  Class<?> property=HostProfile.type(loader,"m8");
  manager=type.getField("e").get(null);
  properties=type.getField("c");
  propertyName=property.getField("a");
  selectColor=type.getMethod("a",property,double.class);
  save=type.getMethod("g",HostProfile.type(loader,"d20"));
  reload=type.getMethod("e");
 }

 void bind(TextView view,Object property,Object raw,boolean nativeFixed)throws ReflectiveOperationException{
  Binding binding=(Binding)view.getTag(BINDING_TAG);
  if(!(raw instanceof Number)||property==null){
   if(binding!=null)binding.valid=false;
   return;
  }
  if(binding==null){
   binding=new Binding();
   view.setTag(BINDING_TAG,binding);
   bound.put(view,Boolean.TRUE);
  }
  if(binding.property!=property){
   binding.property=property;
   binding.checkedRevision=-1;
   binding.mapped=((Map<?,?>)properties.get(manager)).containsKey(propertyName.get(property));
  }
  double value=((Number)raw).doubleValue();
  if(!binding.valid||Double.compare(binding.value,value)!=0||binding.nativeFixed!=nativeFixed)
   binding.checkedRevision=-1;
  binding.valid=true;
  binding.value=value;
  binding.nativeFixed=nativeFixed;
  binding.boundRevision=revision;
 }

 void rangesChanged(){
  revision++;
  for(TextView view:bound.keySet())if(view!=null)view.postInvalidateOnAnimation();
 }

 int color(TextView view,int nativeColor,boolean bler,float fraction){
  Binding binding=(Binding)view.getTag(BINDING_TAG);
  if(binding!=null&&binding.valid&&binding.mapped){
   if(!binding.nativeFixed&&binding.boundRevision==revision)return nativeColor;
   if(binding.checkedRevision!=revision){
    binding.checkedRevision=revision;
    try{
     binding.override=(Integer)selectColor.invoke(manager,binding.property,binding.value);
    }catch(ReflectiveOperationException|RuntimeException ignored){binding.override=null;}
   }
   return binding.override==null?nativeColor:binding.override;
  }
  if(bler)return fraction>.3f?0xffae424e:fraction>.1f?0xff95571d:0xff357245;
  return nativeColor;
 }

 private static final class Binding {
  Object property;
  double value;
  int boundRevision,checkedRevision;
  boolean valid,mapped,nativeFixed;
  Integer override;
 }
}
