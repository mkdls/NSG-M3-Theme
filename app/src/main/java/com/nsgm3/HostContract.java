package com.nsgm3;

import java.lang.reflect.Field;
import android.content.Context;
import android.view.View;
import java.util.Collection;

/** Minimal compatibility signatures, not host implementations. Checked before hook registration. */
final class HostContract {
 private static Field field(ClassLoader l,String owner,String name,Class<?> type)throws ReflectiveOperationException{
  Field f=HostProfile.type(l,owner).getField(name);
  if(!type.isAssignableFrom(f.getType()))throw new NoSuchFieldException(owner+"."+name+" type mismatch");
  return f;
 }
 static void settings(ClassLoader l)throws ReflectiveOperationException{
  Class<?> pref=HostProfile.type(l,"androidx.preference.Preference"),group=HostProfile.type(l,"androidx.preference.PreferenceGroup");
  Class<?> fragment=HostProfile.type(l,"ql"),manager=HostProfile.type(l,"if0").getField("X").getType();
  fragment.getMethod("e0",String.class);fragment.getMethod("o");
  pref.getConstructor(Context.class,android.util.AttributeSet.class);pref.getMethod("l",manager);
  for(String n:new String[]{"l","B","I"})pref.getDeclaredField(n);
  for(String n:new String[]{"E","h","i","f"})pref.getField(n);
  if(!Collection.class.isAssignableFrom(group.getDeclaredField("P").getType()))throw new NoSuchFieldException("Preference children");
  Class<?> click=HostProfile.type(l,"bf0");
  if(!click.isInterface()||click.getMethod(HostProfile.pick("d","c"),pref).getReturnType()!=void.class)throw new NoSuchMethodException("Preference click interface");
 }
 static void preferences(ClassLoader l)throws ReflectiveOperationException{
  field(l,"gf0","a",android.graphics.drawable.Drawable.class);field(l,"gf0","b",int.class);
  field(l,"sj0","a",View.class);field(l,"androidx.preference.Preference","n",String.class);
  field(l,"androidx.preference.Preference","m",android.content.Intent.class);
  Class<?> adapter=HostProfile.type(l,"lf0"),pref=HostProfile.type(l,"androidx.preference.Preference");
  if(!java.util.List.class.isAssignableFrom(adapter.getField("e").getType()))throw new NoSuchFieldException("Preference visible items");
  if(!pref.isAssignableFrom(HostProfile.type(l,"androidx.preference.PreferenceCategory")))throw new NoSuchMethodException("Preference category");
  if(adapter.getDeclaredMethod(HostProfile.pick("l","k"),int.class).getReturnType()!=pref)throw new NoSuchMethodException("Preference lookup");
  if(adapter.getDeclaredMethod(HostProfile.pick("f","e"),HostProfile.type(l,"sj0"),int.class).getReturnType()!=void.class)throw new NoSuchMethodException("Preference binding");
 }
 static void motion(ClassLoader l)throws ReflectiveOperationException{
  field(l,"ha","g",boolean.class);field(l,"ha","a",java.util.List.class);
  for(String n:new String[]{"d","e","f","g"})field(l,"mt",n,int.class);
  field(l,"os","G",View.class);field(l,"qs",HostProfile.pick("h","d"),Context.class);
  field(l,"rs","d",boolean.class);field(l,"rs","b",View.class);
  field(l,"lx","b",Object.class);
  HostProfile.type(l,"lx").getConstructor(android.view.animation.Animation.class);
 }
 static void telemetry(ClassLoader l)throws ReflectiveOperationException{
  field(l,"ah0","a",Collection.class);field(l,"xg0","a",View.class);
  for(String n:new String[]{"b","c","d","e"})field(l,"xg0",n,float.class);
 }
 static void chart(ClassLoader l)throws ReflectiveOperationException{
  field(l,"w20","f",Collection.class);field(l,"w20","h",Collection.class);
  Field axis=HostProfile.type(l,"w20").getField("c");
  if(axis.getType().getField("b").getType()!=float.class)throw new NoSuchFieldException("Chart display axis");
 }
 static void metrics(ClassLoader l)throws ReflectiveOperationException{
  field(l,"ch0","j",float.class);field(l,"ch0","h",boolean.class);
  field(l,"m8","a",String.class);field(l,"bh0","g",HostProfile.modern()?byte.class:int.class);field(l,"xg0","a",View.class);
 }
 private HostContract(){}
}
