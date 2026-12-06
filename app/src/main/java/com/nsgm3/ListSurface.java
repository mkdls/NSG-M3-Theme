package com.nsgm3;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ListView;

/** A content-sized surface without changing the host list measurement or scrolling. */
final class ListSurface extends Drawable {
 private final ListView list;
 private final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);
 private final RectF rect=new RectF();
 private final float radius;
 ListSurface(ListView list,int color,float radius){this.list=list;paint.setColor(color);this.radius=radius;}
 @Override public void draw(Canvas canvas){
  int bottom=getBounds().bottom;
  if(list.getChildCount()==0)return;
  if(list.getLastVisiblePosition()==list.getCount()-1){View last=list.getChildAt(list.getChildCount()-1);bottom=Math.min(bottom,last.getBottom()+list.getPaddingBottom());}
  rect.set(getBounds().left,getBounds().top,getBounds().right,bottom);
  canvas.drawRoundRect(rect,radius,radius,paint);
 }
 @Override public void setAlpha(int a){paint.setAlpha(a);invalidateSelf();}
 @Override public void setColorFilter(ColorFilter f){paint.setColorFilter(f);invalidateSelf();}
 @Override public int getOpacity(){return PixelFormat.TRANSLUCENT;}
}
