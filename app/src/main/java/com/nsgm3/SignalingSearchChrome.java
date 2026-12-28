package com.nsgm3;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

/** Presentation of the verified Tweaks search strip, including Export reparenting.
 * No listeners, input semantics, text, focusability or search state are replaced. */
final class SignalingSearchChrome {
 private static final int OWNER="nsg_search_bar_added".hashCode(), BOUND=0x7e4d33c1;
 private record Binding(Object palette,int childRole){}
 private SignalingSearchChrome(){}
 static boolean row(View view){
  if(!(view instanceof LinearLayout g)||g.getOrientation()!=LinearLayout.HORIZONTAL||g.getChildCount()!=5
    ||!(g.getChildAt(0) instanceof EditText)||!(g.getChildAt(1) instanceof TextView)
    ||g.getChildAt(1) instanceof Button)return false;
  for(int i=2;i<5;i++)if(!(g.getChildAt(i) instanceof Button))return false;
  // The original frame remains tagged even when Export moves the strip into a header.
  View ancestor=g;
  for(int i=0;i<16&&ancestor!=null;i++){
   if("nsg_search_bar_added".equals(ancestor.getTag(OWNER)))return true;
   ancestor=ancestor.getParent() instanceof View v?v:null;
  }
  return false;
 }
 static boolean control(View view){return view.getParent() instanceof View p&&row(p);}
 static void style(View view){
  if(!row(view))return;
  LinearLayout g=(LinearLayout)view;PaletteSpec.Colors p=ThemePalette.current();
  g.setGravity(Gravity.CENTER_VERTICAL);
  if(g.getMinimumHeight()!=dp(g,56))g.setMinimumHeight(dp(g,56));
  ViewGroup.LayoutParams parent=g.getLayoutParams();
  if(parent!=null&&parent.height!=ViewGroup.LayoutParams.WRAP_CONTENT){parent.height=ViewGroup.LayoutParams.WRAP_CONTENT;g.setLayoutParams(parent);}
  if(!(g.getTag(BOUND) instanceof Binding b)||b.palette()!=p){
   g.setBackgroundColor(p.surfaceContainer);g.setPadding(dp(g,4),dp(g,4),dp(g,4),dp(g,4));
   g.setTag(BOUND,new Binding(p,-1));
  }
  for(int i=0;i<5;i++){
   TextView t=(TextView)g.getChildAt(i);
   // Check geometry on each bounded tree pass: another module may adopt it later.
   int width=i==0?0:i==1?ViewGroup.LayoutParams.WRAP_CONTENT:dp(g,48),height=dp(g,48);
   float weight=i==0?1:0;
   if(t.getLayoutParams() instanceof LinearLayout.LayoutParams lp){
    int margin=i==0?dp(g,4):i==1?dp(g,2):0;
    if(lp.width!=width||lp.height!=height||lp.weight!=weight||lp.leftMargin!=margin||lp.rightMargin!=margin||lp.topMargin!=0||lp.bottomMargin!=0){
     lp.width=width;lp.height=height;lp.weight=weight;lp.setMargins(margin,0,margin,0);t.setLayoutParams(lp);
    }
   }
   if(t.getTag(BOUND) instanceof Binding b&&b.palette()==p&&b.childRole()==i)continue;
   ThemeFonts.apply(t,i>=2);t.setTextSize(i==1?12:14);t.setSingleLine(true);t.setIncludeFontPadding(true);
   t.setGravity(i==0?Gravity.START|Gravity.CENTER_VERTICAL:Gravity.CENTER);
   t.setMinimumWidth(0);t.setMinimumHeight(0);t.setBackgroundTintList(null);
   if(t instanceof Button button){button.setMinWidth(0);button.setMinHeight(0);button.setAllCaps(false);button.setStateListAnimator(null);button.setElevation(0);}
   t.setPaddingRelative(i==0?dp(t,10):0,0,i==0?dp(t,10):0,0);
   if(i==0){
    StateListDrawable input=new StateListDrawable();
    input.addState(new int[]{android.R.attr.state_focused},shape(t,p.surfaceContainerHigh,p.primary));
    input.addState(new int[]{},shape(t,p.surfaceContainerHigh,p.outline));t.setBackground(input);
    t.setTextColor(p.onSurface);((EditText)t).setHintTextColor(p.onSurfaceVariant);
   }else if(i==1){t.setTextColor(p.onSurfaceVariant);t.setBackground(null);}
   else{
    GradientDrawable body=shape(t,Color.TRANSPARENT,Color.TRANSPARENT);
    t.setBackground(new RippleDrawable(ColorStateList.valueOf((p.primary&0xffffff)|0x33000000),body,shape(t,Color.WHITE,Color.TRANSPARENT)));
    // Aa's active yellow and its transitions remain owned by Tweaks.
    if(i!=2)t.setTextColor(new ColorStateList(new int[][]{{-android.R.attr.state_enabled},{}},new int[]{p.onSurfaceVariant,p.primary}));
    if(t.getContentDescription()==null)t.setContentDescription(i==2?"Case-sensitive search":i==3?"Previous search match":"Search or next match");
   }
   t.setTag(BOUND,new Binding(p,i));
  }
 }
 private static GradientDrawable shape(View v,int fill,int stroke){GradientDrawable d=new GradientDrawable();d.setColor(fill);d.setCornerRadius(dp(v,10));if(stroke!=Color.TRANSPARENT)d.setStroke(dp(v,1),stroke);return d;}
 private static int dp(View v,int value){return Math.round(v.getResources().getDisplayMetrics().density*value);}
}
