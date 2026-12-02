package p000;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y09 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public z09 f41118a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ z09 f41119b;

    public y09(z09 z09Var, z09 z09Var2) {
        this.f41119b = z09Var;
        this.f41118a = z09Var2;
    }

    /* JADX INFO: renamed from: a */
    public final void m12382a() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Connectivity change received registered");
        }
        this.f41119b.f42587i.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // android.content.BroadcastReceiver
    public final synchronized void onReceive(Context context, Intent intent) {
        z09 z09Var = this.f41118a;
        if (z09Var == null) {
            return;
        }
        if (z09Var.m12783d()) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
            }
            z09 z09Var2 = this.f41118a;
            z09Var2.f42590l.f39530e.schedule(z09Var2, 0L, TimeUnit.SECONDS);
            context.unregisterReceiver(this);
            this.f41118a = null;
        }
    }
}
