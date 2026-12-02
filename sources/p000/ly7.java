package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ly7 extends k32 implements jj1, ip5 {

    /* JADX INFO: renamed from: A */
    public boolean f20571A;

    /* JADX INFO: renamed from: B */
    public qw2 f20572B;

    /* JADX INFO: renamed from: C */
    public ee5 f20573C;

    /* JADX INFO: renamed from: D */
    public k01 f20574D;

    /* JADX INFO: renamed from: E */
    public boolean f20575E;

    /* JADX INFO: renamed from: F */
    public C0098cl f20576F;

    /* JADX INFO: renamed from: G */
    public ty7 f20577G;

    /* JADX INFO: renamed from: H */
    public j32 f20578H;

    /* JADX INFO: renamed from: I */
    public C0137dl f20579I;

    /* JADX INFO: renamed from: J */
    public C0098cl f20580J;

    /* JADX INFO: renamed from: K */
    public boolean f20581K;

    /* JADX INFO: renamed from: y */
    public uy7 f20582y;

    /* JADX INFO: renamed from: z */
    public bv5 f20583z;

    @Override // p000.ip5
    /* JADX INFO: renamed from: B0 */
    public final void mo3222B0() {
        C0137dl c0137dl = (C0137dl) z14.m12822v(this, wv5.f39343a);
        if (z14.m12812k(c0137dl, this.f20579I)) {
            return;
        }
        this.f20579I = c0137dl;
        this.f20580J = null;
        j32 j32Var = this.f20578H;
        if (j32Var != null) {
            m5994o1(j32Var);
        }
        this.f20578H = null;
        m7023q1();
        ty7 ty7Var = this.f20577G;
        if (ty7Var != null) {
            uy7 uy7Var = this.f20582y;
            bv5 bv5Var = this.f20583z;
            C0098cl c0098cl = this.f20575E ? this.f20580J : this.f20576F;
            ty7Var.m10584I1(c0098cl, this.f20574D, this.f20572B, this.f20573C, bv5Var, uy7Var, this.f20571A, this.f20581K);
        }
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: c1 */
    public final boolean mo558c1() {
        return false;
    }

    @Override // p000.j32
    /* JADX INFO: renamed from: d0 */
    public final void mo5499d0() {
        boolean zM7024r1 = m7024r1();
        if (this.f20581K != zM7024r1) {
            this.f20581K = zM7024r1;
            uy7 uy7Var = this.f20582y;
            bv5 bv5Var = this.f20583z;
            boolean z = this.f20575E;
            C0098cl c0098cl = z ? this.f20580J : this.f20576F;
            m7025s1(c0098cl, this.f20574D, this.f20572B, this.f20573C, bv5Var, uy7Var, z, this.f20571A);
        }
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        this.f20581K = m7024r1();
        m7023q1();
        if (this.f20577G == null) {
            uy7 uy7Var = this.f20582y;
            C0098cl c0098cl = this.f20575E ? this.f20580J : this.f20576F;
            ty7 ty7Var = new ty7(c0098cl, this.f20574D, this.f20572B, this.f20573C, this.f20583z, uy7Var, this.f20571A, this.f20581K);
            m5993n1(ty7Var);
            this.f20577G = ty7Var;
        }
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        j32 j32Var = this.f20578H;
        if (j32Var != null) {
            m5994o1(j32Var);
        }
    }

    /* JADX INFO: renamed from: q1 */
    public final void m7023q1() {
        j32 j32Var = this.f20578H;
        if (j32Var != null) {
            if (((nb5) j32Var).f23501i.f23514v) {
                return;
            }
            m5993n1(j32Var);
            return;
        }
        if (this.f20575E) {
            bz4.m1402p(this, new mw7(this, (byte) 1));
        }
        C0098cl c0098cl = this.f20575E ? this.f20580J : this.f20576F;
        if (c0098cl != null) {
            k32 k32Var = c0098cl.f4595i;
            if (k32Var.f23501i.f23514v) {
                return;
            }
            m5993n1(k32Var);
            this.f20578H = k32Var;
        }
    }

    /* JADX INFO: renamed from: r1 */
    public final boolean m7024r1() {
        return (this.f23514v ? C0823w5.m11355R(this).f33822H : ce4.f4130i) != ce4.f4131j || this.f20583z == bv5.f3294i;
    }

    /* JADX INFO: renamed from: s1 */
    public final void m7025s1(C0098cl c0098cl, k01 k01Var, qw2 qw2Var, ee5 ee5Var, bv5 bv5Var, uy7 uy7Var, boolean z, boolean z2) {
        boolean z3;
        this.f20582y = uy7Var;
        this.f20583z = bv5Var;
        boolean z4 = true;
        if (this.f20575E != z) {
            this.f20575E = z;
            z3 = true;
        } else {
            z3 = false;
        }
        if (z14.m12812k(this.f20576F, c0098cl)) {
            z4 = false;
        } else {
            this.f20576F = c0098cl;
        }
        if (z3 || (z4 && !z)) {
            j32 j32Var = this.f20578H;
            if (j32Var != null) {
                m5994o1(j32Var);
            }
            this.f20578H = null;
            m7023q1();
        }
        this.f20571A = z2;
        this.f20572B = qw2Var;
        this.f20573C = ee5Var;
        this.f20574D = k01Var;
        boolean zM7024r1 = m7024r1();
        this.f20581K = zM7024r1;
        ty7 ty7Var = this.f20577G;
        if (ty7Var != null) {
            ty7Var.m10584I1(this.f20575E ? this.f20580J : this.f20576F, k01Var, qw2Var, ee5Var, bv5Var, uy7Var, z2, zM7024r1);
        }
    }
}
