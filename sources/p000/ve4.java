package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ve4 implements md2 {

    /* JADX INFO: renamed from: i */
    public final a71 f36969i = new a71();

    /* JADX INFO: renamed from: j */
    public kd2 f36970j;

    @Override // p000.md2
    /* JADX INFO: renamed from: A */
    public final void mo176A(C0951zm c0951zm, o01 o01Var, float f, nd2 nd2Var, fc1 fc1Var, int i) {
        this.f36969i.mo176A(c0951zm, o01Var, f, nd2Var, fc1Var, i);
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: E */
    public final void mo177E(long j, float f, float f2, long j2, long j3, float f3, nd2 nd2Var) {
        this.f36969i.mo177E(j, f, f2, j2, j3, f3, nd2Var);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: G */
    public final float mo848G(long j) {
        return this.f36969i.mo848G(j);
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: G0 */
    public final void mo178G0(long j, long j2, long j3, float f, nd2 nd2Var, fc1 fc1Var, int i) {
        this.f36969i.mo178G0(j, j2, j3, f, nd2Var, fc1Var, i);
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: H */
    public final void mo179H(long j, long j2, long j3) {
        this.f36969i.mo179H(j, j2, j3);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: H0 */
    public final int mo849H0(float f) {
        return this.f36969i.mo849H0(f);
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: K0 */
    public final long mo7154K0() {
        return this.f36969i.mo7154K0();
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: O */
    public final void mo180O(long j, long j2, long j3, float f, int i) {
        this.f36969i.mo180O(j, j2, j3, f, i);
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: O0 */
    public final void mo181O0(o01 o01Var, long j, long j2, long j3, float f, nd2 nd2Var, fc1 fc1Var, int i) {
        this.f36969i.mo181O0(o01Var, j, j2, j3, f, nd2Var, fc1Var, i);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: P0 */
    public final long mo850P0(long j) {
        return this.f36969i.mo850P0(j);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: S0 */
    public final float mo851S0(long j) {
        return this.f36969i.mo851S0(j);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: U */
    public final long mo852U(float f) {
        return this.f36969i.mo852U(f);
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: X0 */
    public final void mo182X0(d78 d78Var, float f, long j, nd2 nd2Var) {
        this.f36969i.mo182X0(d78Var, f, j, nd2Var);
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: Y0 */
    public final void mo183Y0(o01 o01Var, long j, long j2, float f, nd2 nd2Var, fc1 fc1Var, int i) {
        this.f36969i.mo183Y0(o01Var, j, j2, f, nd2Var, fc1Var, i);
    }

    /* JADX INFO: renamed from: a */
    public final void m11009a() {
        a71 a71Var = this.f36969i;
        oa1 oa1Var = a71Var.f301j;
        x61 x61VarM7923v = a71Var.f301j.m7923v();
        j32 j32Var = this.f36970j;
        if (j32Var == null) {
            throw ov6.m8177e("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
        }
        nb5 nb5Var = (nb5) j32Var;
        nb5 nb5VarM11348K = nb5Var.f23501i.f23506n;
        if (nb5VarM11348K != null && (nb5VarM11348K.f23504l & 4) != 0) {
            while (true) {
                if (nb5VarM11348K != null) {
                    int i = nb5VarM11348K.f23503k;
                    if ((i & 2) == 0) {
                        if ((i & 4) != 0) {
                            break;
                        } else {
                            nb5VarM11348K = nb5VarM11348K.f23506n;
                        }
                    }
                }
                nb5VarM11348K = null;
                break;
            }
        } else {
            nb5VarM11348K = null;
            break;
        }
        if (nb5VarM11348K == null) {
            im5 im5VarM11352O = C0823w5.m11352O(j32Var, 4);
            if (im5VarM11352O.mo5175j1() == nb5Var.f23501i) {
                im5VarM11352O = im5VarM11352O.f14788D;
                im5VarM11352O.getClass();
            }
            im5VarM11352O.mo5193z1(x61VarM7923v, (dd3) oa1Var.f25077k);
            return;
        }
        kf5 kf5Var = null;
        while (nb5VarM11348K != null) {
            if (nb5VarM11348K instanceof kd2) {
                kd2 kd2Var = (kd2) nb5VarM11348K;
                dd3 dd3Var = (dd3) oa1Var.f25077k;
                im5 im5VarM11352O2 = C0823w5.m11352O(kd2Var, 4);
                long jM11778O = x11.m11778O(im5VarM11352O2.f19045k);
                te4 te4Var = im5VarM11352O2.f14787C;
                te4Var.getClass();
                we4.m11489a(te4Var).getSharedDrawScope().m11010c(x61VarM7923v, jM11778O, im5VarM11352O2, kd2Var, dd3Var);
            } else if ((nb5VarM11348K.f23503k & 4) != 0 && (nb5VarM11348K instanceof k32)) {
                int i2 = 0;
                for (nb5 nb5Var2 = ((k32) nb5VarM11348K).f17225x; nb5Var2 != null; nb5Var2 = nb5Var2.f23506n) {
                    if ((nb5Var2.f23503k & 4) != 0) {
                        i2++;
                        if (i2 == 1) {
                            nb5VarM11348K = nb5Var2;
                        } else {
                            if (kf5Var == null) {
                                kf5Var = new kf5(0, new nb5[16]);
                            }
                            if (nb5VarM11348K != null) {
                                kf5Var.m6248b(nb5VarM11348K);
                                nb5VarM11348K = null;
                            }
                            kf5Var.m6248b(nb5Var2);
                        }
                    }
                }
                if (i2 != 1) {
                }
            }
            nb5VarM11348K = C0823w5.m11348K(kf5Var);
        }
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: b */
    public final float mo184b() {
        return this.f36969i.mo184b();
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: b0 */
    public final float mo854b0(int i) {
        return this.f36969i.mo854b0(i);
    }

    /* JADX INFO: renamed from: c */
    public final void m11010c(x61 x61Var, long j, im5 im5Var, kd2 kd2Var, dd3 dd3Var) {
        kd2 kd2Var2 = this.f36970j;
        this.f36970j = kd2Var;
        ce4 ce4Var = im5Var.f14787C.f33822H;
        oa1 oa1Var = this.f36969i.f301j;
        e42 e42VarM7927z = oa1Var.m7927z();
        ce4 ce4VarM7886B = oa1Var.m7886B();
        x61 x61VarM7923v = oa1Var.m7923v();
        long jM7889E = oa1Var.m7889E();
        dd3 dd3Var2 = (dd3) oa1Var.f25077k;
        oa1Var.m7905W(im5Var);
        oa1Var.m7906X(ce4Var);
        oa1Var.m7904V(x61Var);
        oa1Var.m7907Y(j);
        oa1Var.f25077k = dd3Var;
        x61Var.mo9341i();
        try {
            kd2Var.mo591E0(this);
            x61Var.mo9349q();
            oa1Var.m7905W(e42VarM7927z);
            oa1Var.m7906X(ce4VarM7886B);
            oa1Var.m7904V(x61VarM7923v);
            oa1Var.m7907Y(jM7889E);
            oa1Var.f25077k = dd3Var2;
            this.f36970j = kd2Var2;
        } catch (Throwable th) {
            x61Var.mo9349q();
            oa1Var.m7905W(e42VarM7927z);
            oa1Var.m7906X(ce4VarM7886B);
            oa1Var.m7904V(x61VarM7923v);
            oa1Var.m7907Y(jM7889E);
            oa1Var.f25077k = dd3Var2;
            throw th;
        }
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: e0 */
    public final float mo858e0(float f) {
        return f / this.f36969i.mo184b();
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: g0 */
    public final void mo187g0(C0765ul c0765ul, long j, long j2, long j3, long j4, float f, fc1 fc1Var, int i) {
        this.f36969i.mo187g0(c0765ul, j, j2, j3, j4, f, fc1Var, i);
    }

    @Override // p000.md2
    public final ce4 getLayoutDirection() {
        return this.f36969i.f300i.f42958b;
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: h */
    public final long mo7155h() {
        return this.f36969i.mo7155h();
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: k0 */
    public final float mo188k0() {
        return this.f36969i.mo188k0();
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: l0 */
    public final void mo189l0(long j, long j2, long j3, long j4, nd2 nd2Var, float f, int i) {
        this.f36969i.mo189l0(j, j2, j3, j4, nd2Var, f, i);
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: o */
    public final void mo190o(C0951zm c0951zm, long j, float f, nd2 nd2Var, int i) {
        this.f36969i.mo190o(c0951zm, j, f, nd2Var, i);
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: p */
    public final void mo191p(long j, float f, long j2, float f2, nd2 nd2Var) {
        this.f36969i.mo191p(j, f, j2, f2, nd2Var);
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: q0 */
    public final void mo192q0(o01 o01Var, long j, long j2, float f, float f2) {
        this.f36969i.mo192q0(o01Var, j, j2, f, f2);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: r0 */
    public final float mo859r0(float f) {
        return this.f36969i.mo184b() * f;
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: u0 */
    public final void mo193u0(C0765ul c0765ul, long j, float f, fc1 fc1Var, int i) {
        this.f36969i.mo193u0(c0765ul, j, f, fc1Var, i);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: v */
    public final long mo860v(float f) {
        return this.f36969i.mo860v(f);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: w */
    public final long mo861w(long j) {
        return this.f36969i.mo861w(j);
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: x */
    public final void mo7156x(long j, y73 y73Var, dd3 dd3Var) {
        dd3Var.m2339f(this, getLayoutDirection(), j, new kf3(this, this.f36970j, y73Var, (byte) 8));
    }

    @Override // p000.md2
    /* JADX INFO: renamed from: y0 */
    public final oa1 mo194y0() {
        return this.f36969i.f301j;
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: z0 */
    public final int mo862z0(long j) {
        return this.f36969i.mo862z0(j);
    }
}
