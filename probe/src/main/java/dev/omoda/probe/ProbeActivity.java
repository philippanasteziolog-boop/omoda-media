package dev.omoda.probe;
import android.app.Activity;
import android.os.Bundle;
import android.graphics.*;
import android.view.*;
public class ProbeActivity extends Activity {
 @Override public void onCreate(Bundle b){super.onCreate(b);setContentView(new Game());}
 class Game extends View {
 Paint p=new Paint(3); int score=0; long start=android.os.SystemClock.uptimeMillis(); float x,y,r;
 Game(){super(ProbeActivity.this);}
 @Override protected void onDraw(Canvas c){
 c.drawColor(Color.rgb(20,32,48)); float w=getWidth(),h=getHeight();
 r=Math.min(w,h)*0.09f; double t=(android.os.SystemClock.uptimeMillis()-start)/1000.0;
 x=w/2+(float)Math.sin(t*1.4)*w*.35f; y=h*.58f+(float)Math.cos(t*1.8)*h*.22f;
 p.setColor(Color.WHITE);p.setTextSize(Math.min(w,h)*.05f);c.drawText("OMODA Parked Test | Score: "+score,20,h*.10f,p);
 p.setTextSize(Math.min(w,h)*.035f);c.drawText("Tap the moving target | "+(int)w+" x "+(int)h,20,h*.18f,p);
 p.setColor(Color.CYAN);c.drawCircle(x,y,r,p);postInvalidateOnAnimation();
 }
 @Override public boolean onTouchEvent(MotionEvent e){if(e.getAction()==MotionEvent.ACTION_DOWN){if(Math.hypot(e.getX()-x,e.getY()-y)<=r)score++;invalidate();return true;}return true;}
 }
}