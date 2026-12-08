package com.nsgm3;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/** Dependency-free regression tests; run with assertions independent of JVM -ea. */
public final class CoreSafetyTest {
 static int checks;
 static void check(boolean ok,String message){checks++;if(!ok)throw new AssertionError(message);}
 static void collect(WeakReference<?> ref)throws Exception{
  for(int i=0;i<40&&ref.get()!=null;i++){System.gc();Thread.sleep(25);}
  check(ref.get()==null,"Object retained after GC retries");
 }
 public static void main(String[] args)throws Exception{
  check(!HostVersion.accepts("4.8.15",4081530),"Retired host accepted");
  check(!HostVersion.accepts("4.8.14",4081430),"Retired host accepted");
  check(!HostVersion.accepts("4.8.15",4081431),"Wrong code accepted");
  check(!HostVersion.accepts("4.8.16",4081530),"Unknown name accepted");
  check(!HostVersion.accepts(null,0),"Missing version accepted");
  HookTransaction preflight=new HookTransaction();final int[] installed={0};
  try{preflight.stage(()->{installed[0]++;return ()->{};});throw new NoSuchFieldException("structure mismatch");}catch(ReflectiveOperationException expected){preflight.abort();}
  check(installed[0]==0&&!preflight.active(),"Preflight failure installed hooks");
  List<Integer> events=new ArrayList<>();HookTransaction transaction=new HookTransaction();
  transaction.stage(()->{check(!transaction.active(),"Partial callbacks active");events.add(1);return ()->events.add(-1);});
  transaction.stage(()->{throw new IllegalStateException("simulated registration failure");});
  try{transaction.commit();throw new AssertionError("Failure swallowed");}catch(IllegalStateException expected){}
  check(!transaction.active()&&events.equals(List.of(1,-1)),"Partial install not rolled back");
  transaction.abort();check(events.size()==2,"Rollback not idempotent");
  HookTransaction error=new HookTransaction();error.stage(()->()->events.add(2));error.stage(()->{throw new LinkageError("missing ABI");});
  try{error.commit();}catch(LinkageError expected){}check(!error.active()&&events.contains(2),"Error rollback missing");
  HookTransaction committed=new HookTransaction();committed.stage(()->()->{});committed.commit();check(committed.active(),"Commit not enabled");committed.abort();check(!committed.active(),"Abort not inert");
  WeakIdentityRegistry<Object,Object> owners=new WeakIdentityRegistry<>();Object view=new Object(),old=new Object(),current=new Object();
  owners.put(view,old);owners.put(view,current);check(!owners.remove(view,old),"Stale cleanup removed replacement");
  check(owners.get(view)==current,"New owner lost");check(owners.remove(view,current),"Current owner not removed");
  Object key=new Object(),value=new Object();owners.put(key,value);WeakReference<Object> weakValue=new WeakReference<>(value);value=null;collect(weakValue);check(owners.size()==0,"Dead values not pruned");
  WeakRegistry<Object> labels=new WeakRegistry<>();List<Object> live=new ArrayList<>();
  for(int i=0;i<10000;i++){Object label=new Object();live.add(label);labels.add(label);}
  check(labels.size()==10000,"Live labels missing");WeakReference<Object> marker=new WeakReference<>(live.get(0));live.clear();collect(marker);
  labels.add(new Object());check(labels.size()<100,"Reference queue not drained on bind");
  System.out.println("Core safety checks passed: "+checks);
 }
}
