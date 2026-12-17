// Orbit Android app. Copyright (c) 2026 Omar Gabr (UnlimitedEra). All rights reserved.
package app.orbit.router;

import org.json.JSONObject;

// Sends install progress lines to the install page.
class WebLog implements InstallLog {
    private final MainActivity a;
    WebLog(MainActivity a) { this.a = a; }
    @Override
    public void line(String text) {
        final String js = "window.onInstallLog&&window.onInstallLog(" + JSONObject.quote(text) + ")";
        a.runOnUiThread(new Ui(a, 6, js));
    }
}
