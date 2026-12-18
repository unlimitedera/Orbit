// Orbit Android app. Copyright (c) 2026 Omar Gabr (UnlimitedEra). All rights reserved.
package app.orbit.router;

import android.app.DownloadManager;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.webkit.*;
import android.widget.Toast;

class OrbitClient extends WebViewClient {
    private final MainActivity a;
    OrbitClient(MainActivity a) { this.a = a; }

    @Override
    public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) {
        Uri u = r.getUrl();
        String sch = u.getScheme() == null ? "" : u.getScheme();
        if (sch.equals("file")) return false;
        String host = u.getHost() == null ? "" : u.getHost();
        if ((sch.equals("http") || sch.equals("https")) && (host.equals(MainActivity.hostOf(a.sp.getString("home", ""))) || host.equals(MainActivity.hostOf(a.sp.getString("remote", ""))))) return false;
        try { a.startActivity(new Intent(Intent.ACTION_VIEW, u)); } catch (Exception e) { }
        return true;
    }
    @Override
    public void onReceivedError(WebView v, WebResourceRequest r, WebResourceError e) {
        if (r.isForMainFrame() && !r.getUrl().toString().startsWith("file:")) { a.onFailPage = true; v.loadUrl(MainActivity.FAIL); }
    }
    @Override
    public void onPageStarted(WebView v, String url, android.graphics.Bitmap icon) {
        a.onAsset = url != null && url.startsWith("file:///android_asset/");
    }
    @Override
    public void onPageFinished(WebView v, String url) {
        if (url != null && url.startsWith("http")) a.onFailPage = false;
        if (a.clearHistoryNext) { a.clearHistoryNext = false; v.clearHistory(); }
        a.splash.setVisibility(android.view.View.GONE);
        a.logo.stop();
        a.up.pushState();
    }
}
