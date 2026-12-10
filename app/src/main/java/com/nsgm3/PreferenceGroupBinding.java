package com.nsgm3;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.List;
import java.util.function.Predicate;
/** Presentation metadata only. Never keeps an adapter, Preference or Activity alive. */
final class PreferenceGroupBinding {
 static final int HEADING=1,TOP=2,BOTTOM=4,NAVIGATION=8,KNOWN=16;
 private final WeakReference<Object> adapter,preference;
 private final Field items;
 private final Class<?> category;
 private final boolean navigation;
 PreferenceGroupBinding(Object adapter,Object preference,Field items,Class<?> category,boolean navigation){
  this.adapter=new WeakReference<>(adapter);this.preference=new WeakReference<>(preference);
  this.items=items;this.category=category;this.navigation=navigation;
 }
 int role(){
  Object owner=adapter.get(),item=preference.get();if(owner==null||item==null)return 0;
  try{return edges((List<?>)items.get(owner),item,category::isInstance)|(navigation?NAVIGATION:0);}
  catch(IllegalAccessException|RuntimeException unavailable){return 0;}
 }
 static int edges(List<?> items,Object item,Predicate<Object> heading){
  if(items==null||item==null)return 0;
  int position=-1;for(int i=0;i<items.size();i++)if(items.get(i)==item){position=i;break;}
  if(position<0)return 0;
  if(heading.test(item))return KNOWN|HEADING;
  return KNOWN|(position==0||heading.test(items.get(position-1))?TOP:0)
   |(position+1==items.size()||heading.test(items.get(position+1))?BOTTOM:0);
 }
}
