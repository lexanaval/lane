package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ch4 {

    /* JADX INFO: renamed from: a */
    public final zo1 f4292a;

    /* JADX INFO: renamed from: b */
    public final ad3 f4293b;

    /* JADX INFO: renamed from: c */
    public final xh2 f4294c;

    /* JADX INFO: renamed from: d */
    public k99 f4295d;

    /* JADX INFO: renamed from: e */
    public ev2 f4296e;

    /* JADX INFO: renamed from: f */
    public k99 f4297f;

    /* JADX INFO: renamed from: g */
    public boolean f4298g;

    /* JADX INFO: renamed from: h */
    public final ky5 f4299h;

    /* JADX INFO: renamed from: i */
    public final ky5 f4300i;

    /* JADX INFO: renamed from: j */
    public final ky5 f4301j;

    /* JADX INFO: renamed from: k */
    public final ky5 f4302k;

    /* JADX INFO: renamed from: l */
    public long f4303l;

    /* JADX INFO: renamed from: m */
    public long f4304m;

    /* JADX INFO: renamed from: n */
    public long f4305n;

    /* JADX INFO: renamed from: o */
    public dd3 f4306o;

    /* JADX INFO: renamed from: p */
    public final C0585pr f4307p;

    /* JADX INFO: renamed from: q */
    public final C0585pr f4308q;

    /* JADX INFO: renamed from: r */
    public final ky5 f4309r;

    public ch4(zo1 zo1Var, ad3 ad3Var, xh2 xh2Var) {
        this.f4292a = zo1Var;
        this.f4293b = ad3Var;
        this.f4294c = xh2Var;
        Boolean bool = Boolean.FALSE;
        this.f4299h = i15.m4847q(bool);
        this.f4300i = i15.m4847q(bool);
        this.f4301j = i15.m4847q(bool);
        this.f4302k = i15.m4847q(bool);
        this.f4303l = 9223372034707292159L;
        this.f4304m = 0L;
        this.f4305n = 9223372034707292159L;
        this.f4306o = ad3Var != null ? ad3Var.mo244c() : null;
        this.f4307p = new C0585pr(new p04(0L), kg3.f17827H, null, 12);
        this.f4308q = new C0585pr(Float.valueOf(1.0f), kg3.f17821B, null, 12);
        this.f4309r = i15.m4847q(new p04(0L));
    }

    /* JADX INFO: renamed from: a */
    public final void m1731a() {
        dd3 dd3Var = this.f4306o;
        k99 k99Var = this.f4295d;
        ky5 ky5Var = this.f4300i;
        boolean zBooleanValue = ((Boolean) ky5Var.getValue()).booleanValue();
        zo1 zo1Var = this.f4292a;
        if (zBooleanValue || k99Var == null || dd3Var == null) {
            if (m1732b()) {
                if (dd3Var != null) {
                    dd3Var.m2340g(1.0f);
                }
                e65.m2776G(zo1Var, null, null, new zg4(this, null, (byte) 0), 3);
                return;
            }
            return;
        }
        ky5Var.setValue(Boolean.TRUE);
        boolean zM1732b = m1732b();
        boolean z = !zM1732b;
        if (!zM1732b) {
            dd3Var.m2340g(0.0f);
        }
        e65.m2776G(zo1Var, null, null, new bh4(z, this, k99Var, dd3Var, null), 3);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1732b() {
        return ((Boolean) this.f4301j.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: c */
    public final void m1733c() {
        ad3 ad3Var;
        ky5 ky5Var = this.f4299h;
        boolean zBooleanValue = ((Boolean) ky5Var.getValue()).booleanValue();
        zo1 zo1Var = this.f4292a;
        if (zBooleanValue) {
            ky5Var.setValue(Boolean.FALSE);
            e65.m2776G(zo1Var, null, null, new zg4(this, null, (byte) 2), 3);
        }
        ky5 ky5Var2 = this.f4300i;
        if (((Boolean) ky5Var2.getValue()).booleanValue()) {
            ky5Var2.setValue(Boolean.FALSE);
            e65.m2776G(zo1Var, null, null, new zg4(this, null, (byte) 3), 3);
        }
        if (m1732b()) {
            this.f4301j.setValue(Boolean.FALSE);
            e65.m2776G(zo1Var, null, null, new zg4(this, null, (byte) 4), 3);
        }
        this.f4298g = false;
        m1734d(0L);
        this.f4303l = 9223372034707292159L;
        dd3 dd3Var = this.f4306o;
        if (dd3Var != null && (ad3Var = this.f4293b) != null) {
            ad3Var.mo242a(dd3Var);
        }
        this.f4306o = null;
        this.f4295d = null;
        this.f4297f = null;
        this.f4296e = null;
    }

    /* JADX INFO: renamed from: d */
    public final void m1734d(long j) {
        this.f4309r.setValue(new p04(j));
    }
}
