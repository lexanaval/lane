package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class me4 extends im5 {

    /* JADX INFO: renamed from: m0 */
    public static final C0617qm f22111m0;

    /* JADX INFO: renamed from: k0 */
    public ke4 f22112k0;

    /* JADX INFO: renamed from: l0 */
    public le4 f22113l0;

    static {
        C0617qm c0617qmM13028g = zl5.m13028g();
        int i = bc1.f2456j;
        c0617qmM13028g.m8759j(bc1.f2453g);
        c0617qmM13028g.m8766q(1.0f);
        c0617qmM13028g.m8767r(1);
        f22111m0 = c0617qmM13028g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public me4(te4 te4Var, ke4 ke4Var) {
        super(te4Var);
        this.f22112k0 = ke4Var;
        this.f22113l0 = te4Var.f33847p != null ? new le4(this) : null;
        if ((((nb5) ke4Var).f23501i.f23503k & 512) == 0) {
            return;
        }
        px7.m8567c();
        throw null;
    }

    /* JADX INFO: renamed from: M1 */
    public final void m7167M1() {
        if (this.f40907v) {
            return;
        }
        m5187v1();
        im5 im5Var = this.f14788D;
        im5Var.getClass();
        boolean z = im5Var.f40908w;
        im5Var.f40908w = this.f40908w;
        mo5151C0().mo279d();
        im5Var.f40908w = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: N1 */
    public final void m7168N1(ke4 ke4Var) {
        if (ke4Var.equals(this.f22112k0) || (((nb5) ke4Var).f23501i.f23503k & 512) == 0) {
            this.f22112k0 = ke4Var;
        } else {
            px7.m8567c();
        }
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: S */
    public final int mo26S(int i) {
        ke4 ke4Var = this.f22112k0;
        im5 im5Var = this.f14788D;
        im5Var.getClass();
        return ke4Var.mo4329x0(this, im5Var, i);
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: a */
    public final int mo27a(int i) {
        ke4 ke4Var = this.f22112k0;
        im5 im5Var = this.f14788D;
        im5Var.getClass();
        return ke4Var.mo4328m0(this, im5Var, i);
    }

    @Override // p000.l36
    /* JADX INFO: renamed from: c0 */
    public final void mo3183c0(long j, float f, y73 y73Var) {
        m5148A1(j, f, y73Var, null);
        m7167M1();
    }

    @Override // p000.im5, p000.l36
    /* JADX INFO: renamed from: d0 */
    public final void mo3184d0(long j, float f, dd3 dd3Var) {
        m5148A1(j, f, null, dd3Var);
        m7167M1();
    }

    @Override // p000.im5
    /* JADX INFO: renamed from: e1 */
    public final void mo5170e1() {
        if (this.f22113l0 == null) {
            this.f22113l0 = new le4(this);
        }
    }

    @Override // p000.im5
    /* JADX INFO: renamed from: h1 */
    public final zu4 mo5173h1() {
        return this.f22113l0;
    }

    @Override // p000.im5
    /* JADX INFO: renamed from: j1 */
    public final nb5 mo5175j1() {
        return ((nb5) this.f22112k0).f23501i;
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: l */
    public final int mo28l(int i) {
        ke4 ke4Var = this.f22112k0;
        im5 im5Var = this.f14788D;
        im5Var.getClass();
        return ke4Var.mo4326I0(this, im5Var, i);
    }

    @Override // p000.xu4
    /* JADX INFO: renamed from: p0 */
    public final int mo6775p0(AbstractC0685sf abstractC0685sf) {
        le4 le4Var = this.f22113l0;
        if (le4Var == null) {
            return z14.m12819r(this, abstractC0685sf);
        }
        le5 le5Var = le4Var.f43950H;
        int iM6779d = le5Var.m6779d(abstractC0685sf);
        if (iM6779d >= 0) {
            return le5Var.f19641c[iM6779d];
        }
        return Integer.MIN_VALUE;
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: q */
    public final int mo29q(int i) {
        ke4 ke4Var = this.f22112k0;
        im5 im5Var = this.f14788D;
        im5Var.getClass();
        return ke4Var.mo4327j(this, im5Var, i);
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: s */
    public final l36 mo30s(long j) {
        m6527j0(j);
        ke4 ke4Var = this.f22112k0;
        im5 im5Var = this.f14788D;
        im5Var.getClass();
        m5154D1(ke4Var.mo241e(this, im5Var, j));
        m5186u1();
        return this;
    }

    @Override // p000.im5
    /* JADX INFO: renamed from: z1 */
    public final void mo5193z1(x61 x61Var, dd3 dd3Var) {
        im5 im5Var;
        im5 im5Var2 = this.f14788D;
        im5Var2.getClass();
        im5Var2.m5168c1(x61Var, dd3Var);
        if (!we4.m11489a(this.f14787C).getShowLayoutBounds() || (im5Var = this.f14788D) == null) {
            return;
        }
        if (x04.m11749a(this.f19045k, im5Var.f19045k) && p04.m8246b(im5Var.f14798N, 0L)) {
            return;
        }
        long j = this.f19045k;
        x61Var.mo9344l(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, f22111m0);
    }
}
