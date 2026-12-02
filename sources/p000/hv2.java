package p000;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hv2 extends BroadcastReceiver {

    /* JADX INFO: renamed from: b */
    public static final AtomicReference f13370b = new AtomicReference();

    /* JADX INFO: renamed from: a */
    public final Context f13371a;

    public hv2(Context context) {
        this.f13371a = context;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        synchronized (iv2.f15251j) {
            Iterator it = ((m00) iv2.f15252k.values()).iterator();
            while (it.hasNext()) {
                ((iv2) it.next()).m5320d();
            }
        }
        this.f13371a.unregisterReceiver(this);
    }
}
