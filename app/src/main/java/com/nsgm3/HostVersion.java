package com.nsgm3;

final class HostVersion {
 static boolean accepts(String name,long code){
  return "4.8.18".equals(name)&&code==4081830;
 }
 private HostVersion(){}
}
