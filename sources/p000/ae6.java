package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ae6 {

    /* JADX INFO: renamed from: a */
    public final zo1 f634a;

    /* JADX INFO: renamed from: b */
    public final lx4 f635b;

    /* JADX INFO: renamed from: c */
    public final ky5 f636c;

    /* JADX INFO: renamed from: d */
    public final ky5 f637d;

    /* JADX INFO: renamed from: e */
    public final gy5 f638e;

    /* JADX INFO: renamed from: f */
    public final gy5 f639f;

    /* JADX INFO: renamed from: g */
    public final ky5 f640g;

    /* JADX INFO: renamed from: h */
    public final ky5 f641h;

    /* JADX INFO: renamed from: i */
    public xf8 f642i;

    /* JADX INFO: renamed from: j */
    public int f643j;

    /* JADX INFO: renamed from: k */
    public boolean f644k;

    /* JADX INFO: renamed from: l */
    public float f645l;

    /* JADX INFO: renamed from: m */
    public float f646m;

    public ae6(zo1 zo1Var, lx4 lx4Var) {
        zo1Var.getClass();
        this.f634a = zo1Var;
        this.f635b = lx4Var;
        Boolean bool = Boolean.FALSE;
        this.f636c = i15.m4847q(bool);
        this.f637d = i15.m4847q(bool);
        gy5 gy5Var = new gy5(0.0f);
        this.f638e = gy5Var;
        this.f639f = gy5Var;
        this.f640g = i15.m4847q(null);
        this.f641h = i15.m4847q(null);
        this.f645l = 1.0f;
    }

    /* JADX INFO: renamed from: a */
    public final void m265a() {
        if (m267c()) {
            if (m268d() || this.f644k) {
                this.f636c.setValue(Boolean.FALSE);
                this.f644k = false;
                m269e(0.0f, this.f646m);
                this.f646m = 0.0f;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m266b(float f, float f2) {
        if (!this.f644k || f2 <= 0.0f) {
            return;
        }
        gy5 gy5Var = this.f638e;
        gy5Var.m4325i(nv4.m7751j(gy5Var.m4324h() - (f / f2), 0.0f, 1.0f));
    }

    /* JADX INFO: renamed from: c */
    public final boolean m267c() {
        return ((Boolean) this.f637d.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m268d() {
        return ((Boolean) this.f636c.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: e */
    public final void m269e(float f, float f2) {
        this.f643j++;
        xf8 xf8Var = this.f642i;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f642i = null;
        this.f642i = e65.m2776G(this.f634a, null, null, new zd6(this.f638e.m4324h(), f, f2, this, this.f643j, null), 3);
    }
}
