package com.nsgm3;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
/** Static threshold badge. The native threshold label is not an input control. */
final class CenterField extends Drawable {
 private final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);
 private final float density;
 private final int fill,outline;
 CenterField(View view,int fill,int outline){density=view.getResources().getDisplayMetrics().density;this.fill=fill;this.outline=outline;}
 @Override public void draw(Canvas canvas){Rect b=getBounds();float half=Math.min(b.width()/2f,48*density),inset=density;paint.setStyle(Paint.Style.FILL);paint.setColor(fill);canvas.drawRoundRect(b.exactCenterX()-half,b.top+inset,b.exactCenterX()+half,b.bottom-inset,6*density,6*density,paint);}
 @Override public void setAlpha(int a){paint.setAlpha(a);}
 @Override public void setColorFilter(ColorFilter f){paint.setColorFilter(f);}
 @Override public int getOpacity(){return PixelFormat.TRANSLUCENT;}
}
