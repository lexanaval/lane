package p000;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vv8 {

    /* JADX INFO: renamed from: a */
    public final dz3 f37685a;

    /* JADX INFO: renamed from: b */
    public us8 f37686b;

    /* JADX INFO: renamed from: c */
    public final ky5 f37687c;

    /* JADX INFO: renamed from: d */
    public final ky5 f37688d;

    /* JADX INFO: renamed from: e */
    public final ky5 f37689e;

    /* JADX INFO: renamed from: f */
    public final vk1 f37690f;

    /* JADX INFO: renamed from: g */
    public final kf5 f37691g;

    public vv8(String str, long j, dz3 dz3Var) {
        this.f37685a = dz3Var;
        this.f37686b = new us8(new vs8(str, qr4.m8903f(str.length(), j), null, null, null, null, null, 124), null, null, null, 14);
        Boolean bool = Boolean.FALSE;
        i15.m4847q(bool);
        this.f37687c = i15.m4847q(new vs8(str, j, null, null, null, null, null, 124));
        this.f37688d = i15.m4847q(bool);
        this.f37689e = i15.m4847q(bool);
        this.f37690f = new vk1(this);
        this.f37691g = new kf5(0, new C0399kq[16]);
    }

    /* JADX INFO: renamed from: a */
    public final void m11141a(mz3 mz3Var, boolean z, rt8 rt8Var) {
        vs8 vs8VarM11142b = m11142b();
        if (((kf5) this.f37686b.m10795a().f8166j).f17778k == 0 && dx8.m2610c(vs8VarM11142b.f37528l, this.f37686b.f36095o)) {
            if (z14.m12812k(vs8VarM11142b.f37529m, this.f37686b.f36096p) && z14.m12812k(vs8VarM11142b.f37530n, this.f37686b.f36098r) && z14.m12812k(vs8VarM11142b.f37525i, this.f37686b.f36097q)) {
                return;
            }
            vs8 vs8VarM11142b2 = m11142b();
            String string = this.f37686b.f36091k.toString();
            us8 us8Var = this.f37686b;
            long j = us8Var.f36095o;
            dx8 dx8Var = us8Var.f36096p;
            m11146f(vs8VarM11142b2, new vs8(string, j, dx8Var, us8Var.f36098r, s85.m9663j(dx8Var, us8Var.f36097q), null, vs8VarM11142b.f37526j, 32), z);
            return;
        }
        boolean z2 = false;
        boolean z3 = ((kf5) this.f37686b.m10795a().f8166j).f17778k != 0;
        String string2 = this.f37686b.f36091k.toString();
        us8 us8Var2 = this.f37686b;
        long j2 = us8Var2.f36095o;
        dx8 dx8Var2 = us8Var2.f36096p;
        vs8 vs8Var = new vs8(string2, j2, dx8Var2, us8Var2.f36098r, s85.m9663j(dx8Var2, us8Var2.f36097q), null, s85.m9672s(this.f37686b), 32);
        if (mz3Var == null) {
            if (z3 && z) {
                z2 = true;
            }
            m11146f(vs8VarM11142b, vs8Var, z2);
            m11143c(vs8VarM11142b, vs8Var, this.f37686b.m10795a(), rt8Var);
            return;
        }
        us8 us8Var3 = new us8(vs8Var, this.f37686b.m10795a(), vs8VarM11142b, null, 8);
        mz3Var.mo4498c(us8Var3);
        j81 j81Var = us8Var3.f36091k;
        boolean zM10750N = ul8.m10750N(j81Var, vs8Var);
        boolean zM2610c = dx8.m2610c(us8Var3.f36095o, vs8Var.f37528l);
        mx8 mx8Var = us8Var3.f36092l;
        zv8 zv8Var = vs8Var.f37526j;
        boolean zM12812k = z14.m12812k(mx8Var, zv8Var != null ? zv8Var.f43993a : null);
        if (zM10750N && zM2610c && zM12812k) {
            m11146f(vs8VarM11142b, us8.m10794h(us8Var3, 0L, vs8Var.f37529m, 13), z);
        } else {
            vs8 vs8VarM10794h = us8.m10794h(this.f37686b, 0L, null, 15);
            if (!zM10750N || !zM12812k) {
                this.f37686b = new us8(new vs8(j81Var.toString(), us8Var3.f36095o, null, null, null, null, s85.m9672s(us8Var3), 60), null, null, null, 14);
            } else if (!zM2610c) {
                us8 us8Var4 = this.f37686b;
                long j3 = us8Var3.f36095o;
                us8Var4.m10800g(qr4.m8900c((int) (j3 >> 32), (int) (j3 & 4294967295L)));
            }
            if (!zM10750N || !zM2610c || !z14.m12812k(vs8VarM10794h.f37529m, us8Var3.f36096p)) {
                this.f37686b.m10799f(null);
            }
            m11146f(vs8VarM10794h, us8.m10794h(this.f37686b, 0L, null, 15), true);
        }
        m11143c(vs8VarM11142b, m11142b(), us8Var3.m10795a(), rt8Var);
    }

    /* JADX INFO: renamed from: b */
    public final vs8 m11142b() {
        return (vs8) this.f37687c.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final void m11143c(vs8 vs8Var, vs8 vs8Var2, ep3 ep3Var, rt8 rt8Var) {
        int iOrdinal = rt8Var.ordinal();
        dz3 dz3Var = this.f37685a;
        if (iOrdinal == 0) {
            du4.m2536G(dz3Var, vs8Var, vs8Var2, ep3Var, true);
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                du4.m2536G(dz3Var, vs8Var, vs8Var2, ep3Var, false);
                return;
            } else {
                fr2.m3615n();
                return;
            }
        }
        ((ky5) dz3Var.f6938k).setValue(null);
        xb9 xb9Var = (xb9) dz3Var.f6937j;
        xb9Var.f40078b.clear();
        xb9Var.f40079c.clear();
    }

    /* JADX INFO: renamed from: d */
    public final void m11144d(boolean z) {
        this.f37689e.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: e */
    public final void m11145e(boolean z) {
        this.f37688d.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: f */
    public final void m11146f(vs8 vs8Var, vs8 vs8Var2, boolean z) {
        int i;
        int iM2613f;
        this.f37687c.setValue(vs8Var2);
        kf5 kf5Var = this.f37691g;
        Object[] objArr = kf5Var.f17776i;
        int i2 = kf5Var.f17778k;
        for (int i3 = 0; i3 < i2; i3++) {
            C0399kq c0399kq = (C0399kq) objArr[i3];
            boolean z2 = (!z || ul8.m10750N(vs8Var.f37527k, vs8Var2) || vs8Var.f37529m == null) ? false : true;
            dz3 dz3Var = c0399kq.f18456a;
            long j = vs8Var.f37528l;
            dx8 dx8Var = vs8Var.f37529m;
            long j2 = vs8Var2.f37528l;
            dx8 dx8Var2 = vs8Var2.f37529m;
            if (z2) {
                dz3Var.m2686C().restartInput((View) dz3Var.f6937j);
            } else if (!dx8.m2610c(j, j2) || !z14.m12812k(dx8Var, dx8Var2)) {
                int iM2614g = dx8.m2614g(j2);
                int iM2613f2 = dx8.m2613f(j2);
                if (dx8Var2 != null) {
                    long j3 = dx8Var2.f6870a;
                    int iM2614g2 = dx8.m2614g(j3);
                    iM2613f = dx8.m2613f(j3);
                    i = iM2614g2;
                } else {
                    i = -1;
                    iM2613f = -1;
                }
                dz3Var.m2686C().updateSelection((View) dz3Var.f6937j, iM2614g, iM2613f2, i, iM2613f);
            }
        }
        m11145e(false);
    }

    public final String toString() {
        nd8 nd8VarM4155c = gm7.m4155c();
        y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
        nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
        try {
            return "TextFieldState(selection=" + dx8.m2616i(m11142b().f37528l) + ", text=\"" + ((Object) m11142b().f37527k) + "\")";
        } finally {
            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public vv8(String str) {
        int length = str.length();
        this(qr4.m8900c(length, length), str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public vv8(long j, String str) {
        wn2 wn2Var = wn2.f38991i;
        this(str, j, new dz3((qx8) null, new xb9(100, wn2Var, wn2Var)));
    }
}
