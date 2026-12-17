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

class OrbitDownloads implements DownloadListener {
    private final MainActivity a;
    OrbitDownloads(MainActivity a) { this.a = a; }

    @Override
    public void onDownloadStart(String url, String ua, String cd, String mime, long len) {
        try {
            DownloadManager.Request q = new DownloadManager.Request(Uri.parse(url));
            q.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
            q.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, URLUtil.guessFileName(url, cd, mime));
            ((DownloadManager) a.getSystemService(Context.DOWNLOAD_SERVICE)).enqueue(q);
            Toast.makeText(a, "Downloading", Toast.LENGTH_SHORT).show();
        } catch (Exception e) { }
    }
}
