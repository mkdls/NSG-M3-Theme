package com.nsgm3;

final class HostVersion {
 static boolean accepts(String name,long code){
  return ("4.8.14".equals(name)&&code==4081430)||("4.8.15".equals(name)&&code==4081530)||("4.8.17".equals(name)&&code==4081730);
 }
 private HostVersion(){}
}
