package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q3a implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final HashMap f28311a = new HashMap();

    /* JADX INFO: renamed from: b */
    public byte f28312b = 2;

    /* JADX INFO: renamed from: c */
    public boolean f28313c;

    /* JADX INFO: renamed from: d */
    public IBinder f28314d;

    /* JADX INFO: renamed from: e */
    public final o3a f28315e;

    /* JADX INFO: renamed from: f */
    public ComponentName f28316f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ t3a f28317g;

    public q3a(t3a t3aVar, o3a o3aVar) {
        this.f28317g = t3aVar;
        this.f28315e = o3aVar;
    }

    /* JADX INFO: renamed from: a */
    public final ok1 m8640a(String str) {
        try {
            Intent intentM8250a = p0a.m8250a(this.f28317g.f33317b, this.f28315e);
            this.f28312b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(y0a.m12383a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                t3a t3aVar = this.f28317g;
                vk1 vk1Var = t3aVar.f33319d;
                Context context = t3aVar.f33317b;
                o3a o3aVar = this.f28315e;
                boolean zM11062P = vk1Var.m11062P(context, str, intentM8250a, this, 4225);
                this.f28313c = zM11062P;
                if (zM11062P) {
                    t3aVar.f33318c.sendMessageDelayed(t3aVar.f33318c.obtainMessage(1, o3aVar), t3aVar.f33321f);
                    return ok1.f25696n;
                }
                this.f28312b = (byte) 2;
                try {
                    t3aVar.f33319d.m11059M(t3aVar.f33317b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new ok1(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (k0a e) {
            return e.f17128i;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        t3a t3aVar = this.f28317g;
        synchronized (t3aVar.f33316a) {
            t3aVar.f33318c.removeMessages(1, this.f28315e);
            this.f28314d = iBinder;
            this.f28316f = componentName;
            Iterator it = this.f28311a.values().iterator();
            while (it.hasNext()) {
                ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
            }
            this.f28312b = (byte) 1;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        t3a t3aVar = this.f28317g;
        synchronized (t3aVar.f33316a) {
            t3aVar.f33318c.removeMessages(1, this.f28315e);
            this.f28314d = null;
            this.f28316f = componentName;
            Iterator it = this.f28311a.values().iterator();
            while (it.hasNext()) {
                ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
            }
            this.f28312b = (byte) 2;
        }
    }
}
