package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lm8 extends k32 implements qt6, bz2, sz2 {

    /* JADX INFO: renamed from: A */
    public final fp8 f20065A;

    /* JADX INFO: renamed from: y */
    public w73 f20066y;

    /* JADX INFO: renamed from: z */
    public boolean f20067z;

    public lm8(w73 w73Var) {
        this.f20066y = w73Var;
        C0062bl c0062bl = new C0062bl(this, (byte) 4);
        ft6 ft6Var = bp8.f3110a;
        fp8 fp8Var = new fp8(null, null, null, c0062bl);
        m5993n1(fp8Var);
        this.f20065A = fp8Var;
    }

    @Override // p000.qt6
    /* JADX INFO: renamed from: F */
    public final void mo3598F(ft6 ft6Var, gt6 gt6Var, long j) {
        this.f20065A.mo3598F(ft6Var, gt6Var, j);
    }

    @Override // p000.bz2
    /* JADX INFO: renamed from: P */
    public final void mo1384P(uz2 uz2Var) {
        this.f20067z = uz2Var.m10836b();
    }

    @Override // p000.qt6
    /* JADX INFO: renamed from: R */
    public final void mo3599R() {
        this.f20065A.mo3599R();
    }

    @Override // p000.qt6
    /* JADX INFO: renamed from: u */
    public final long mo6902u() {
        kb2 kb2Var = e65.f7206s;
        e42 e42Var = C0823w5.m11355R(this).f33821G;
        kb2Var.getClass();
        int i = a19.f48b;
        return s85.m9646A(e42Var.mo849H0(10.0f), e42Var.mo849H0(40.0f), e42Var.mo849H0(10.0f), e42Var.mo849H0(40.0f));
    }
}
