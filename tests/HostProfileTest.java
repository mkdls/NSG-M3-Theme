package com.nsgm3;
/** Profile selection regression; host binary structure is checked separately, never bundled. */
public final class HostProfileTest {
 static int checks;
 static void check(boolean b){checks++;if(!b)throw new AssertionError("Profile check "+checks);}
 public static void main(String[] args)throws Exception {
  for(String version:new String[]{"4.8.14","4.8.15","4.8.17"}){
   try{HostProfile.select(version,version.equals("4.8.14")?4081430:version.equals("4.8.15")?4081530:4081730);throw new AssertionError("Retired host accepted");}
   catch(IllegalArgumentException expected){checks++;}
  }
  HostProfile.select("4.8.18",4081830);
  check(HostProfile.matchesName("kf0","ah0"));check(HostProfile.matchesName("defpackage.kf0","ah0"));
  check(!HostProfile.matchesName("ah0","ah0"));check(!HostProfile.matchesName("other.kf0","ah0"));
  check(HostProfile.matchesName("vu","sv"));check(HostProfile.matchesName("defpackage.vu","sv"));
  check(!HostProfile.matchesName("sv","sv"));check(!HostProfile.matchesName("other.vu","sv"));
  check(HostProfile.modern());check(HostProfile.name("a10").equals("d00"));
  check(HostProfile.name("lf0").equals("wd0"));check(HostProfile.pick("l","k").equals("k"));
  check(HostProfile.name("r31").equals("j11"));check(HostProfile.name("bh0").equals("lf0"));
  check(HostProfile.name("va0").equals("j90"));check(HostProfile.name("lb0").equals("z90"));
  check(HostProfile.name("android.app.Activity").equals("android.app.Activity"));
  check(HostProfile.type(HostProfileTest.class.getClassLoader(),"java.lang.String")==String.class);
  for(String version:new String[]{"4.8.16","4.8.19","4.8.18"}){
   try{HostProfile.select(version,4081700);throw new AssertionError("Accepted unknown identity");}
   catch(IllegalArgumentException expected){checks++;}
   check(HostProfile.modern()); // Rejected selection cannot alter the active mapping.
  }
  System.out.println("PASS: "+checks+" host profile checks (exact identity, latest-only mapping, rejected selection isolation).");
 }
}
