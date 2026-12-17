// Orbit Android app. Copyright (c) 2026 Omar Gabr (UnlimitedEra). All rights reserved.
package app.orbit.router;

import android.webkit.JavascriptInterface;

// The small set of app functions the router panel may use. It cannot read or change any saved address.
public class AppApi {
    private final MainActivity a;
    AppApi(MainActivity a) { this.a = a; }

    @JavascriptInterface
    public String version() { return a.up.version(); }

    @JavascriptInterface
    public void settings() { a.runOnUiThread(new Ui(a, 2, "")); }

    @JavascriptInterface
    public void checkUpdate() { a.up.check(true); }

    @JavascriptInterface
    public void installUpdate() { a.up.install(); }
}
