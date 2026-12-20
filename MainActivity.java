package com.mathsprint.crystal;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.graphics.Color;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle state) {
  super.onCreate(state);
  getWindow().setStatusBarColor(Color.rgb(250,247,239));
  getWindow().setNavigationBarColor(Color.rgb(250,247,239));
  getWindow().getDecorView().setSystemUiVisibility( android.view.View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR );
  WebView web = new WebView(this);
  web.setBackgroundColor(Color.rgb(250,247,239));
  web.getSettings().setJavaScriptEnabled(true);
  web.getSettings().setDomStorageEnabled(true);
  web.getSettings().setAllowFileAccessFromFileURLs(false);
  web.getSettings().setAllowUniversalAccessFromFileURLs(false);
  web.getSettings().setAllowContentAccess(false);
  web.setWebViewClient(new WebViewClient());
  setContentView(web);
  web.loadUrl("file:///android_asset/index.html");
 }
}
