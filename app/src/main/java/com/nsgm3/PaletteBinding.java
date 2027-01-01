package com.nsgm3;

import android.view.View;

/** Reapplies colors installed by one-time layout hooks without running those hooks again. */
final class PaletteBinding {
 private static final int TAG=0x7e4d33d3;
 private Runnable text,decoration;
 private int revision=-1;

 private static PaletteBinding get(View view){
  if(view.getTag(TAG) instanceof PaletteBinding binding)return binding;
  PaletteBinding binding=new PaletteBinding();
  view.setTag(TAG,binding);
  return binding;
 }

 static void text(View view,Runnable update){
  get(view).text=update;
  update.run();
 }

 static void decoration(View view,Runnable update){
  get(view).decoration=update;
  update.run();
 }

 static void refresh(View view){
  if(!(view.getTag(TAG) instanceof PaletteBinding binding)||binding.revision==ThemePalette.revision())return;
  binding.revision=ThemePalette.revision();
  if(binding.decoration!=null)binding.decoration.run();
  if(binding.text!=null)binding.text.run();
  view.invalidate();
 }
}
