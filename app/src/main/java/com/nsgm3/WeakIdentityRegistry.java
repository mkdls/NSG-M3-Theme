package com.nsgm3;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/** UI objects have identity equality. Values must never turn weak keys into strong roots. */
final class WeakIdentityRegistry<K,V> {
 private final WeakHashMap<K,WeakReference<V>> entries=new WeakHashMap<>();
 synchronized void put(K key,V value){entries.put(key,new WeakReference<>(value));}
 synchronized V get(K key){WeakReference<V> ref=entries.get(key);return ref==null?null:ref.get();}
 synchronized boolean remove(K key,V owner){if(get(key)!=owner)return false;entries.remove(key);return true;}
 synchronized void remove(K key){entries.remove(key);}
 synchronized List<V> values(){
  List<V> result=new ArrayList<>();
  entries.values().removeIf(ref->{V v=ref.get();if(v==null)return true;result.add(v);return false;});
  return result;
 }
 synchronized int size(){values();return entries.size();}
}
