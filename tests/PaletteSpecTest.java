package com.nsgm3;
public final class PaletteSpecTest {
 static void check(boolean ok,String label){if(!ok)throw new AssertionError(label);}
 public static void main(String[] args){
  check(PaletteSpec.parse("unknown")==PaletteSpec.Scheme.DEFAULT,"unknown selection");
  check(PaletteSpec.parse(null)==PaletteSpec.Scheme.DEFAULT,"missing selection");
  check(PaletteSpec.NAMES.length==PaletteSpec.Scheme.values().length,"labels aligned");
  var d=PaletteSpec.DEFAULT;
  check(d.primary==0xffd0bcff&&d.surface==0xff111115&&d.surfaceContainer==0xff1c1b22&&d.surfaceContainerHigh==0xff272530&&d.onSurface==0xffe6e1e5,"build51 defaults");
  for(var scheme:PaletteSpec.Scheme.values()){
   var p=PaletteSpec.preset(scheme);
   check(PaletteSpec.readable(p),"text contrast "+scheme);
   check(p.surface!=p.surfaceContainer&&p.surfaceContainer!=p.surfaceContainerHigh,"surface hierarchy "+scheme);
   System.out.println(scheme+" normal-text contrast="+PaletteSpec.contrast(p.onSurfaceVariant,p.surfaceContainerHigh));
  }
  check(PaletteSpec.preset(PaletteSpec.Scheme.AMOLED_BLACK).surface==0xff000000,"AMOLED pure black");
  check(PaletteSpec.dynamic(name->{throw new IllegalStateException("unavailable");})==d,"resource failure fallback");
  check(PaletteSpec.dynamic(name->0xff888888)==d,"invalid contrast fallback");
  var dynamic=PaletteSpec.dynamic(name->switch(name){
   case "system_accent1_200" -> 0xffa7c8f5;case "system_accent1_800" -> 0xff073159;
   case "system_neutral1_900" -> 0xff0d131c;case "system_neutral1_800" -> 0xff222e3d;
   case "system_neutral1_100" -> 0xffe0e6ef;case "system_neutral2_200" -> 0xffbdc7d6;
   case "system_neutral2_400" -> 0xff8793a3;case "system_neutral2_700" -> 0xff354253;
   default -> throw new IllegalArgumentException(name);
  });
  check(dynamic!=d&&dynamic.primary==0xffa7c8f5,"system resources used");
  check(dynamic.same(PaletteSpec.preset(PaletteSpec.Scheme.OCEAN_BLUE))==false,"container is system derived");
  check(d.same(PaletteSpec.preset(PaletteSpec.Scheme.DEFAULT)),"stable default identity");
  System.out.println("PASS: palette presets, contrast, default baseline, dynamic source and fallback");
 }
}
