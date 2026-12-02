package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class it7 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final id0 f15191b;

    /* JADX INFO: renamed from: c */
    public final ig9 f15192c;

    /* JADX INFO: renamed from: d */
    public final t17 f15193d;

    /* JADX INFO: renamed from: e */
    public final l86 f15194e;

    /* JADX INFO: renamed from: f */
    public final C0715t8 f15195f;

    /* JADX INFO: renamed from: g */
    public final pg7 f15196g;

    /* JADX INFO: renamed from: h */
    public final C0552ov f15197h;

    /* JADX INFO: renamed from: i */
    public final dw6 f15198i;

    /* JADX INFO: renamed from: j */
    public final ly6 f15199j;

    /* JADX INFO: renamed from: k */
    public final ck0 f15200k;

    /* JADX INFO: renamed from: l */
    public final mg8 f15201l;

    /* JADX INFO: renamed from: m */
    public final mg8 f15202m;

    /* JADX INFO: renamed from: n */
    public final t27 f15203n;

    /* JADX INFO: renamed from: o */
    public final C0434lo f15204o;

    /* JADX INFO: renamed from: p */
    public boolean f15205p;

    /* JADX INFO: renamed from: q */
    public xf8 f15206q;

    /* JADX INFO: renamed from: r */
    public final se7 f15207r;

    /* JADX INFO: renamed from: s */
    public final se7 f15208s;

    public it7(id0 id0Var, ig9 ig9Var, gs1 gs1Var, t17 t17Var, i17 i17Var, l86 l86Var, C0715t8 c0715t8, pg7 pg7Var, C0552ov c0552ov, dw6 dw6Var, ly6 ly6Var, ck0 ck0Var, C0408kz c0408kz) {
        this.f15191b = id0Var;
        this.f15192c = ig9Var;
        this.f15193d = t17Var;
        this.f15194e = l86Var;
        this.f15195f = c0715t8;
        this.f15196g = pg7Var;
        this.f15197h = c0552ov;
        this.f15198i = dw6Var;
        this.f15199j = ly6Var;
        this.f15200k = ck0Var;
        mg8 mg8VarM51e = a25.m51e(Boolean.FALSE);
        this.f15201l = mg8VarM51e;
        this.f15202m = mg8VarM51e;
        this.f15203n = new t27(i17Var, r00.m9066R(this));
        this.f15204o = new C0434lo(this, null, (byte) 3);
        this.f15207r = ni0.m7553i0(new C0203fe(id0Var.f14320n, c0408kz.f18854e, new gw1(3, null, (byte) 1), (byte) 2), r00.m9066R(this), new gg8(5000L), null);
        this.f15208s = gs1Var.f11704b;
        if (c0408kz.f18855f != null) {
            return;
        }
        xf8 xf8VarM2776G = e65.m2776G(c0408kz.f18850a, null, cp1.f4895j, new C0045b4(c0408kz, null, (byte) 2), 1);
        c0408kz.f18855f = xf8VarM2776G;
        xf8VarM2776G.start();
    }

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        this.f15194e.m6610C(false);
        dw6 dw6Var = this.f15198i;
        if (dw6Var != null) {
            dw6Var.m2587g(false);
        }
        ly6 ly6Var = this.f15199j;
        if (ly6Var != null) {
            ly6Var.m7022e(false);
        }
        ck0 ck0Var = this.f15200k;
        if (ck0Var != null) {
            ck0Var.m1784l(false);
        }
        C0552ov c0552ov = this.f15197h;
        if (c0552ov != null) {
            c0552ov.m8167q(false);
        }
        t27 t27Var = this.f15203n;
        t27Var.f33290i++;
        xf8 xf8Var = t27Var.f33288g;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        t27Var.f33288g = null;
        f11 f11Var = t27Var.f33289h;
        if (f11Var != null) {
            f11Var.mo3252c(null);
        }
        t27Var.f33289h = null;
        t27Var.f33286e.m7181m(null, new u27());
        this.f15193d.f33240m.m7181m(null, new t48());
        id0 id0Var = this.f15191b;
        if (id0Var.f14323q == this.f15204o) {
            id0Var.f14323q = null;
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m5275t(boolean z) {
        u56 u56Var;
        l86 l86Var = this.f15194e;
        mg8 mg8Var = this.f15201l;
        if (!z && ((Boolean) mg8Var.getValue()).booleanValue()) {
            l86Var.f19361f.m10619b();
            bc0 bc0Var = l86Var.f19338T;
            if (bc0Var != null && (u56Var = (u56) bc0Var.f2441c) != null) {
                u56Var.m10619b();
            }
            l86Var.m6643l(true);
        }
        l86Var.m6610C(z);
        Boolean boolValueOf = Boolean.valueOf(z);
        mg8Var.getClass();
        mg8Var.m7181m(null, boolValueOf);
        dw6 dw6Var = this.f15198i;
        if (dw6Var != null) {
            dw6Var.m2587g(z);
        }
        ly6 ly6Var = this.f15199j;
        if (ly6Var != null) {
            ly6Var.m7022e(z);
        }
        ck0 ck0Var = this.f15200k;
        if (ck0Var != null) {
            ck0Var.m1784l(z);
        }
        C0552ov c0552ov = this.f15197h;
        if (c0552ov != null) {
            c0552ov.m8167q(z);
        }
        C0715t8 c0715t8 = this.f15195f;
        if (c0715t8 != null) {
            c0715t8.m10109l();
        }
    }
}
