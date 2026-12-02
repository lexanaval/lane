package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x05 extends nb5 implements ke4, kd2, bz2 {

    /* JADX INFO: renamed from: D */
    public xf8 f39505D;

    /* JADX INFO: renamed from: E */
    public dd3 f39506E;

    /* JADX INFO: renamed from: F */
    public final ky5 f39507F;

    /* JADX INFO: renamed from: I */
    public final q42 f39510I;

    /* JADX INFO: renamed from: w */
    public int f39511w;

    /* JADX INFO: renamed from: z */
    public float f39514z;

    /* JADX INFO: renamed from: x */
    public short f39512x = 1800;

    /* JADX INFO: renamed from: y */
    public short f39513y = 1800;

    /* JADX INFO: renamed from: A */
    public final hy5 f39502A = new hy5(0);

    /* JADX INFO: renamed from: B */
    public final hy5 f39503B = new hy5(0);

    /* JADX INFO: renamed from: C */
    public final ky5 f39504C = i15.m4847q(Boolean.FALSE);

    /* JADX INFO: renamed from: G */
    public final ky5 f39508G = i15.m4847q(new t05());

    /* JADX INFO: renamed from: H */
    public final C0585pr f39509H = l14.m6454a(0.0f);

    public x05(int i, pv0 pv0Var, float f) {
        this.f39511w = i;
        this.f39514z = f;
        this.f39507F = i15.m4847q(pv0Var);
        this.f39510I = ae8.m271b(new nt3(pv0Var, this, (byte) 28));
    }

    @Override // p000.kd2
    /* JADX INFO: renamed from: E0 */
    public final void mo591E0(ve4 ve4Var) {
        float fM4727h;
        float fFloatValue;
        int iM4727h;
        long j;
        a71 a71Var = ve4Var.f36969i;
        int iM3990b = gb2.m3990b(this.f39514z, 0.0f);
        hy5 hy5Var = this.f39503B;
        C0585pr c0585pr = this.f39509H;
        hy5 hy5Var2 = this.f39502A;
        if (iM3990b > 0) {
            int iOrdinal = ve4Var.getLayoutDirection().ordinal();
            if (iOrdinal == 0) {
                fM4727h = ((Number) c0585pr.m8478e()).floatValue();
            } else if (iOrdinal != 1) {
                fr2.m3615n();
                return;
            } else {
                fFloatValue = (-((Number) c0585pr.m8478e()).floatValue()) + (hy5Var2.m4727h() << 1) + m11751n1();
                iM4727h = hy5Var.m4727h();
                fM4727h = fFloatValue - iM4727h;
            }
        } else {
            int iOrdinal2 = ve4Var.getLayoutDirection().ordinal();
            if (iOrdinal2 == 0) {
                fM4727h = (-((Number) c0585pr.m8478e()).floatValue()) + hy5Var2.m4727h() + m11751n1();
            } else if (iOrdinal2 != 1) {
                fr2.m3615n();
                return;
            } else {
                fFloatValue = ((Number) c0585pr.m8478e()).floatValue() + hy5Var2.m4727h();
                iM4727h = hy5Var.m4727h();
                fM4727h = fFloatValue - iM4727h;
            }
        }
        boolean z = fM4727h < ((float) hy5Var2.m4727h());
        boolean z2 = ((float) hy5Var.m4727h()) + fM4727h > ((float) (m11751n1() + hy5Var2.m4727h()));
        float fM11751n1 = m11751n1() + hy5Var2.m4727h();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (a71Var.mo7155h() & 4294967295L));
        dd3 dd3Var = this.f39506E;
        if (dd3Var != null) {
            j = 4294967295L;
            ve4Var.mo7156x((((long) hy5Var2.m4727h()) << 32) | (((long) j15.m5435C(fIntBitsToFloat)) & 4294967295L), new v05(ve4Var, (byte) 0), dd3Var);
        } else {
            j = 4294967295L;
        }
        float fM4727h2 = hy5Var.m4727h();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (a71Var.mo7155h() & j));
        oa1 oa1Var = a71Var.f301j;
        long jM7889E = oa1Var.m7889E();
        oa1Var.m7923v().mo9341i();
        try {
            ((ct7) oa1Var.f25076j).m2114d(0.0f, 0.0f, fM4727h2, fIntBitsToFloat2, 1);
            float f = -fM4727h;
            ((ct7) a71Var.f301j.f25076j).m2131x(f, 0.0f);
            try {
                dd3 dd3Var2 = this.f39506E;
                if (dd3Var2 != null) {
                    if (z) {
                        b04.m781s(ve4Var, dd3Var2);
                    }
                    if (z2) {
                        ((ct7) a71Var.f301j.f25076j).m2131x(fM11751n1, 0.0f);
                        try {
                            b04.m781s(ve4Var, dd3Var2);
                            ((ct7) a71Var.f301j.f25076j).m2131x(-fM11751n1, -0.0f);
                        } catch (Throwable th) {
                            ((ct7) a71Var.f301j.f25076j).m2131x(-fM11751n1, -0.0f);
                            throw th;
                        }
                    }
                } else {
                    if (z) {
                        ve4Var.m11009a();
                    }
                    if (z2) {
                        ((ct7) a71Var.f301j.f25076j).m2131x(fM11751n1, 0.0f);
                        try {
                            ve4Var.m11009a();
                            ((ct7) a71Var.f301j.f25076j).m2131x(-fM11751n1, -0.0f);
                        } catch (Throwable th2) {
                            ((ct7) a71Var.f301j.f25076j).m2131x(-fM11751n1, -0.0f);
                            throw th2;
                        }
                    }
                }
                ((ct7) a71Var.f301j.f25076j).m2131x(-f, -0.0f);
                ov6.m8194v(oa1Var, jM7889E);
            } catch (Throwable th3) {
                ((ct7) a71Var.f301j.f25076j).m2131x(-f, -0.0f);
                throw th3;
            }
        } catch (Throwable th4) {
            ov6.m8194v(oa1Var, jM7889E);
            throw th4;
        }
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: I0 */
    public final int mo4326I0(xu4 xu4Var, o15 o15Var, int i) {
        return 0;
    }

    @Override // p000.bz2
    /* JADX INFO: renamed from: P */
    public final void mo1384P(uz2 uz2Var) {
        this.f39504C.setValue(Boolean.valueOf(uz2Var.m10835a()));
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        l36 l36VarMo30s = o15Var.mo30s(nl1.m7596a(j, 0, Integer.MAX_VALUE, 0, 0, 13));
        int iM8077g = ol1.m8077g(l36VarMo30s.f19043i, j);
        hy5 hy5Var = this.f39503B;
        hy5Var.m4728i(iM8077g);
        this.f39502A.m4728i(l36VarMo30s.f19043i);
        return u15Var.mo7507T(hy5Var.m4727h(), l36VarMo30s.f19044j, xn2.f40641i, new C0077c0(l36VarMo30s, (byte) 13));
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        dd3 dd3Var = this.f39506E;
        ad3 ad3VarM11353P = C0823w5.m11353P(this);
        if (dd3Var != null) {
            ad3VarM11353P.mo242a(dd3Var);
        }
        this.f39506E = ad3VarM11353P.mo244c();
        m11752o1();
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        xf8 xf8Var = this.f39505D;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f39505D = null;
        dd3 dd3Var = this.f39506E;
        if (dd3Var != null) {
            C0823w5.m11353P(this).mo242a(dd3Var);
            this.f39506E = null;
        }
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: j */
    public final int mo4327j(xu4 xu4Var, o15 o15Var, int i) {
        return o15Var.mo29q(i);
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: m0 */
    public final int mo4328m0(xu4 xu4Var, o15 o15Var, int i) {
        return o15Var.mo27a(Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: n1 */
    public final int m11751n1() {
        return ((Number) this.f39510I.getValue()).intValue();
    }

    /* JADX INFO: renamed from: o1 */
    public final void m11752o1() {
        xf8 xf8Var = this.f39505D;
        nn1 nn1Var = null;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        if (this.f23514v) {
            this.f39505D = e65.m2776G(m7465b1(), null, null, new C0092cf(xf8Var, this, nn1Var, (byte) 11), 3);
        }
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: x0 */
    public final int mo4329x0(xu4 xu4Var, o15 o15Var, int i) {
        return o15Var.mo26S(Integer.MAX_VALUE);
    }
}
