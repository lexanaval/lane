package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t41 extends nb5 implements ip5, n11, kd2 {

    /* JADX INFO: renamed from: w */
    public final u41 f33331w;

    /* JADX INFO: renamed from: x */
    public boolean f33332x;

    /* JADX INFO: renamed from: y */
    public sx7 f33333y;

    /* JADX INFO: renamed from: z */
    public y73 f33334z;

    public t41(u41 u41Var, y73 y73Var) {
        this.f33331w = u41Var;
        this.f33334z = y73Var;
        u41Var.f35073i = this;
        u41Var.f35075k = new C0083c6(this, (byte) 17);
    }

    @Override // p000.ip5
    /* JADX INFO: renamed from: B0 */
    public final void mo3222B0() {
        m10067n1();
    }

    @Override // p000.kd2
    /* JADX INFO: renamed from: E0 */
    public final void mo591E0(ve4 ve4Var) {
        boolean z = this.f33332x;
        u41 u41Var = this.f33331w;
        if (!z) {
            u41Var.f35074j = null;
            bz4.m1402p(this, new C0058bh(this, u41Var, (byte) 28));
            if (u41Var.f35074j == null) {
                throw ov6.m8177e("DrawResult not defined, did you forget to call onDraw?");
            }
            this.f33332x = true;
        }
        C0582po c0582po = u41Var.f35074j;
        c0582po.getClass();
        c0582po.f27564a.mo37c(ve4Var);
    }

    @Override // p000.kd2
    /* JADX INFO: renamed from: X */
    public final void mo6188X() {
        m10067n1();
    }

    @Override // p000.n11
    /* JADX INFO: renamed from: b */
    public final e42 mo4497b() {
        return C0823w5.m11355R(this).f33821G;
    }

    @Override // p000.j32
    /* JADX INFO: renamed from: d0 */
    public final void mo5499d0() {
        m10067n1();
    }

    @Override // p000.j32, p000.qt6
    /* JADX INFO: renamed from: f */
    public final void mo3601f() {
        m10067n1();
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        sx7 sx7Var = this.f33333y;
        if (sx7Var != null) {
            sx7Var.m9961d();
        }
    }

    @Override // p000.n11
    public final ce4 getLayoutDirection() {
        return C0823w5.m11355R(this).f33822H;
    }

    @Override // p000.n11
    /* JADX INFO: renamed from: h */
    public final long mo4499h() {
        return x11.m11778O(C0823w5.m11352O(this, 4).f19045k);
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: h1 */
    public final void mo3223h1() {
        m10067n1();
    }

    /* JADX INFO: renamed from: n1 */
    public final void m10067n1() {
        sx7 sx7Var = this.f33333y;
        if (sx7Var != null) {
            sx7Var.m9961d();
        }
        this.f33332x = false;
        this.f33331w.f35074j = null;
        x11.m11768C(this);
    }
}
