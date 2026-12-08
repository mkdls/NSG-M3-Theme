package com.nsgm3;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

final class WeakRegistry<T> {
 private final ReferenceQueue<T> queue=new ReferenceQueue<>();
 private final Set<WeakReference<T>> entries=new HashSet<>();
 private void drain(){java.lang.ref.Reference<? extends T> ref;while((ref=queue.poll())!=null)entries.remove(ref);}
 synchronized void add(T item){drain();entries.add(new WeakReference<>(item,queue));}
 synchronized List<T> live(){
  drain();List<T> result=new ArrayList<>();
  entries.removeIf(ref->{T item=ref.get();if(item==null)return true;result.add(item);return false;});return result;
 }
 synchronized int size(){drain();return entries.size();}
}
