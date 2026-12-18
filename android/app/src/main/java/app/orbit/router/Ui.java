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

class Ui implements Runnable {
    private final MainActivity a;
    private final int what;
    private final String arg;
    Ui(MainActivity a, int what, String arg) { this.a = a; this.what = what; this.arg = arg; }
    @Override
    public void run() {
        if (what == 1) a.connect();
        else if (what == 2) a.web.loadUrl(MainActivity.SETUP);
        else if (what == 6) a.web.evaluateJavascript(arg, null);
        else if (what == 3) {
            ((ClipboardManager) a.getSystemService(Context.CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("Orbit", arg));
            Toast.makeText(a, "Copied", Toast.LENGTH_SHORT).show();
        } else if (what == 4) {
            try { a.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(arg))); } catch (Exception e) { }
        } else if (what == 7) {
            a.up.ask();
        } else if (what == 8) {
            // watchdog: if Android has not answered in 20 s, say so instead of waiting forever
            a.web.postDelayed(new Runnable() { public void run() { a.up.stuck(); } }, 20000);
        } else if (what == 5) {
            try { a.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("zerotier://join/" + arg))); return; } catch (Exception e) { }
            Intent i = a.getPackageManager().getLaunchIntentForPackage("com.zerotier.one");
            if (i != null) { a.startActivity(i); return; }
            try { a.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=com.zerotier.one"))); }
            catch (Exception e) { try { a.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=com.zerotier.one"))); } catch (Exception e2) { } }
        }
    }
}
