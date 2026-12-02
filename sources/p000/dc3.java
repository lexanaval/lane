package p000;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.gms.common.internal.AbstractC0102a;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dc3 {

    /* JADX INFO: renamed from: a */
    public final Context f5832a;

    /* JADX INFO: renamed from: b */
    public final String f5833b;

    /* JADX INFO: renamed from: c */
    public final j90 f5834c;

    /* JADX INFO: renamed from: d */
    public final ep3 f5835d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC0921yt f5836e;

    /* JADX INFO: renamed from: f */
    public final C0590pw f5837f;

    /* JADX INFO: renamed from: g */
    public final Looper f5838g;

    /* JADX INFO: renamed from: h */
    public final int f5839h;

    /* JADX INFO: renamed from: i */
    public final hy9 f5840i;

    /* JADX INFO: renamed from: j */
    public final C0769up f5841j;

    /* JADX INFO: renamed from: k */
    public final ic3 f5842k;

    public dc3(Context context, ep3 ep3Var, InterfaceC0921yt interfaceC0921yt, cc3 cc3Var) {
        tt4.m10388n(context, "Null context is not permitted.");
        tt4.m10388n(ep3Var, "Api must not be null.");
        tt4.m10388n(cc3Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        tt4.m10388n(applicationContext, "The provided context did not have an application context.");
        this.f5832a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        String strM10928b = (i < 30 || i < 30) ? null : AbstractC0783v2.m10928b(context);
        this.f5833b = strM10928b;
        this.f5834c = i >= 31 ? new j90(context.getAttributionSource()) : null;
        this.f5835d = ep3Var;
        this.f5836e = interfaceC0921yt;
        this.f5838g = cc3Var.f4065b;
        this.f5837f = new C0590pw(ep3Var, interfaceC0921yt, strM10928b);
        this.f5840i = new hy9(this);
        ic3 ic3VarM4961d = ic3.m4961d(applicationContext);
        this.f5842k = ic3VarM4961d;
        this.f5839h = ic3VarM4961d.f14275h.getAndIncrement();
        this.f5841j = cc3Var.f4064a;
        gz9 gz9Var = ic3VarM4961d.f14280m;
        gz9Var.sendMessage(gz9Var.obtainMessage(7, this));
    }

    /* JADX INFO: renamed from: a */
    public final oa1 m2329a() {
        oa1 oa1Var = new oa1((byte) 16, false);
        Set set = Collections.EMPTY_SET;
        p00 p00Var = (p00) oa1Var.f25076j;
        if (p00Var == null) {
            p00Var = new p00(0);
            oa1Var.f25076j = p00Var;
        }
        p00Var.addAll(set);
        Context context = this.f5832a;
        oa1Var.f25078l = context.getClass().getName();
        oa1Var.f25077k = context.getPackageName();
        return oa1Var;
    }

    /* JADX INFO: renamed from: b */
    public final z3a m2330b(int i, uq8 uq8Var) {
        iy9 iy9Var;
        boolean z;
        long jCurrentTimeMillis;
        long jElapsedRealtime;
        vq8 vq8Var = new vq8();
        z3a z3aVar = vq8Var.f37466a;
        C0769up c0769up = this.f5841j;
        ic3 ic3Var = this.f5842k;
        gz9 gz9Var = ic3Var.f14280m;
        char c = uq8Var.f36032c;
        if (c != 0) {
            C0590pw c0590pw = this.f5837f;
            if (ic3Var.m4963e()) {
                dt7 dt7Var = (dt7) ct7.m2110o().f5083j;
                if (dt7Var != null) {
                    if (dt7Var.f6682j) {
                        z = dt7Var.f6683k;
                        fy9 fy9Var = (fy9) ic3Var.f14277j.get(c0590pw);
                        if (fy9Var != null) {
                            AbstractC0102a abstractC0102a = fy9Var.f10241e;
                            if (abstractC0102a instanceof AbstractC0102a) {
                                if (abstractC0102a.f4827v != null && !abstractC0102a.m1948m()) {
                                    uk1 uk1VarM5330a = iy9.m5330a(fy9Var, abstractC0102a, c);
                                    if (uk1VarM5330a != null) {
                                        fy9Var.f10251o++;
                                        z = uk1VarM5330a.f35809k;
                                    }
                                }
                            }
                        }
                    }
                    iy9Var = null;
                } else {
                    z = true;
                }
                if (z) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                } else {
                    jCurrentTimeMillis = 0;
                    jElapsedRealtime = 0;
                }
                new iy9(ic3Var, c, c0590pw, jCurrentTimeMillis, jElapsedRealtime);
            } else {
                iy9Var = null;
            }
            if (iy9Var != null) {
                Objects.requireNonNull(gz9Var);
                z3aVar.m12873a(new cv7(gz9Var, (byte) 1), iy9Var);
            }
        }
        gz9Var.sendMessage(gz9Var.obtainMessage(4, new my9(new wy9(i, uq8Var, vq8Var, c0769up), ic3Var.f14276i.get(), this)));
        return z3aVar;
    }
}
