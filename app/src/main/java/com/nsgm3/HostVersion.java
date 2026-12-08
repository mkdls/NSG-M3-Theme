package com.nsgm3;

final class HostVersion {
 static boolean accepts(String name,long code){
  return "4.8.17".equals(name)&&code==4081730;
 }
 private HostVersion(){}
}
