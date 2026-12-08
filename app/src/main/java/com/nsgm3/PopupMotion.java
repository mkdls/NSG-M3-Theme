package com.nsgm3;

import android.animation.*;
import android.transition.*;
import android.view.*;
import android.widget.PopupWindow;

/** Animate the actual popup surface and its bound content as one anchored layer. */
final class PopupMotion extends Visibility {
 private static final int OWNER_TAG=0x7e4d3352;
 private final boolean entering;
 private PopupMotion(boolean entering){this.entering=entering;setDuration(entering?200:140);setInterpolator(new android.view.animation.PathInterpolator(.2f,0,0,1));}
 static void prepare(PopupWindow popup){
  // Limit anchored motion to list menus/dropdowns, not signaling tool windows.
  View content=popup.getContentView();
  if(!(content instanceof android.widget.ListView))return;
  popup.setAnimationStyle(0);popup.setElevation(4*content.getResources().getDisplayMetrics().density);
  popup.setEnterTransition(new PopupMotion(true));popup.setExitTransition(new PopupMotion(false));
 }
 private Animator motion(View view,boolean appear){
  ViewParent parent=view.getParent();
  if(!(parent instanceof View)||!parent.getClass().getName().equals("android.widget.PopupWindow$PopupDecorView"))return null;
  view.setPivotX(view.getWidth());view.setPivotY(0);
  AnimatorSet set=new AnimatorSet();float start=appear?.96f:1,end=appear?1:.98f;
  set.playTogether(ObjectAnimator.ofFloat(view,View.SCALE_X,start,end),ObjectAnimator.ofFloat(view,View.SCALE_Y,start,end),ObjectAnimator.ofFloat(view,View.ALPHA,appear?0:1,appear?1:0));
  Object owner=new Object();view.setTag(OWNER_TAG,owner);
  java.lang.ref.WeakReference<View> target=new java.lang.ref.WeakReference<>(view);
  set.addListener(new AnimatorListenerAdapter(){
   private void cleanup(Animator animation){
    View current=target.get();
    if(current!=null&&current.getTag(OWNER_TAG)==owner){current.setScaleX(1);current.setScaleY(1);current.setAlpha(1);current.setTag(OWNER_TAG,null);}
    animation.removeListener(this);
   }
   @Override public void onAnimationCancel(Animator a){cleanup(a);}
   @Override public void onAnimationEnd(Animator a){cleanup(a);}
  });
  return set;
 }
 @Override public Animator onAppear(ViewGroup root,View view,TransitionValues start,TransitionValues end){return entering?motion(view,true):null;}
 @Override public Animator onDisappear(ViewGroup root,View view,TransitionValues start,TransitionValues end){return entering?null:motion(view,false);}
}
