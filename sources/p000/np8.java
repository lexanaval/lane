package p000;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class np8 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f24199a = 0;

    /* JADX INFO: renamed from: b */
    public Context f24200b;

    /* JADX INFO: renamed from: c */
    public Object f24201c;

    public np8(aq9 aq9Var) {
        this.f24201c = aq9Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m7680a() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Connectivity change received registered");
        }
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        op8 op8Var = (op8) this.f24201c;
        if (op8Var != null) {
            Context context = op8Var.f26048k.f4844b;
            this.f24200b = context;
            context.registerReceiver(this, intentFilter);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.f24199a) {
            case 0:
                op8 op8Var = (op8) this.f24201c;
                if (op8Var == null || !op8Var.m8108a()) {
                    return;
                }
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                }
                op8 op8Var2 = (op8) this.f24201c;
                FirebaseMessaging firebaseMessaging = op8Var2.f26048k;
                FirebaseMessaging.m1959b(0L, op8Var2);
                Context context2 = this.f24200b;
                if (context2 != null) {
                    context2.unregisterReceiver(this);
                }
                this.f24201c = null;
                return;
            default:
                Uri data = intent.getData();
                if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
                    Object obj = ((aq9) this.f24201c).f1496j;
                    throw null;
                }
                return;
        }
    }

    public /* synthetic */ np8() {
    }
}
