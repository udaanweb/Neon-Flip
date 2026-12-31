package com.neonflip.game;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
public class MainActivity extends Activity {
  private WebView web;
  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    web = new WebView(this);
    web.setBackgroundColor(0xFF05061A);
    web.getSettings().setJavaScriptEnabled(true);
    web.getSettings().setDomStorageEnabled(true);
    web.getSettings().setMediaPlaybackRequiresUserGesture(false);
    android.widget.FrameLayout f = new android.widget.FrameLayout(this);
    f.setBackgroundColor(0xFF05061A);
    f.addView(web);
    f.setOnApplyWindowInsetsListener((v, i) -> { v.setPadding(i.getSystemWindowInsetLeft(), i.getSystemWindowInsetTop(), i.getSystemWindowInsetRight(), i.getSystemWindowInsetBottom()); return i; });
    setContentView(f);
    web.loadUrl("file:///android_asset/index.html");
  }
  @Override public void onBackPressed() {
    web.evaluateJavascript("window.back()", r -> { if (!"true".equals(r)) finish(); });
  }
  @Override protected void onPause() { super.onPause(); web.onPause(); }
  @Override protected void onResume() { super.onResume(); web.onResume(); }
}
