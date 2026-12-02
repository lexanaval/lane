package p000;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.IBinder;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c55 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f3731i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f3732j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f3733k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f3734l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f3735m;

    public /* synthetic */ c55(g55 g55Var, int i, q55 q55Var, b0a b0aVar) {
        this.f3731i = (byte) 0;
        this.f3733k = g55Var;
        this.f3732j = i;
        this.f3734l = q55Var;
        this.f3735m = b0aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f3731i;
        Object obj = this.f3735m;
        int i = this.f3732j;
        Object obj2 = this.f3734l;
        Object obj3 = this.f3733k;
        switch (b) {
            case 0:
                g55 g55Var = (g55) obj3;
                q55 q55Var = (q55) obj2;
                b0a b0aVar = (b0a) obj;
                if (i == g55Var.f10531j) {
                    try {
                        g55Var.m3938f(q55Var, b0aVar, g55Var.m3936d(false));
                        return;
                    } catch (IllegalStateException e) {
                        if (Build.VERSION.SDK_INT < 31 || !AbstractC0837wj.m11567y(e)) {
                            throw e;
                        }
                        o75 o75Var = g55Var.f10522a;
                        o75Var.f24920k.post(new RunnableC0001a0(o75Var, (byte) 16));
                        return;
                    }
                }
                return;
            case 1:
                b68 b68Var = (b68) obj;
                oa1 oa1Var = ((q85) obj3).f28501e;
                oa1Var.m7909a0();
                o55 o55VarM7925x = oa1Var.m7925x((IBinder) obj2);
                hk1 hk1Var = o55VarM7925x != null ? (hk1) ((n00) oa1Var.f25077k).get(o55VarM7925x) : null;
                wo2 wo2Var = hk1Var != null ? hk1Var.f12940b : null;
                if (wo2Var != null) {
                    wo2Var.m11609g(i, b68Var);
                    return;
                }
                return;
            case 2:
                m85 m85Var = (m85) obj;
                o55 o55VarM7925x2 = ((q85) obj3).f28501e.m7925x((IBinder) obj2);
                if (o55VarM7925x2 != null) {
                    m85Var.mo197a(o55VarM7925x2, i);
                    return;
                }
                return;
            default:
                sf0 sf0Var = (sf0) obj3;
                fg0 fg0Var = (fg0) obj2;
                Runnable runnable = (Runnable) obj;
                pu7 pu7Var = (pu7) sf0Var.f32195f;
                try {
                    try {
                        pu7 pu7Var2 = (pu7) sf0Var.f32192c;
                        Objects.requireNonNull(pu7Var2);
                        pu7Var.m8508p(new pd9(pu7Var2, (byte) 1));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) sf0Var.f32190a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            pu7Var.m8508p(new t25(sf0Var, fg0Var, i, (byte) 5));
                        } else {
                            sf0Var.m9778a(fg0Var, i);
                        }
                        break;
                    } catch (pp8 unused) {
                        ((oa1) sf0Var.f32193d).m7902T(fg0Var, i + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }

    public /* synthetic */ c55(byte b, int i, Object obj, Object obj2, Object obj3) {
        this.f3731i = b;
        this.f3733k = obj;
        this.f3734l = obj2;
        this.f3732j = i;
        this.f3735m = obj3;
    }

    public /* synthetic */ c55(q85 q85Var, IBinder iBinder, m85 m85Var, int i) {
        this.f3731i = (byte) 2;
        this.f3733k = q85Var;
        this.f3734l = iBinder;
        this.f3735m = m85Var;
        this.f3732j = i;
    }
}
