package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tc6 {

    /* JADX INFO: renamed from: a */
    public final zo1 f33709a;

    /* JADX INFO: renamed from: b */
    public final gy5 f33710b;

    /* JADX INFO: renamed from: c */
    public final gy5 f33711c;

    /* JADX INFO: renamed from: d */
    public xf8 f33712d;

    /* JADX INFO: renamed from: e */
    public int f33713e;

    /* JADX INFO: renamed from: f */
    public boolean f33714f;

    /* JADX INFO: renamed from: g */
    public float f33715g;

    /* JADX INFO: renamed from: h */
    public float f33716h;

    /* JADX INFO: renamed from: i */
    public final ky5 f33717i;

    /* JADX INFO: renamed from: j */
    public final hy5 f33718j;

    /* JADX INFO: renamed from: k */
    public final ky5 f33719k;

    /* JADX INFO: renamed from: l */
    public final ky5 f33720l;

    /* JADX INFO: renamed from: m */
    public final ky5 f33721m;

    /* JADX INFO: renamed from: n */
    public final ky5 f33722n;

    /* JADX INFO: renamed from: o */
    public float f33723o;

    public tc6(zo1 zo1Var) {
        zo1Var.getClass();
        this.f33709a = zo1Var;
        gy5 gy5Var = new gy5(0.0f);
        this.f33710b = gy5Var;
        this.f33711c = gy5Var;
        this.f33717i = i15.m4847q(null);
        this.f33718j = new hy5(0);
        Boolean bool = Boolean.FALSE;
        this.f33719k = i15.m4847q(bool);
        this.f33720l = i15.m4847q(null);
        this.f33721m = i15.m4847q(bool);
        this.f33722n = i15.m4847q(null);
    }

    /* JADX INFO: renamed from: b */
    public static void m10184b(tc6 tc6Var) {
        tc6Var.f33714f = false;
        tc6Var.m10193j(null);
        tc6Var.f33718j.m4728i(0);
        tc6Var.m10195l(false);
        tc6Var.m10194k(false);
        tc6Var.m10185a(0.0f, 0.0f, new rc6(tc6Var, (byte) 1));
    }

    /* JADX INFO: renamed from: a */
    public final void m10185a(float f, float f2, w73 w73Var) {
        int iM10190g = m10190g();
        float fM4324h = this.f33710b.m4324h();
        if (fM4324h == f) {
            w73Var.mo240b();
            return;
        }
        float fAbs = Math.abs(f - fM4324h) * 20.493902f;
        this.f33712d = e65.m2776G(this.f33709a, null, null, new sc6(fM4324h, f, nv4.m7751j(f2, -fAbs, fAbs), iM10190g, this, w73Var, null), 3);
    }

    /* JADX INFO: renamed from: c */
    public final void m10186c(float f, float f2) {
        if (!this.f33714f || f2 <= 0.0f) {
            return;
        }
        float f3 = this.f33715g + f;
        this.f33715g = f3;
        this.f33710b.m4325i(nv4.m7751j(f3, (-f2) * 0.6f, f2 * 0.6f) + this.f33716h);
    }

    /* JADX INFO: renamed from: d */
    public final void m10187d(qc6 qc6Var) {
        qc6 qc6VarM10189f = m10189f();
        if (qc6VarM10189f != null) {
            if (z14.m12812k(qc6Var != null ? qc6Var.f28613a : null, qc6VarM10189f.f28613a) && qc6Var.f28614b == qc6VarM10189f.f28614b) {
                List list = qc6Var.f28615c;
                List list2 = qc6Var.f28618f;
                jc6 jc6Var = qc6VarM10189f.f28616d;
                jc6 jc6Var2 = qc6Var.f28616d;
                if (jc6Var2 != null && jc6Var2.f16013d && jc6Var != null && z14.m12812k(jc6Var.f16010a, jc6Var2.f16010a) && jc6Var.f16012c == jc6Var2.f16012c) {
                    jc6Var = jc6Var2;
                }
                jc6 jc6Var3 = qc6VarM10189f.f28617e;
                jc6 jc6Var4 = qc6Var.f28617e;
                if (jc6Var4 != null && jc6Var4.f16013d && jc6Var3 != null && z14.m12812k(jc6Var3.f16010a, jc6Var4.f16010a) && jc6Var3.f16012c == jc6Var4.f16012c) {
                    jc6Var3 = jc6Var4;
                }
                List list3 = qc6VarM10189f.f28620h;
                if (list3 == null) {
                    list3 = qc6Var.f28620h;
                }
                List list4 = list3;
                List list5 = qc6VarM10189f.f28621i;
                if (list5 == null) {
                    list5 = qc6Var.f28621i;
                }
                m10192i(qc6.m8696a(qc6VarM10189f, list, jc6Var, jc6Var3, list2, 0.0f, list4, list5, null, 579));
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final jc6 m10188e() {
        return (jc6) this.f33722n.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final qc6 m10189f() {
        return (qc6) this.f33717i.getValue();
    }

    /* JADX INFO: renamed from: g */
    public final int m10190g() {
        this.f33713e++;
        xf8 xf8Var = this.f33712d;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f33712d = null;
        return this.f33713e;
    }

    /* JADX INFO: renamed from: h */
    public final float m10191h(qc6 qc6Var) {
        return m10189f() == qc6Var ? this.f33710b.m4324h() : qc6Var.f28623k;
    }

    /* JADX INFO: renamed from: i */
    public final void m10192i(qc6 qc6Var) {
        qc6 qc6VarM10189f = m10189f();
        if (qc6VarM10189f != null) {
            qc6VarM10189f.f28623k = this.f33710b.m4324h();
        }
        this.f33717i.setValue(qc6Var);
    }

    /* JADX INFO: renamed from: j */
    public final void m10193j(jc6 jc6Var) {
        this.f33722n.setValue(jc6Var);
    }

    /* JADX INFO: renamed from: k */
    public final void m10194k(boolean z) {
        this.f33719k.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: l */
    public final void m10195l(boolean z) {
        this.f33721m.setValue(Boolean.valueOf(z));
    }
}
