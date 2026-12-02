package p000;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.internal.AbstractC0102a;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b2a implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final int f1993a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC0102a f1994b;

    public b2a(AbstractC0102a abstractC0102a, int i) {
        this.f1994b = abstractC0102a;
        this.f1993a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        byte b;
        int i;
        AbstractC0102a abstractC0102a = this.f1994b;
        if (iBinder == null) {
            synchronized (abstractC0102a.f4811f) {
                b = abstractC0102a.f4818m;
            }
            if (b == 3) {
                abstractC0102a.f4826u = true;
                i = 5;
            } else {
                i = 4;
            }
            s0a s0aVar = abstractC0102a.f4810e;
            s0aVar.sendMessage(s0aVar.obtainMessage(i, abstractC0102a.f4828w.get(), 16));
            return;
        }
        synchronized (abstractC0102a.f4812g) {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            abstractC0102a.f4813h = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof h0a)) ? new h0a(iBinder) : (h0a) iInterfaceQueryLocalInterface;
        }
        AbstractC0102a abstractC0102a2 = this.f1994b;
        int i2 = this.f1993a;
        f2a f2aVar = new f2a(abstractC0102a2, 0, null);
        s0a s0aVar2 = abstractC0102a2.f4810e;
        s0aVar2.sendMessage(s0aVar2.obtainMessage(7, i2, -1, f2aVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC0102a abstractC0102a = this.f1994b;
        synchronized (abstractC0102a.f4812g) {
            abstractC0102a.f4813h = null;
        }
        AbstractC0102a abstractC0102a2 = this.f1994b;
        int i = this.f1993a;
        s0a s0aVar = abstractC0102a2.f4810e;
        s0aVar.sendMessage(s0aVar.obtainMessage(6, i, 1));
    }
}
