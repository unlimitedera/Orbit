// Orbit Android app. Copyright (c) 2026 Omar Gabr (UnlimitedEra). All rights reserved.
package app.orbit.router;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class MainActivity extends Activity {
    static final String SETUP = "file:///android_asset/setup.html";
    static final String FAIL = "file:///android_asset/fail.html";
    WebView web;
    SharedPreferences sp;
    ValueCallback<Uri[]> chooser;
    private long connectToken = 0;
    private long pausedAt = 0;
    boolean onFailPage = false;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        sp = getSharedPreferences("orbit", MODE_PRIVATE);
        web = new WebView(this);
        web.setBackgroundColor(Color.BLACK);
        setContentView(web);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setAllowFileAccess(false);
        s.setMediaPlaybackRequiresUserGesture(true);
        web.addJavascriptInterface(new JsApi(this), "Orbit");
        web.setWebViewClient(new OrbitClient(this));
        web.setWebChromeClient(new OrbitChrome(this));
        web.setDownloadListener(new OrbitDownloads(this));
        route(getIntent());
    }

    private void route(Intent i) {
        if (i != null && "app.orbit.router.SETUP".equals(i.getAction())) { web.loadUrl(SETUP); return; }
        if (sp.getString("home", "").isEmpty() && sp.getString("remote", "").isEmpty()) web.loadUrl(SETUP);
        else connect();
    }

    @Override
    protected void onNewIntent(Intent i) { super.onNewIntent(i); route(i); }

    @Override
    protected void onPause() { super.onPause(); pausedAt = System.currentTimeMillis(); }

    @Override
    protected void onResume() {
        super.onResume();
        if (pausedAt > 0 && (onFailPage || System.currentTimeMillis() - pausedAt > 10 * 60 * 1000)
                && web.getUrl() != null && !web.getUrl().equals(SETUP) && (!sp.getString("home", "").isEmpty() || !sp.getString("remote", "").isEmpty())) connect();
    }

    static String hostOf(String u) {
        try { return new URL(u).getHost(); } catch (Exception e) { return ""; }
    }

    // The panel answers /kt/VERSION with its version number. Checking that makes sure we reached
    // Orbit and not some other device that happens to share the same address on another network.
    private static boolean reach(String base, int timeoutMs) {
        if (base == null || base.isEmpty()) return false;
        HttpURLConnection c = null;
        try {
            String u = base.endsWith("/") ? base : base + "/";
            c = (HttpURLConnection) new URL(u + "VERSION").openConnection();
            c.setConnectTimeout(timeoutMs);
            c.setReadTimeout(timeoutMs);
            if (c.getResponseCode() != 200) return false;
            BufferedReader r = new BufferedReader(new InputStreamReader(c.getInputStream()));
            String line = r.readLine();
            return line != null && line.trim().matches("\\d+\\.\\d+\\.\\d+");
        } catch (Exception e) {
            return false;
        } finally {
            if (c != null) c.disconnect();
        }
    }

    void connect() {
        final long token = ++connectToken;
        final String home = sp.getString("home", "");
        final String remote = sp.getString("remote", "");
        web.loadDataWithBaseURL(null, "<body style='background:#000;color:#9a9aa0;font:16px sans-serif;display:grid;place-items:center;height:100vh;margin:0'>Orbit</body>", "text/html", "utf-8", null);
        new Thread(() -> {
            String pick = null;
            if (reach(home, 1800)) pick = home;
            else if (reach(remote, 7000)) pick = remote;
            else if (reach(home, 4000)) pick = home;
            final String go = pick;
            runOnUiThread(() -> {
                if (token != connectToken) return;
                if (go == null) { onFailPage = true; web.loadUrl(FAIL); } else { onFailPage = false; web.loadUrl(go); }
            });
        }).start();
    }

    @Override
    protected void onActivityResult(int req, int res, Intent data) {
        if (req == 7 && chooser != null) {
            Uri[] r = null;
            if (res == RESULT_OK && data != null) r = android.webkit.WebChromeClient.FileChooserParams.parseResult(res, data);
            chooser.onReceiveValue(r);
            chooser = null;
        } else super.onActivityResult(req, res, data);
    }

    @Override
    public void onBackPressed() {
        String u = web.getUrl();
        if (u != null && u.startsWith("file:") && !sp.getString("home", "").isEmpty()) { connect(); return; }
        if (web.canGoBack()) web.goBack(); else super.onBackPressed();
    }

    boolean trusted() {
        String u = web.getUrl();
        return u != null && u.startsWith("file:///android_asset/");
    }




}
