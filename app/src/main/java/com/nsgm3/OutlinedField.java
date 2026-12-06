package com.nsgm3;

import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.widget.EditText;
import android.view.View;
import java.lang.reflect.Method;

/** One outlined box; reads only validation presence, never input content. */
final class OutlinedField extends GradientDrawable {
 private final EditText editor;
 private final int surface,outline,primary,disabled;
 private final float density;
 private final View host;
 private final Method errorGetter;
 private int lastColor=0,lastWidth=-1;
 OutlinedField(EditText editor,int surface,int outline,int primary,int disabled,int radius){
  this.editor=editor;this.surface=surface;this.outline=outline;this.primary=primary;this.disabled=disabled;
  density=editor.getResources().getDisplayMetrics().density;
  setColor(surface);setCornerRadius(radius);
  View found=null;Method getter=null;
  for(android.view.ViewParent p=editor.getParent();p instanceof View;p=p.getParent())
   if(p.getClass().getName().equals("com.google.android.material.textfield.TextInputLayout")){
    found=(View)p;try{getter=p.getClass().getMethod("getError");}catch(ReflectiveOperationException ignored){}break;
   }
  host=found;errorGetter=getter;
 }
 @Override public boolean isStateful(){return true;}
 @Override protected boolean onStateChange(int[] states){super.onStateChange(states);invalidateSelf();return true;}
 @Override public void draw(Canvas canvas){
  boolean error=editor.getError()!=null;
  if(host!=null&&errorGetter!=null)try{error|=errorGetter.invoke(host)!=null;}catch(ReflectiveOperationException ignored){}
  int color=!editor.isEnabled()?disabled:error?0xffffb4ab:editor.hasFocus()?primary:outline;
  int width=Math.max(1,Math.round(density*(editor.hasFocus()?2:1)));
  if(color!=lastColor||width!=lastWidth){lastColor=color;lastWidth=width;setStroke(width,color);}
  super.draw(canvas);
 }
}
