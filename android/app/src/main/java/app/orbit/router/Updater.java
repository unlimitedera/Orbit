// Orbit Android app. Copyright (c) 2026 Omar Gabr (UnlimitedEra). All rights reserved.
package app.orbit.router;

import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.os.Build;

import org.json.JSONObject;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Locale;

// Checks GitHub for a newer Orbit app, downloads it, checks its fingerprint and hands it to Android to install.
// Android only accepts the update when it is signed with the same key as the installed app.
class Updater {
    static final String BASE = "https://raw.githubusercontent.com/unlimitedera/Orbit/main/android/";
    static final String ACTION = "app.orbit.router.UPDATE_RESULT";
    static Updater cur;

    private final MainActivity a;
    private volatile boolean busy = false;
    volatile String latest = "";

    Updater(MainActivity a) { this.a = a; cur = this; }

    String version() {
        try { return a.getPackageManager().getPackageInfo(a.getPackageName(), 0).versionName; } catch (Exception e) { return "0"; }
    }

    static long num(String v) {
        try {
            String[] p = v.trim().split("\\.");
            return Long.parseLong(p[0]) * 10000 + Long.parseLong(p[1]) * 100 + Long.parseLong(p[2]);
        } catch (Exception e) { return 0; }
    }

    static String fetch(String url, int ms) throws Exception {
        HttpURLConnection c = (HttpURLConnection) new URL(url).openConnection();
        c.setConnectTimeout(ms);
        c.setReadTimeout(ms);
        try {
            if (c.getResponseCode() != 200) throw new Exception("HTTP " + c.getResponseCode());
            InputStream in = c.getInputStream();
            byte[] b = new byte[512];
            int n = in.read(b);
            return n > 0 ? new String(b, 0, n, "UTF-8").trim() : "";
        } finally { c.disconnect(); }
    }

    void say(String state, String msg) {
        try {
            JSONObject o = new JSONObject();
            o.put("state", state);
            o.put("cur", version());
            o.put("latest", latest);
            o.put("msg", msg == null ? "" : msg);
            a.runOnUiThread(new Ui(a, 6, "window.onAppUpdate&&window.onAppUpdate(" + o.toString() + ")"));
        } catch (Exception e) { }
    }

    // userAsked = true shows the result in the page. false only pops a dialog when something new exists.
    void check(final boolean userAsked) {
        if (busy) return;
        busy = true;
        if (userAsked) say("checking", "");
        new Thread(() -> {
            try {
                String v = fetch(BASE + "APP_VERSION", 8000);
                if (!v.matches("\\d+\\.\\d+\\.\\d+")) throw new Exception("bad version");
                latest = v;
                a.sp.edit().putLong("upd_at", System.currentTimeMillis()).apply();
                boolean newer = num(v) > num(version());
                if (userAsked) say(newer ? "available" : "none", "");
                else if (newer) a.runOnUiThread(new Ui(a, 7, ""));
            } catch (Exception e) {
                if (userAsked) say("error", "check");
            } finally { busy = false; }
        }).start();
    }

    void autoCheck() {
        long last = a.sp.getLong("upd_at", 0);
        if (System.currentTimeMillis() - last > 12L * 3600 * 1000) check(false);
    }

    void ask() {
        boolean ar = isAr();
        new AlertDialog.Builder(a)
            .setTitle(ar ? "تحديث جديد لتطبيق Orbit" : "Orbit update available")
            .setMessage((ar ? "النسخة " : "Version ") + latest + (ar ? " جاهزة. التحديث بياخد ثواني ومش هتفقد أي إعدادات." : " is ready. It takes a few seconds and keeps your settings."))
            .setPositiveButton(ar ? "تحديث" : "Update", (d, w) -> install())
            .setNegativeButton(ar ? "بعدين" : "Later", null)
            .show();
    }

    boolean isAr() {
        String l = a.sp.getString("lang", "");
        if (l.isEmpty()) l = Locale.getDefault().getLanguage();
        return l.startsWith("ar");
    }

    void install() {
        if (busy) return;
        busy = true;
        say("downloading", "");
        new Thread(() -> {
            File f = new File(a.getCacheDir(), "orbit-update.apk");
            try {
                String want = fetch(BASE + "Orbit.apk.sha256", 8000).split("\\s+")[0].toLowerCase(Locale.US);
                HttpURLConnection c = (HttpURLConnection) new URL(BASE + "Orbit.apk").openConnection();
                c.setConnectTimeout(10000);
                c.setReadTimeout(20000);
                MessageDigest md = MessageDigest.getInstance("SHA-256");
                try (InputStream in = c.getInputStream(); OutputStream out = new FileOutputStream(f)) {
                    if (c.getResponseCode() != 200) throw new Exception("HTTP");
                    byte[] b = new byte[16384];
                    int n;
                    while ((n = in.read(b)) > 0) { md.update(b, 0, n); out.write(b, 0, n); }
                } finally { c.disconnect(); }
                StringBuilder sb = new StringBuilder();
                for (byte x : md.digest()) sb.append(String.format("%02x", x));
                if (!sb.toString().equals(want)) throw new Exception("hash");
                PackageInfo pi = a.getPackageManager().getPackageArchiveInfo(f.getAbsolutePath(), 0);
                if (pi == null || !a.getPackageName().equals(pi.packageName) || num(pi.versionName) <= num(version())) throw new Exception("old");
                say("installing", "");
                PackageInstaller inst = a.getPackageManager().getPackageInstaller();
                PackageInstaller.SessionParams sp = new PackageInstaller.SessionParams(PackageInstaller.SessionParams.MODE_FULL_INSTALL);
                int id = inst.createSession(sp);
                PackageInstaller.Session s = inst.openSession(id);
                try (InputStream in = new FileInputStream(f); OutputStream out = s.openWrite("orbit", 0, f.length())) {
                    byte[] b = new byte[16384];
                    int n;
                    while ((n = in.read(b)) > 0) out.write(b, 0, n);
                    s.fsync(out);
                }
                Intent it = new Intent(ACTION).setPackage(a.getPackageName());
                int fl = Build.VERSION.SDK_INT >= 31 ? 0x02000000 : 0;
                s.commit(PendingIntent.getBroadcast(a, id, it, fl | PendingIntent.FLAG_UPDATE_CURRENT).getIntentSender());
                s.close();
            } catch (Exception e) {
                String m = String.valueOf(e.getMessage());
                say("error", m.equals("hash") ? "hash" : m.equals("old") ? "old" : "download");
            } finally { busy = false; }
        }).start();
    }
}
