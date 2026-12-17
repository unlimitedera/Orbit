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

class OrbitChrome extends WebChromeClient {
    private final MainActivity a;
    OrbitChrome(MainActivity a) { this.a = a; }

    @Override
    public boolean onShowFileChooser(WebView v, ValueCallback<Uri[]> cb, FileChooserParams p) {
        if (a.chooser != null) a.chooser.onReceiveValue(null);
        a.chooser = cb;
        try { a.startActivityForResult(p.createIntent(), 7); } catch (Exception e) { a.chooser = null; return false; }
        return true;
    }
}
