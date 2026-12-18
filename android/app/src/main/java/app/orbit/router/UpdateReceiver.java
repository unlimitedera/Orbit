// Orbit Android app. Copyright (c) 2026 Omar Gabr (UnlimitedEra). All rights reserved.
package app.orbit.router;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInstaller;

// Gets the result of the update from Android. It opens Android's confirm screen, or reports what went wrong.
public class UpdateReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context c, Intent i) {
        int st = i.getIntExtra(PackageInstaller.EXTRA_STATUS, -1);
        String msg = i.getStringExtra(PackageInstaller.EXTRA_STATUS_MESSAGE);
        Updater u = Updater.cur;
        if (st == PackageInstaller.STATUS_PENDING_USER_ACTION) {
            Intent x = (Intent) i.getParcelableExtra(Intent.EXTRA_INTENT);
            if (u != null) u.hideProgress();
            if (x != null) {
                x.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                try { c.startActivity(x); } catch (Exception e) { if (u != null) u.fail("install", String.valueOf(e.getMessage())); }
            }
        } else if (st != PackageInstaller.STATUS_SUCCESS) {
            if (u != null) u.fail("install", msg == null ? "" : msg);
        }
    }
}
