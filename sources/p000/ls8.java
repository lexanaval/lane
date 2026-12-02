package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ls8 extends k32 implements jj1, vr8 {

    /* JADX INFO: renamed from: A */
    public y73 f20339A;

    /* JADX INFO: renamed from: B */
    public y73 f20340B;

    /* JADX INFO: renamed from: C */
    public xf8 f20341C;

    /* JADX INFO: renamed from: D */
    public final q42 f20342D = ae8.m271b(new mw7(this, (byte) 14));

    /* JADX INFO: renamed from: E */
    public uj7 f20343E = uj7.f35798e;

    /* JADX INFO: renamed from: y */
    public f09 f20344y;

    /* JADX INFO: renamed from: z */
    public y73 f20345z;

    public ls8(f09 f09Var, y73 y73Var, y73 y73Var2, y73 y73Var3) {
        this.f20344y = f09Var;
        this.f20345z = y73Var;
        this.f20339A = y73Var2;
        this.f20340B = y73Var3;
    }

    @Override // p000.vr8
    /* JADX INFO: renamed from: c0 */
    public final ur8 mo6989c0() {
        return (ur8) this.f20342D.getValue();
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        f09 f09Var = this.f20344y;
        f09Var.f8674b = e09.f6996k;
        f09Var.f8673a = this;
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        f09 f09Var = this.f20344y;
        f09Var.f8674b = e09.f6995j;
        f09Var.f8673a = null;
    }

    @Override // p000.vr8
    /* JADX INFO: renamed from: k */
    public final long mo6990k(be4 be4Var) {
        return mo6991q(be4Var).m10734h();
    }

    @Override // p000.vr8
    /* JADX INFO: renamed from: q */
    public final uj7 mo6991q(be4 be4Var) {
        if (!this.f23514v) {
            return this.f20343E;
        }
        uj7 uj7Var = (uj7) this.f20340B.mo37c(be4Var);
        if (uj7Var == null) {
            return this.f20343E;
        }
        this.f20343E = uj7Var;
        return uj7Var;
    }
}
