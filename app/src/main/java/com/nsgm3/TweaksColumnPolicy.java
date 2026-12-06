package com.nsgm3;

/** Exact column order used by NSG Tweaks v12; no data access. */
final class TweaksColumnPolicy {
 static final int[] NR_ARFCN={3,12,10,9,22,22,22};
 static final int[] NR_BW={3,18,10,9,10,17,17,16};
 static final int[] LTE_BW_SNR={5,10,9,17,14,15,15,15};
 static int[] select(int count,boolean lte,boolean nr,boolean originalCellRow){
  if(lte&&count==8)return LTE_BW_SNR;
  if(nr&&count==7)return NR_ARFCN;
  if((nr||originalCellRow)&&count==8)return NR_BW;
  return null;
 }
 static int sum(int[] weights){int sum=0;for(int w:weights)sum+=w;return sum;}
 private TweaksColumnPolicy(){}
}
