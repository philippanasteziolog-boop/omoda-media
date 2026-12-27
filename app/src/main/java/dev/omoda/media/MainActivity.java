package dev.omoda.media;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import android.widget.*;
public class MainActivity extends Activity {
 WebView web;
 @Override public void onCreate(Bundle b) {
 super.onCreate(b);
 LinearLayout root=new LinearLayout(this); root.setOrientation(1);
 TextView title=new TextView(this); title.setText("OMODA Media 0.1 — тест на стоянке"); title.setTextSize(20); root.addView(title);
 Button test=new Button(this); test.setText("Тест экрана"); root.addView(test);
 Button yt=new Button(this); yt.setText("YouTube"); root.addView(yt);
 web=new WebView(this); web.getSettings().setJavaScriptEnabled(true); web.getSettings().setDomStorageEnabled(true); web.getSettings().setMediaPlaybackRequiresUserGesture(true); web.setWebViewClient(new WebViewClient()); web.setWebChromeClient(new WebChromeClient());
 root.addView(web,new LinearLayout.LayoutParams(-1,0,1)); setContentView(root);
 test.setOnClickListener(v->web.loadDataWithBaseURL("https://omoda.invalid/","<html><meta name='viewport' content='width=device-width'><body style='background:#182435;color:white;text-align:center'><h1>OMODA Media</h1><p>Display test</p><canvas id='c' width='300' height='180'></canvas><script>let c=document.getElementById('c'),x=c.getContext('2d'),n=0;function f(){x.fillStyle='#182435';x.fillRect(0,0,300,180);x.fillStyle='#20b7df';x.fillRect(n++%250,60,50,50);requestAnimationFrame(f)}f()</script></body></html>","text/html","UTF-8",null));
 yt.setOnClickListener(v->web.loadUrl("https://m.youtube.com/")); test.performClick();
 }
 @Override protected void onDestroy(){web.destroy();super.onDestroy();}
}
