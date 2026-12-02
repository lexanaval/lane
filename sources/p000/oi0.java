package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oi0 extends nb5 implements kd2, ip5, f38 {

    /* JADX INFO: renamed from: A */
    public long f25439A;

    /* JADX INFO: renamed from: B */
    public ce4 f25440B;

    /* JADX INFO: renamed from: C */
    public cr4 f25441C;

    /* JADX INFO: renamed from: D */
    public k78 f25442D;

    /* JADX INFO: renamed from: E */
    public cr4 f25443E;

    /* JADX INFO: renamed from: w */
    public long f25444w;

    /* JADX INFO: renamed from: x */
    public o01 f25445x;

    /* JADX INFO: renamed from: y */
    public float f25446y;

    /* JADX INFO: renamed from: z */
    public k78 f25447z;

    @Override // p000.ip5
    /* JADX INFO: renamed from: B0 */
    public final void mo3222B0() {
        this.f25439A = 9205357640488583168L;
        this.f25440B = null;
        this.f25441C = null;
        this.f25442D = null;
        x11.m11768C(this);
    }

    @Override // p000.kd2
    /* JADX INFO: renamed from: E0 */
    public final void mo591E0(ve4 ve4Var) {
        cr4 cr4Var;
        cr4 cr4Var2;
        a71 a71Var = ve4Var.f36969i;
        if (this.f25447z == e65.f7205r) {
            if (!ua9.m10669a(this.f25444w, bc1.f2455i)) {
                md2.m7146Y(ve4Var, this.f25444w, 0L, 0L, 0.0f, null, null, 126);
            }
            o01 o01Var = this.f25445x;
            if (o01Var != null) {
                md2.m7144Q0(ve4Var, o01Var, 0L, 0L, this.f25446y, null, null, 0, 118);
            }
        } else {
            if (ib8.m4952a(a71Var.mo7155h(), this.f25439A) && ve4Var.getLayoutDirection() == this.f25440B && z14.m12812k(this.f25442D, this.f25447z)) {
                cr4Var = this.f25441C;
                cr4Var.getClass();
            } else {
                bz4.m1402p(this, new C0058bh(this, ve4Var, (byte) 14));
                cr4Var = this.f25443E;
                this.f25443E = null;
            }
            this.f25441C = cr4Var;
            this.f25439A = a71Var.mo7155h();
            this.f25440B = ve4Var.getLayoutDirection();
            this.f25442D = this.f25447z;
            cr4Var.getClass();
            if (ua9.m10669a(this.f25444w, bc1.f2455i)) {
                cr4Var2 = cr4Var;
            } else {
                cr4Var2 = cr4Var;
                qr4.m8914q(ve4Var, cr4Var2, this.f25444w, 0.0f, 60);
            }
            o01 o01Var2 = this.f25445x;
            if (o01Var2 != null) {
                qr4.m8913p(ve4Var, cr4Var2, o01Var2, this.f25446y, 56);
            }
        }
        ve4Var.m11009a();
    }

    @Override // p000.f38
    /* JADX INFO: renamed from: T0 */
    public final void mo519T0(o38 o38Var) {
        m38.m7099q(o38Var, this.f25447z);
    }

    @Override // p000.f38
    /* JADX INFO: renamed from: l */
    public final boolean mo1370l() {
        return false;
    }
}
