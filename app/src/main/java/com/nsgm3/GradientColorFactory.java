package com.nsgm3;

import android.graphics.Color;
import android.util.LruCache;

/** Preserves the native start color and shades only the end of each fill. */
final class GradientColorFactory {
 private static final LruCache<Long,Stops> CACHE=new LruCache<>(96);
 static int track(){return ThemePalette.color(0xff25232e);}
 private static final float END_FACTOR=0.70f;


 private GradientColorFactory(){}

 static Stops from(int color){
  long key=((long)color<<32)|(track()&0xffffffffL);
  Stops cached=CACHE.get(key);
  if(cached!=null)return cached;
  int end=Color.argb(Color.alpha(color),Math.round(Color.red(color)*END_FACTOR),
     Math.round(Color.green(color)*END_FACTOR),Math.round(Color.blue(color)*END_FACTOR));
  Stops stops=new Stops(color,end,Color.luminance(composite(color,Color.alpha(color))));
  CACHE.put(key,stops);
  return stops;
 }

 private static int composite(int rgb,int alpha){
  int inv=255-alpha;
  return Color.rgb((Color.red(rgb)*alpha+Color.red(track())*inv)/255,
     (Color.green(rgb)*alpha+Color.green(track())*inv)/255,
     (Color.blue(rgb)*alpha+Color.blue(track())*inv)/255);
 }

 static final class Stops {
  final int start,end;
  final float peakLuminance;
  Stops(int start,int end,float peakLuminance){this.start=start;this.end=end;this.peakLuminance=peakLuminance;}
 }
}
