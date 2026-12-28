package com.nsgm3;

/** Exact build profiles; entries are compatibility identifiers, never host implementations. */
final class HostProfile {
 private static volatile boolean modern;
 static synchronized void select(String name,long code){
  if(!HostVersion.accepts(name,code))throw new IllegalArgumentException("Unsupported NSG build");
  modern="4.8.18".equals(name);
 }
 static boolean modern(){return modern;}
 static String pick(String previous,String current){return modern?current:previous;}
 static Class<?> type(ClassLoader loader,String logical)throws ClassNotFoundException{
  return loader.loadClass(name(logical));
 }
 static String name(String logical){
  if(!modern)return logical;
  return switch(logical){
   case "messageAdapter" -> "yo";
   case "messageAdapterBase" -> "k70";
   case "a10" -> "d00";
   case "ab0" -> "o90";
   case "ah0" -> "kf0";
   case "b10" -> "e00";
   case "bb0" -> "p90";
   case "bf0" -> "md0";
   case "bh0" -> "lf0";
   case "c10" -> "f00";
   case "cb0" -> "q90";
   case "ch0" -> "mf0";
   case "d10" -> "g00";
   case "d20" -> "g10";
   case "db0" -> "r90";
   case "dh0" -> "nf0";
   case "dt" -> "fs";
   case "e10" -> "h00";
   case "eb0" -> "s90";
   case "f10" -> "i00";
   case "fb0" -> "t90";
   case "g10" -> "j00";
   case "gb0" -> "u90";
   case "gf0" -> "rd0";
   case "h10" -> "k00";
   case "h20" -> "k10";
   case "ha" -> "ga";
   case "hb0" -> "v90";
   case "i10" -> "l00";
   case "ib0" -> "w90";
   case "id0" -> "wb0";
   case "if0" -> "td0";
   case "j10" -> "m00";
   case "jb0" -> "x90";
   case "k10" -> "n00";
   case "kb0" -> "y90";
   case "l10" -> "o00";
   case "la0" -> "z80";
   case "lb0" -> "z90";
   case "lf0" -> "wd0";
   case "lx" -> "j11";
   case "m10" -> "p00";
   case "m8" -> "l8";
   case "ma0" -> "a90";
   case "mb0" -> "aa0";
   case "mt" -> "ns";
   case "n10" -> "q00";
   case "na0" -> "b90";
   case "nb0" -> "ba0";
   case "nc" -> "ic";
   case "oa0" -> "c90";
   case "ob0" -> "ca0";
   case "os" -> "qr";
   case "pa0" -> "d90";
   case "pb0" -> "da0";
   case "qa0" -> "e90";
   case "ql" -> "vk";
   case "qs" -> "sr";
   case "qv" -> "tu";
   case "r31" -> "j11";
   case "ra0" -> "f90";
   case "rs" -> "tr";
   case "sa0" -> "g90";
   case "sj0" -> "zh0";
   case "ss" -> "ur";
   case "sv" -> "vu";
   case "ta0" -> "h90";
   case "tp" -> "zo";
   case "u5" -> "t5";
   case "ua0" -> "i90";
   case "v00" -> "yz";
   case "va0" -> "j90";
   case "w00" -> "zz";
   case "w20" -> "z10";
   case "wa0" -> "k90";
   case "x80" -> "n70";
   case "xa0" -> "l90";
   case "xg0" -> "hf0";
   case "y00" -> "b00";
   case "ya0" -> "m90";
   case "yg0" -> "if0";
   case "z00" -> "c00";
   case "za0" -> "n90";
   default -> logical;
  };
 }
 static boolean matchesName(String actual,String logical){
  String mapped=name(logical);
  return mapped.equals(actual)||("defpackage."+mapped).equals(actual);
 }
 static String logicalName(Class<?> type){
  String actual=type.getName();
  if(!modern)return actual;
  return switch(actual){
   case "d00" -> "a10";
   case "o90" -> "ab0";
   case "e00" -> "b10";
   case "p90" -> "bb0";
   case "f00" -> "c10";
   case "q90" -> "cb0";
   case "g00" -> "d10";
   case "r90" -> "db0";
   case "h00" -> "e10";
   case "s90" -> "eb0";
   case "i00" -> "f10";
   case "t90" -> "fb0";
   case "j00" -> "g10";
   case "u90" -> "gb0";
   case "k00" -> "h10";
   case "v90" -> "hb0";
   case "l00" -> "i10";
   case "w90" -> "ib0";
   case "m00" -> "j10";
   case "x90" -> "jb0";
   case "n00" -> "k10";
   case "y90" -> "kb0";
   case "o00" -> "l10";
   case "z80" -> "la0";
   case "z90" -> "lb0";
   case "p00" -> "m10";
   case "a90" -> "ma0";
   case "aa0" -> "mb0";
   case "q00" -> "n10";
   case "b90" -> "na0";
   case "ba0" -> "nb0";
   case "c90" -> "oa0";
   case "ca0" -> "ob0";
   case "d90" -> "pa0";
   case "da0" -> "pb0";
   case "e90" -> "qa0";
   case "f90" -> "ra0";
   case "g90" -> "sa0";
   case "h90" -> "ta0";
   case "i90" -> "ua0";
   case "yz" -> "v00";
   case "j90" -> "va0";
   case "zz" -> "w00";
   case "k90" -> "wa0";
   case "l90" -> "xa0";
   case "b00" -> "y00";
   case "m90" -> "ya0";
   case "c00" -> "z00";
   case "n90" -> "za0";
   case "if0" -> "yg0";
   default -> actual;
  };
 }
 private HostProfile(){}
}
