package p000;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.util.Arrays;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y3a implements ur3 {

    /* JADX INFO: renamed from: f */
    public static y3a f41256f;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f41257a;

    /* JADX INFO: renamed from: b */
    public int f41258b;

    /* JADX INFO: renamed from: c */
    public final Object f41259c;

    /* JADX INFO: renamed from: d */
    public Object f41260d;

    /* JADX INFO: renamed from: e */
    public Object f41261e;

    public y3a(Bundle bundle) {
        this.f41257a = (byte) 3;
        bundle.getClass();
        this.f41259c = bv4.m1352t("nav-entry-state:id", bundle);
        this.f41258b = bv4.m1348p("nav-entry-state:destination-id", bundle);
        this.f41260d = bv4.m1350r("nav-entry-state:args", bundle);
        this.f41261e = bv4.m1350r("nav-entry-state:saved-state", bundle);
    }

    /* JADX INFO: renamed from: g */
    public static synchronized y3a m12429g(Context context) {
        y3a y3aVar;
        y3aVar = f41256f;
        if (y3aVar == null) {
            y3aVar = new y3a(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new cg5("MessengerIpcClient"))));
            f41256f = y3aVar;
        }
        return y3aVar;
    }

    @Override // p000.ur3
    /* JADX INFO: renamed from: a */
    public final int mo4642a() {
        us8 us8Var = (us8) this.f41260d;
        return us8Var != null ? us8Var.f36091k.length() : ((p79) this.f41259c).m8327d().f37527k.length();
    }

    @Override // p000.ur3
    /* JADX INFO: renamed from: b */
    public final long mo4643b(long j) {
        p79 p79Var = (p79) this.f41259c;
        return p79Var.f26928c != null ? p79Var.m8328e(j) : j;
    }

    @Override // p000.ur3
    /* JADX INFO: renamed from: c */
    public final long mo4644c(long j) {
        p79 p79Var = (p79) this.f41259c;
        return p79Var.f26928c != null ? p79Var.m8329f(j) : j;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m12430d() {
        p79 p79Var = (p79) this.f41259c;
        kf5 kf5Var = (kf5) this.f41261e;
        int i = this.f41258b - 1;
        this.f41258b = i;
        if (i == 0 && kf5Var.f17778k != 0) {
            vv8 vv8Var = p79Var.f26926a;
            xu2 xu2Var = p79Var.f26927b;
            vv8Var.f37686b.m10795a().m3129v();
            us8 us8Var = vv8Var.f37686b;
            if (p79Var.f26928c == null) {
                this.f41260d = us8Var;
            }
            Object[] objArr = kf5Var.f17776i;
            int i2 = kf5Var.f17778k;
            for (int i3 = 0; i3 < i2; i3++) {
                ((y73) objArr[i3]).mo37c(us8Var);
            }
            p79Var.m8333l(us8Var);
            vv8Var.m11141a(xu2Var, false, rt8.f31130i);
            vv8Var.m11145e(true);
            vv8Var.m11144d(vv8Var.f37686b.f36093m);
            kf5Var.m6253g();
        }
        return this.f41258b > 0;
    }

    /* JADX INFO: renamed from: e */
    public final String m12431e() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.f41258b + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((Object[]) this.f41260d)[i2];
            if (obj instanceof g48) {
                g48 g48Var = (g48) obj;
                boolean zM12812k = z14.m12812k(g48Var.mo536e(), wl8.f38940e);
                int[] iArr = (int[]) this.f41261e;
                if (!zM12812k) {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(g48Var.mo3928g(i3));
                    }
                } else if (iArr[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.f41261e)[i2]);
                    sb.append("]");
                }
            } else if (obj == hf3.f12699y) {
                sb.append("[<debug info disabled>]");
            } else if (obj != ko3.f18368x) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: f */
    public final void m12432f() {
        int i = this.f41258b << 1;
        this.f41260d = Arrays.copyOf((Object[]) this.f41260d, i);
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = -1;
        }
        r00.m9117v(0, 0, 14, (int[]) this.f41261e, iArr);
        this.f41261e = iArr;
    }

    /* JADX INFO: renamed from: h */
    public final synchronized z3a m12433h(w3a w3aVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(w3aVar.toString()));
        }
        if (!((s3a) this.f41261e).m9577a(w3aVar)) {
            s3a s3aVar = new s3a(this);
            this.f41261e = s3aVar;
            s3aVar.m9577a(w3aVar);
        }
        return w3aVar.f38089b.f37466a;
    }

    public final String toString() {
        switch (this.f41257a) {
            case 2:
                return m12431e();
            default:
                return super.toString();
        }
    }

    public y3a(m44 m44Var) {
        this.f41257a = (byte) 2;
        m44Var.getClass();
        this.f41259c = m44Var;
        this.f41260d = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        this.f41261e = iArr;
        this.f41258b = -1;
    }

    public y3a(bi5 bi5Var, int i) {
        this.f41257a = (byte) 3;
        this.f41259c = bi5Var.f2695n;
        this.f41258b = i;
        ei5 ei5Var = bi5Var.f2697p;
        this.f41260d = ei5Var.m2931a();
        Bundle bundleM2493l = ds7.m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
        this.f41261e = bundleM2493l;
        ei5Var.f7760h.m2711y(bundleM2493l);
    }

    public y3a(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f41257a = (byte) 0;
        this.f41261e = new s3a(this);
        this.f41258b = 1;
        this.f41260d = scheduledExecutorService;
        this.f41259c = context.getApplicationContext();
    }

    public y3a(p79 p79Var) {
        this.f41257a = (byte) 1;
        this.f41259c = p79Var;
        this.f41261e = new kf5(0, new y73[16]);
    }
}
