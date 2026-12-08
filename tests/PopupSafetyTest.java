package com.nsgm3;
import android.animation.Animator;
import android.view.View;
import android.widget.PopupWindow;
public final class PopupSafetyTest {
 static int checks; static void check(boolean ok,String why){checks++;if(!ok)throw new AssertionError(why);}
 static Animator enter(PopupWindow p,View v){return p.enter.onAppear(null,v,null,null);}
 public static void main(String[] args){
  PopupWindow p=new PopupWindow();p.content=new View();PopupMotion.prepare(p);check(p.enter==null,"Non-list popup changed");
  p.content=new android.widget.ListView();View v=p.content;v.parent=new PopupWindow.PopupDecorView();PopupMotion.prepare(p);
  check(p.enter.duration==200&&p.exit.duration==140&&p.animationStyle==0,"Build50 timing/owner changed");
  Animator old=enter(p,v),next=enter(p,v);v.alpha=.7f;old.cancel();check(v.alpha==.7f,"Old cancel reset new popup");
  next.cancel();next.end();check(v.alpha==1&&v.sx==1&&v.sy==1&&next.listeners.isEmpty(),"Cancel did not restore/remove listener");
  Animator exit=p.exit.onDisappear(null,v,null,null);exit.end();check(v.alpha==1&&exit.listeners.isEmpty(),"Exit cleanup missing");
  for(int i=0;i<10000;i++){Animator a=enter(p,v);a.cancel();check(a.listeners.isEmpty(),"Listener retained");}
  check(v.alpha==1&&v.sx==1&&v.sy==1,"Stress left stale state");
  System.out.println("Popup cleanup checks passed: "+checks+" (framework doubles; no rendering/device claim)");
 }
}
