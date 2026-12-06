package com.nsgm3;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Draws the checked-in Material Symbols paths without compiled resource inflation.
 * Supports precisely the M/L/H/V/Q/T/Z commands used by these assets, failing closed
 * for unsupported assets. Parsing occurs once per symbol, never during drawing. */
final class SymbolPath extends Drawable {
 private final Path path;
 private final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);
 private final ColorStateList colors;
 private final int size;
 SymbolPath(Path path,ColorStateList colors,int size){this.path=path;this.colors=colors;this.size=size;onStateChange(getState());}
 @Override public int getIntrinsicWidth(){return size;}
 @Override public int getIntrinsicHeight(){return size;}
 @Override public boolean isStateful(){return colors.isStateful();}
 @Override protected boolean onStateChange(int[] state){int color=colors.getColorForState(state,colors.getDefaultColor());boolean changed=color!=paint.getColor();paint.setColor(color);if(changed)invalidateSelf();return changed;}
 @Override public void draw(Canvas canvas){Rect b=getBounds();int save=canvas.save();canvas.translate(b.left,b.top);canvas.scale(b.width()/960f,b.height()/960f);canvas.translate(0,960);canvas.drawPath(path,paint);canvas.restoreToCount(save);}
 @Override public void setAlpha(int value){paint.setAlpha(value);invalidateSelf();}
 @Override public void setColorFilter(ColorFilter filter){paint.setColorFilter(filter);invalidateSelf();}
 @Override public int getOpacity(){return PixelFormat.TRANSLUCENT;}
 static Path parse(String data){
  ArrayList<String> tokens=new ArrayList<>();
  Matcher match=Pattern.compile("[A-Za-z]|[-+]?(?:[0-9]*\\.[0-9]+|[0-9]+(?:\\.[0-9]*)?)(?:[eE][-+]?[0-9]+)?").matcher(data);
  while(match.find())tokens.add(match.group());
  Path result=new Path();float x=0,y=0,startX=0,startY=0,controlX=0,controlY=0;char command=0,previous=0;
  for(int i=0;i<tokens.size();){
   String token=tokens.get(i);
   if(Character.isLetter(token.charAt(0))){command=token.charAt(0);i++;}
   char op=Character.toUpperCase(command);boolean relative=Character.isLowerCase(command);
   if(op=='Z'){result.close();x=startX;y=startY;controlX=x;controlY=y;previous=command;command=0;continue;}
   int count=op=='H'||op=='V'?1:op=='M'||op=='L'||op=='T'?2:op=='Q'?4:0;
   if(count==0||i+count>tokens.size())throw new IllegalArgumentException("Unsupported symbol command: "+command);
   float a=Float.parseFloat(tokens.get(i++)),b=count>1?Float.parseFloat(tokens.get(i++)):0;
   if(op=='H'){x=relative?x+a:a;result.lineTo(x,y);}
   else if(op=='V'){y=relative?y+a:a;result.lineTo(x,y);}
   else if(op=='Q'){
    float endX=Float.parseFloat(tokens.get(i++)),endY=Float.parseFloat(tokens.get(i++));
    controlX=relative?x+a:a;controlY=relative?y+b:b;
    x=relative?x+endX:endX;y=relative?y+endY:endY;result.quadTo(controlX,controlY,x,y);
   }else {
    float endX=relative?x+a:a,endY=relative?y+b:b;
    if(op=='M'){result.moveTo(endX,endY);startX=endX;startY=endY;}
    else if(op=='T'){
     char prev=Character.toUpperCase(previous);float cx=prev=='Q'||prev=='T'?2*x-controlX:x,cy=prev=='Q'||prev=='T'?2*y-controlY:y;
     result.quadTo(cx,cy,endX,endY);controlX=cx;controlY=cy;
    }else result.lineTo(endX,endY);
    x=endX;y=endY;
   }
   previous=command;
   if(op=='M')command=relative?'l':'L';
  }
  return result;
 }
}
