package com.nsgm3;

import java.util.ArrayList;
import java.util.List;

/** Resolve the complete feature first; callbacks stay inert until every hook commits. */
final class HookTransaction {
 @FunctionalInterface interface Install { Runnable install(); }
 private final List<Install> pending=new ArrayList<>();
 private final List<Runnable> undo=new ArrayList<>();
 private volatile boolean active;
 boolean active(){return active;}
 void stage(Install step){if(active)throw new IllegalStateException("Already committed");pending.add(step);}
 void commit(){
  try{for(Install step:pending)undo.add(step.install());active=true;pending.clear();}
  catch(RuntimeException|Error error){abort();throw error;}
 }
 void abort(){
  active=false;pending.clear();
  for(int i=undo.size()-1;i>=0;i--)try{undo.get(i).run();}catch(RuntimeException|Error ignored){/* Inert callbacks remain safe if a framework refuses removal. */}
  undo.clear();
 }
}
