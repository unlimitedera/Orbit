// Orbit Android app. Copyright (c) 2026 Omar Gabr (UnlimitedEra). All rights reserved.
package app.orbit.router;

import android.content.SharedPreferences;
import android.webkit.JavascriptInterface;

import org.json.JSONObject;

public class JsApi {
private final MainActivity a;
JsApi(MainActivity a) { this.a = a; }

    @JavascriptInterface
    public String get() {
        try {
            JSONObject o = new JSONObject();
            o.put("home", a.sp.getString("home", ""));
            o.put("remote", a.sp.getString("remote", ""));
            o.put("net", a.sp.getString("net", ""));
            o.put("lang", a.sp.getString("lang", ""));
            return o.toString();
        } catch (Exception e) { return "{}"; }
    }
    @JavascriptInterface
    public void save(String home, String remote, String net, String lang) {
        if (!a.trusted()) return;
        a.sp.edit().putString("home", clean(home)).putString("remote", clean(remote)).putString("net", net == null ? "" : net.trim()).putString("lang", lang == null ? "" : lang).apply();
    }
    @JavascriptInterface
    public void done() {
        if (!a.trusted()) return;
        a.runOnUiThread(new Ui(a, 1, ""));
    }
    @JavascriptInterface
    public void retry() {
        if (!a.trusted()) return;
        a.runOnUiThread(new Ui(a, 1, ""));
    }
    @JavascriptInterface
    public void setup() {
        if (!a.trusted()) return;
        a.runOnUiThread(new Ui(a, 2, ""));
    }
    @JavascriptInterface
    public void copy(String text) {
        if (!a.trusted()) return;
        a.runOnUiThread(new Ui(a, 3, text));
    }
    @JavascriptInterface
    public void open(String url) {
        if (!a.trusted()) return;
        a.runOnUiThread(new Ui(a, 4, url));
    }
    @JavascriptInterface
    public void openZeroTier(String net) {
        if (!a.trusted()) return;
        a.runOnUiThread(new Ui(a, 5, net));
    }
    private String clean(String u) {
        if (u == null) return "";
        u = u.trim();
        if (u.isEmpty()) return "";
        if (!u.startsWith("http://") && !u.startsWith("https://")) u = "http://" + u;
        if (!u.endsWith("/")) u = u + "/";
        if (!u.contains("/kt/")) u = u + "kt/";
        return u;
    }
}
