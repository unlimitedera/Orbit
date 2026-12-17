// Orbit Android app. Copyright (c) 2026 Omar Gabr (UnlimitedEra). All rights reserved.
package app.orbit.router;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInstaller;

public class UpdateReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context c, Intent i) {
        int st = i.getIntExtra(PackageInstaller.EXTRA_STATUS, -1);
        if (st == PackageInstaller.STATUS_PENDING_USER_ACTION) {
            Intent x = (Intent) i.getParcelableExtra(Intent.EXTRA_INTENT);
            if (x != null) { x.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK); c.startActivity(x); }
        } else if (st != PackageInstaller.STATUS_SUCCESS) {
            if (Updater.cur != null) Updater.cur.say("error", "install");
        }
    }
}
