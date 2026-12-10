package com.nsgm3;
import java.util.*;
public final class PreferenceGroupBindingTest {
 static int checks;
 static void eq(int expected,int actual){checks++;if(expected!=actual)throw new AssertionError(expected+" != "+actual);}
 static final class Category {}
 public static final class Adapter {public List<Object> items=new ArrayList<>();}
 public static void main(String[] args)throws Exception{
  Object a=new Object(),b=new Object(),c=new Object(),d=new Object(),head=new Category();
  List<Object> list=new ArrayList<>(Arrays.asList(a,b,head,c,d));
  eq(18,PreferenceGroupBinding.edges(list,a,x->x instanceof Category));
  eq(20,PreferenceGroupBinding.edges(list,b,x->x instanceof Category));
  eq(17,PreferenceGroupBinding.edges(list,head,x->x instanceof Category));
  eq(18,PreferenceGroupBinding.edges(list,c,x->x instanceof Category));
  eq(20,PreferenceGroupBinding.edges(list,d,x->x instanceof Category));
  // A viewport containing only b must not round its top; source a still exists.
  list.add(1,new Object());eq(20,PreferenceGroupBinding.edges(list,b,x->x instanceof Category));
  list.remove(c);eq(22,PreferenceGroupBinding.edges(list,d,x->x instanceof Category));
  list.remove(d);eq(0,PreferenceGroupBinding.edges(list,d,x->x instanceof Category));
  eq(0,PreferenceGroupBinding.edges(null,a,x->false));
  Adapter adapter=new Adapter();adapter.items.addAll(Arrays.asList(head,a,b));
  PreferenceGroupBinding binding=new PreferenceGroupBinding(adapter,b,Adapter.class.getField("items"),Category.class,true);
  eq(28,binding.role());adapter.items.add(c);eq(24,binding.role());adapter.items.remove(b);eq(8,binding.role());
  adapter.items=null;eq(8,binding.role());
  System.out.println("Preference grouping: "+checks+" checks passed");
 }
}
