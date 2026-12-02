package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qn1 extends AbstractC0375k2 {

    /* JADX INFO: renamed from: l */
    public final dy4 f29060l;

    /* JADX INFO: renamed from: m */
    public final dy4 f29061m;

    /* JADX INFO: renamed from: n */
    public final dy4 f29062n;

    /* JADX INFO: renamed from: o */
    public final v84 f29063o;

    /* JADX INFO: renamed from: p */
    public final dy4 f29064p;

    /* JADX INFO: renamed from: q */
    public final dy4 f29065q;

    public qn1(xh5 xh5Var, dy4 dy4Var, dy4 dy4Var2, dy4 dy4Var3, v84 v84Var, dy4 dy4Var4, dy4 dy4Var5) {
        super(xh5Var);
        this.f29060l = dy4Var;
        this.f29061m = dy4Var2;
        this.f29062n = dy4Var3;
        this.f29063o = v84Var;
        this.f29064p = dy4Var4;
        this.f29065q = dy4Var5;
    }

    @Override // p000.AbstractC0375k2, p000.bc6
    /* JADX INFO: renamed from: E */
    public final void mo1020E() {
        this.f29061m.mo240b();
    }

    @Override // p000.AbstractC0375k2, p000.bc6
    /* JADX INFO: renamed from: K */
    public final void mo1032K(long j) {
        Long lValueOf = Long.valueOf(j);
        if (j == -9223372036854775807L) {
            lValueOf = null;
        }
        this.f29063o.mo37c(Long.valueOf(lValueOf != null ? lValueOf.longValue() : 0L));
    }

    @Override // p000.AbstractC0375k2, p000.bc6
    /* JADX INFO: renamed from: K0 */
    public final void mo1033K0() {
        this.f29065q.mo240b();
    }

    @Override // p000.AbstractC0375k2, p000.bc6
    /* JADX INFO: renamed from: L0 */
    public final void mo1035L0() {
        bc6 bc6Var = (bc6) this.f17149j;
        this.f29063o.mo37c(Long.valueOf(bc6Var.mo1048S() + bc6Var.mo1043P0()));
    }

    @Override // p000.AbstractC0375k2, p000.bc6
    /* JADX INFO: renamed from: M0 */
    public final void mo1037M0() {
        bc6 bc6Var = (bc6) this.f17149j;
        long jMo1043P0 = bc6Var.mo1043P0() - bc6Var.mo1045Q0();
        if (jMo1043P0 < 0) {
            jMo1043P0 = 0;
        }
        this.f29063o.mo37c(Long.valueOf(jMo1043P0));
    }

    @Override // p000.AbstractC0375k2, p000.bc6
    /* JADX INFO: renamed from: N */
    public final void mo1038N() {
        this.f29064p.mo240b();
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: Q */
    public final void mo1044Q(boolean z) {
        (z ? this.f29060l : this.f29061m).mo240b();
    }

    @Override // p000.AbstractC0375k2, p000.bc6
    /* JADX INFO: renamed from: R */
    public final void mo1046R(int i) {
        this.f29063o.mo37c(0L);
    }

    @Override // p000.AbstractC0375k2, p000.bc6
    /* JADX INFO: renamed from: Z */
    public final void mo1055Z() {
        this.f29065q.mo240b();
    }

    @Override // p000.AbstractC0375k2, p000.bc6
    /* JADX INFO: renamed from: f */
    public final void mo1065f(int i, long j) {
        mo1032K(j);
    }

    @Override // p000.AbstractC0375k2, p000.bc6
    /* JADX INFO: renamed from: i0 */
    public final void mo1072i0() {
        this.f29060l.mo240b();
    }

    @Override // p000.AbstractC0375k2, p000.bc6
    public final void stop() {
        this.f29062n.mo240b();
    }

    @Override // p000.AbstractC0375k2, p000.bc6
    /* JADX INFO: renamed from: u */
    public final void mo1094u() {
        this.f29064p.mo240b();
    }

    @Override // p000.AbstractC0375k2, p000.bc6
    /* JADX INFO: renamed from: w */
    public final void mo1098w() {
        this.f29063o.mo37c(0L);
    }
}
