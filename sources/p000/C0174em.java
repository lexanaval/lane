package p000;

import android.graphics.Rect;
import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: em */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0174em implements i56 {

    /* JADX INFO: renamed from: a */
    public lj4 f7966a;

    /* JADX INFO: renamed from: b */
    public xf8 f7967b;

    /* JADX INFO: renamed from: c */
    public tj4 f7968c;

    /* JADX INFO: renamed from: d */
    public e88 f7969d;

    @Override // p000.i56
    /* JADX INFO: renamed from: a */
    public final void mo3003a() {
        m3012j(null);
    }

    @Override // p000.i56
    /* JADX INFO: renamed from: b */
    public final void mo3004b() {
        qe8 qe8Var;
        lj4 lj4Var = this.f7966a;
        if (lj4Var == null || (qe8Var = (qe8) z14.m12822v(lj4Var, oj1.f25534q)) == null) {
            return;
        }
        ((u32) qe8Var).m10601b();
    }

    @Override // p000.i56
    /* JADX INFO: renamed from: c */
    public final void mo3005c(bw8 bw8Var, wq5 wq5Var, sw8 sw8Var, C0804vn c0804vn, uj7 uj7Var, uj7 uj7Var2) {
        tj4 tj4Var = this.f7968c;
        if (tj4Var != null) {
            nj4 nj4Var = tj4Var.f34061m;
            synchronized (nj4Var.f23913c) {
                nj4Var.f23920j = bw8Var;
                nj4Var.f23922l = wq5Var;
                nj4Var.f23921k = sw8Var;
                nj4Var.f23923m = uj7Var;
                nj4Var.f23924n = uj7Var2;
                if (nj4Var.f23915e || nj4Var.f23914d) {
                    nj4Var.m7590a();
                }
            }
        }
    }

    @Override // p000.i56
    /* JADX INFO: renamed from: d */
    public final void mo3006d() throws Throwable {
        xf8 xf8Var = this.f7967b;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f7967b = null;
        bf5 bf5VarM3011i = m3011i();
        if (bf5VarM3011i != null) {
            ((e88) bf5VarM3011i).mo1153h();
        }
    }

    @Override // p000.i56
    /* JADX INFO: renamed from: e */
    public final void mo3007e(bw8 bw8Var, zr3 zr3Var, iv7 iv7Var, yn1 yn1Var) {
        m3012j(new C0125d9(bw8Var, this, zr3Var, iv7Var, yn1Var, (byte) 1));
    }

    @Override // p000.i56
    /* JADX INFO: renamed from: f */
    public final void mo3008f(bw8 bw8Var, bw8 bw8Var2) {
        tj4 tj4Var = this.f7968c;
        if (tj4Var != null) {
            boolean z = (dx8.m2610c(tj4Var.f34056h.f3362b, bw8Var2.f3362b) && z14.m12812k(tj4Var.f34056h.f3363c, bw8Var2.f3363c)) ? false : true;
            tj4Var.f34056h = bw8Var2;
            int size = tj4Var.f34058j.size();
            for (int i = 0; i < size; i++) {
                rj7 rj7Var = (rj7) ((WeakReference) tj4Var.f34058j.get(i)).get();
                if (rj7Var != null) {
                    rj7Var.f30654g = bw8Var2;
                }
            }
            nj4 nj4Var = tj4Var.f34061m;
            synchronized (nj4Var.f23913c) {
                nj4Var.f23920j = null;
                nj4Var.f23922l = null;
                nj4Var.f23921k = null;
                nj4Var.f23923m = null;
                nj4Var.f23924n = null;
            }
            if (z14.m12812k(bw8Var, bw8Var2)) {
                if (z) {
                    dz3 dz3Var = tj4Var.f34050b;
                    int iM2614g = dx8.m2614g(bw8Var2.f3362b);
                    int iM2613f = dx8.m2613f(bw8Var2.f3362b);
                    dx8 dx8Var = tj4Var.f34056h.f3363c;
                    int iM2614g2 = dx8Var != null ? dx8.m2614g(dx8Var.f6870a) : -1;
                    dx8 dx8Var2 = tj4Var.f34056h.f3363c;
                    dz3Var.m2703p().updateSelection((View) dz3Var.f6937j, iM2614g, iM2613f, iM2614g2, dx8Var2 != null ? dx8.m2613f(dx8Var2.f6870a) : -1);
                    return;
                }
                return;
            }
            if (bw8Var != null && (!z14.m12812k(bw8Var.f3361a.f32825j, bw8Var2.f3361a.f32825j) || (dx8.m2610c(bw8Var.f3362b, bw8Var2.f3362b) && !z14.m12812k(bw8Var.f3363c, bw8Var2.f3363c)))) {
                dz3 dz3Var2 = tj4Var.f34050b;
                dz3Var2.m2703p().restartInput((View) dz3Var2.f6937j);
                return;
            }
            int size2 = tj4Var.f34058j.size();
            for (int i2 = 0; i2 < size2; i2++) {
                rj7 rj7Var2 = (rj7) ((WeakReference) tj4Var.f34058j.get(i2)).get();
                if (rj7Var2 != null) {
                    bw8 bw8Var3 = tj4Var.f34056h;
                    dz3 dz3Var3 = tj4Var.f34050b;
                    if (rj7Var2.f30658k) {
                        rj7Var2.f30654g = bw8Var3;
                        if (rj7Var2.f30656i) {
                            dz3Var3.m2703p().updateExtractedText((View) dz3Var3.f6937j, rj7Var2.f30655h, m15.m7037B(bw8Var3));
                        }
                        dx8 dx8Var3 = bw8Var3.f3363c;
                        long j = bw8Var3.f3362b;
                        int iM2614g3 = dx8Var3 != null ? dx8.m2614g(dx8Var3.f6870a) : -1;
                        dx8 dx8Var4 = bw8Var3.f3363c;
                        dz3Var3.m2703p().updateSelection((View) dz3Var3.f6937j, dx8.m2614g(j), dx8.m2613f(j), iM2614g3, dx8Var4 != null ? dx8.m2613f(dx8Var4.f6870a) : -1);
                    }
                }
            }
        }
    }

    @Override // p000.i56
    /* JADX INFO: renamed from: g */
    public final void mo3009g() {
        qe8 qe8Var;
        lj4 lj4Var = this.f7966a;
        if (lj4Var == null || (qe8Var = (qe8) z14.m12822v(lj4Var, oj1.f25534q)) == null) {
            return;
        }
        ((u32) qe8Var).m10600a();
    }

    @Override // p000.i56
    /* JADX INFO: renamed from: h */
    public final void mo3010h(uj7 uj7Var) {
        Rect rect;
        tj4 tj4Var = this.f7968c;
        if (tj4Var != null) {
            tj4Var.f34060l = new Rect(j15.m5435C(uj7Var.f35799a), j15.m5435C(uj7Var.f35800b), j15.m5435C(uj7Var.f35801c), j15.m5435C(uj7Var.f35802d));
            if (!tj4Var.f34058j.isEmpty() || (rect = tj4Var.f34060l) == null) {
                return;
            }
            tj4Var.f34049a.requestRectangleOnScreen(new Rect(rect));
        }
    }

    /* JADX INFO: renamed from: i */
    public final bf5 m3011i() {
        e88 e88Var = this.f7969d;
        if (e88Var != null) {
            return e88Var;
        }
        if (!mm8.f22489a) {
            return null;
        }
        e88 e88VarM5364k = iz1.m5364k(0, 2, v01.f36344k);
        this.f7969d = e88VarM5364k;
        return e88VarM5364k;
    }

    /* JADX INFO: renamed from: j */
    public final void m3012j(C0125d9 c0125d9) {
        lj4 lj4Var = this.f7966a;
        if (lj4Var == null) {
            return;
        }
        xf8 xf8VarM2776G = null;
        C0314ie c0314ie = new C0314ie(c0125d9, this, lj4Var, (nn1) null, (byte) 1);
        if (lj4Var.f23514v) {
            xf8VarM2776G = e65.m2776G(lj4Var.m7465b1(), null, cp1.f4897l, new tw3(lj4Var, c0314ie, null, (byte) 11), 1);
        }
        this.f7967b = xf8VarM2776G;
    }

    /* JADX INFO: renamed from: k */
    public final void m3013k(lj4 lj4Var) {
        lj4 lj4Var2 = this.f7966a;
        if (lj4Var2 != lj4Var) {
            vy3.m11159c("Expected textInputModifierNode to be " + lj4Var + " but was " + lj4Var2);
        }
        this.f7966a = null;
    }
}
