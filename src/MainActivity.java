package com.aminodarling.checkverse;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.*;
public class MainActivity extends Activity {
  WebView w;
  protected void onCreate(Bundle b) {
    super.onCreate(b);
    w = new WebView(this);
    w.getSettings().setJavaScriptEnabled(true);
    w.getSettings().setDomStorageEnabled(true);
    w.getSettings().setMediaPlaybackRequiresUserGesture(false);
    w.setWebViewClient(new WebViewClient() {
      public WebResourceResponse shouldInterceptRequest(WebView v, WebResourceRequest r) {
        if (!"app.local".equals(r.getUrl().getHost())) return null;
        try { return new WebResourceResponse("text/html", "UTF-8", getAssets().open("index.html")); }
        catch (Exception e) { return null; }
      }
      public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) {
        if ("app".equals(r.getUrl().getScheme())) { finish(); return true; }
        if ("app.local".equals(r.getUrl().getHost())) return false;
        try { startActivity(new Intent(Intent.ACTION_VIEW, r.getUrl())); } catch (Exception e) {}
        return true;
      }
      public void onPageFinished(WebView v, String u) {
        v.evaluateJavascript("window.close=function(){location.href='app://exit'}", null);
      }
    });
    setContentView(w);
    w.loadUrl("https://app.local/index.html");
  }
  protected void onPause() { super.onPause(); w.evaluateJavascript("hold(1)", null); w.onPause(); }
  protected void onResume() { super.onResume(); w.onResume(); w.evaluateJavascript("window.hold&&hold(0)", null); }
  public void onBackPressed() {
    w.evaluateJavascript("goBack()",
      new ValueCallback<String>() { public void onReceiveValue(String s) { if (!"true".equals(s)) finish(); } });
  }
}
