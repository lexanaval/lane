package p000;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h25 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ ct7 f12071i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f12072j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f12073k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f12074l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ b0a f12075m;

    public h25(b0a b0aVar, ct7 ct7Var, int i, String str, int i2, Bundle bundle) {
        this.f12075m = b0aVar;
        this.f12071i = ct7Var;
        this.f12072j = i;
        this.f12073k = str;
        this.f12074l = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c25 c25Var;
        ct7 ct7Var = this.f12071i;
        IBinder binder = ((Messenger) ct7Var.f5083j).getBinder();
        b0a b0aVar = this.f12075m;
        ((p75) b0aVar.f1944i).f26911m.remove(binder);
        p75 p75Var = (p75) b0aVar.f1944i;
        Iterator it = p75Var.f26910l.iterator();
        while (true) {
            c25Var = null;
            if (!it.hasNext()) {
                break;
            }
            c25 c25Var2 = (c25) it.next();
            if (c25Var2.f3566c == this.f12072j) {
                c25Var = (TextUtils.isEmpty(this.f12073k) || this.f12074l <= 0) ? new c25(p75Var, c25Var2.f3564a, c25Var2.f3565b, c25Var2.f3566c, ct7Var) : null;
                it.remove();
                break;
            }
        }
        if (c25Var == null) {
            c25Var = new c25(p75Var, this.f12073k, this.f12074l, this.f12072j, ct7Var);
        }
        p75Var.f26911m.put(binder, c25Var);
        try {
            binder.linkToDeath(c25Var, 0);
        } catch (RemoteException unused) {
            C0863x8.m11952a0("MBServiceCompat", "IBinder is already dead.");
        }
    }
}
