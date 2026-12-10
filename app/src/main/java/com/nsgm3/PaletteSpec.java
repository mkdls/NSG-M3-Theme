package com.nsgm3;
/** Module-owned dark semantic palettes. Data/technology colours are deliberately absent. */
final class PaletteSpec {
 enum Scheme {DEFAULT,GREEN,AMOLED_BLACK,OCEAN_BLUE,AMBER,SYSTEM_DYNAMIC}
 static final String[] NAMES={"Default","Green","AMOLED Black","Ocean Blue","Amber","System Dynamic"};
 static Scheme parse(String key){try{return Scheme.valueOf(key);}catch(RuntimeException e){return Scheme.DEFAULT;}}
 static final class Colors {
  final int primary,onPrimary,surface,surfaceContainer,surfaceContainerHigh,onSurface,onSurfaceVariant,outline,outlineVariant;
  Colors(int p,int op,int s,int c,int h,int t,int v,int o,int ov){primary=p;onPrimary=op;surface=s;surfaceContainer=c;surfaceContainerHigh=h;onSurface=t;onSurfaceVariant=v;outline=o;outlineVariant=ov;}
  boolean same(Colors c){return primary==c.primary&&onPrimary==c.onPrimary&&surface==c.surface&&surfaceContainer==c.surfaceContainer&&surfaceContainerHigh==c.surfaceContainerHigh&&onSurface==c.onSurface&&onSurfaceVariant==c.onSurfaceVariant&&outline==c.outline&&outlineVariant==c.outlineVariant;}
 }
 static final Colors DEFAULT=new Colors(0xffd0bcff,0xff381e72,0xff111115,0xff1c1b22,0xff272530,0xffe6e1e5,0xffb5afbd,0xff49454f,0xff2e2d38);
 static Colors preset(Scheme scheme){return switch(scheme){
  case GREEN -> new Colors(0xffb1d0b4,0xff173723,0xff101512,0xff1a211c,0xff252d27,0xffe0e8df,0xffbbc9bd,0xff87958a,0xff39453c);
  case AMOLED_BLACK -> new Colors(0xffd0bcff,0xff381e72,0xff000000,0xff101014,0xff1b1a20,0xffe6e1e5,0xffb5afbd,0xff77717e,0xff302d36);
  case OCEAN_BLUE -> new Colors(0xffa7c8f5,0xff073159,0xff0d131c,0xff17212e,0xff222e3d,0xffe0e6ef,0xffbdc7d6,0xff8793a3,0xff354253);
  case AMBER -> new Colors(0xffedc16e,0xff402d00,0xff17130d,0xff231e15,0xff30291e,0xffece2d4,0xffd0c3af,0xff9b8e79,0xff4b4030);
  default -> DEFAULT;
 };}
 interface SystemColors {int get(String name);}
 static Colors dynamic(SystemColors colors){
  try{Colors result=new Colors(colors.get("system_accent1_200"),colors.get("system_accent1_800"),colors.get("system_neutral1_900"),mix(colors.get("system_neutral1_900"),colors.get("system_neutral1_800"),.35f),colors.get("system_neutral1_800"),colors.get("system_neutral1_100"),colors.get("system_neutral2_200"),colors.get("system_neutral2_400"),colors.get("system_neutral2_700"));return readable(result)?result:DEFAULT;}
  catch(RuntimeException e){return DEFAULT;}
 }
 static boolean readable(Colors c){return contrast(c.onSurface,c.surfaceContainerHigh)>=4.5&&contrast(c.onSurfaceVariant,c.surfaceContainerHigh)>=4.5&&contrast(c.onPrimary,c.primary)>=4.5;}
 static double contrast(int a,int b){double x=luminance(a),y=luminance(b);return (Math.max(x,y)+.05)/(Math.min(x,y)+.05);}
 private static double luminance(int c){return .2126*linear((c>>16)&255)+.7152*linear((c>>8)&255)+.0722*linear(c&255);}
 private static double linear(int c){double s=c/255.0;return s<=.04045?s/12.92:Math.pow((s+.055)/1.055,2.4);}
 static int mix(int a,int b,float amount){int r=Math.round(((a>>16)&255)*(1-amount)+((b>>16)&255)*amount),g=Math.round(((a>>8)&255)*(1-amount)+((b>>8)&255)*amount),v=Math.round((a&255)*(1-amount)+(b&255)*amount);return 0xff000000|r<<16|g<<8|v;}
}
