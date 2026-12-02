package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class av4 implements be4 {

    /* JADX INFO: renamed from: i */
    public final zu4 f1722i;

    public av4(zu4 zu4Var) {
        this.f1722i = zu4Var;
    }

    @Override // p000.be4
    /* JADX INFO: renamed from: B */
    public final be4 mo631B() {
        zu4 zu4VarMo5173h1;
        if (!mo639g()) {
            sy3.m9965b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        im5 im5Var = ((im5) this.f1722i.f43945C.f14787C.f33828N.f13142e).f14789E;
        if (im5Var == null || (zu4VarMo5173h1 = im5Var.mo5173h1()) == null) {
            return null;
        }
        return zu4VarMo5173h1.f43948F;
    }

    @Override // p000.be4
    /* JADX INFO: renamed from: J */
    public final long mo632J(be4 be4Var, long j) {
        return mo634M(be4Var, j);
    }

    @Override // p000.be4
    /* JADX INFO: renamed from: L */
    public final long mo633L(long j) {
        return nq5.m7695g(this.f1722i.f43945C.mo633L(j), m637a());
    }

    @Override // p000.be4
    /* JADX INFO: renamed from: M */
    public final long mo634M(be4 be4Var, long j) {
        boolean z = be4Var instanceof av4;
        zu4 zu4Var = this.f1722i;
        if (!z) {
            zu4 zu4VarM1349q = bv4.m1349q(zu4Var);
            im5 im5Var = zu4VarM1349q.f43945C;
            long jMo634M = mo634M(zu4VarM1349q.f43948F, j);
            long j2 = zu4VarM1349q.f43946D;
            long jM7694f = nq5.m7694f(jMo634M, (((long) Float.floatToRawIntBits((int) (j2 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j2 & 4294967295L))) & 4294967295L));
            if (!im5Var.mo5175j1().f23514v) {
                sy3.m9965b("LayoutCoordinate operations are only valid when isAttached is true");
            }
            im5Var.m5185t1();
            im5 im5Var2 = im5Var.f14789E;
            if (im5Var2 != null) {
                im5Var = im5Var2;
            }
            return nq5.m7695g(jM7694f, im5Var.mo634M(be4Var, 0L));
        }
        zu4 zu4Var2 = ((av4) be4Var).f1722i;
        im5 im5Var3 = zu4Var2.f43945C;
        im5Var3.m5185t1();
        zu4 zu4VarMo5173h1 = zu4Var.f43945C.m5171f1(im5Var3).mo5173h1();
        if (zu4VarMo5173h1 != null) {
            long jM8247c = p04.m8247c(p04.m8248d(zu4Var2.m13144W0(zu4VarMo5173h1, false), dz0.m2649d0(j)), zu4Var.m13144W0(zu4VarMo5173h1, false));
            return (((long) Float.floatToRawIntBits((int) (jM8247c >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jM8247c & 4294967295L))) & 4294967295L);
        }
        zu4 zu4VarM1349q2 = bv4.m1349q(zu4Var2);
        long jM8248d = p04.m8248d(p04.m8248d(zu4Var2.m13144W0(zu4VarM1349q2, false), zu4VarM1349q2.f43946D), dz0.m2649d0(j));
        zu4 zu4VarM1349q3 = bv4.m1349q(zu4Var);
        long jM8247c2 = p04.m8247c(jM8248d, p04.m8248d(zu4Var.m13144W0(zu4VarM1349q3, false), zu4VarM1349q3.f43946D));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((int) (jM8247c2 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jM8247c2 & 4294967295L))) & 4294967295L);
        im5 im5Var4 = zu4VarM1349q3.f43945C.f14789E;
        im5Var4.getClass();
        im5 im5Var5 = zu4VarM1349q2.f43945C.f14789E;
        im5Var5.getClass();
        return im5Var4.mo634M(im5Var5, jFloatToRawIntBits);
    }

    @Override // p000.be4
    /* JADX INFO: renamed from: N */
    public final uj7 mo635N(be4 be4Var, boolean z) {
        return this.f1722i.f43945C.mo635N(be4Var, z);
    }

    @Override // p000.be4
    /* JADX INFO: renamed from: P */
    public final long mo636P(long j) {
        return this.f1722i.f43945C.mo636P(nq5.m7695g(j, m637a()));
    }

    /* JADX INFO: renamed from: a */
    public final long m637a() {
        zu4 zu4Var = this.f1722i;
        zu4 zu4VarM1349q = bv4.m1349q(zu4Var);
        return nq5.m7694f(mo634M(zu4VarM1349q.f43948F, 0L), zu4Var.f43945C.mo634M(zu4VarM1349q.f43945C, 0L));
    }

    @Override // p000.be4
    /* JADX INFO: renamed from: d */
    public final long mo638d(long j) {
        return this.f1722i.f43945C.mo638d(nq5.m7695g(j, m637a()));
    }

    @Override // p000.be4
    /* JADX INFO: renamed from: g */
    public final boolean mo639g() {
        return this.f1722i.f43945C.mo5175j1().f23514v;
    }

    @Override // p000.be4
    /* JADX INFO: renamed from: i */
    public final void mo640i(float[] fArr) {
        this.f1722i.f43945C.mo640i(fArr);
    }

    @Override // p000.be4
    /* JADX INFO: renamed from: j */
    public final void mo641j(be4 be4Var, float[] fArr) {
        this.f1722i.f43945C.mo641j(be4Var, fArr);
    }

    @Override // p000.be4
    /* JADX INFO: renamed from: k */
    public final long mo642k() {
        zu4 zu4Var = this.f1722i;
        return (((long) zu4Var.f19043i) << 32) | (((long) zu4Var.f19044j) & 4294967295L);
    }

    @Override // p000.be4
    /* JADX INFO: renamed from: r */
    public final long mo643r(long j) {
        return this.f1722i.f43945C.mo643r(nq5.m7695g(j, m637a()));
    }

    @Override // p000.be4
    /* JADX INFO: renamed from: u */
    public final long mo644u(long j) {
        return nq5.m7695g(this.f1722i.f43945C.mo644u(j), m637a());
    }
}
