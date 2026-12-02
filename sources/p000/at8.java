package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class at8 extends k32 implements ke4, kd2, jj1, sb3, f38 {

    /* JADX INFO: renamed from: A */
    public uw8 f1646A;

    /* JADX INFO: renamed from: B */
    public p79 f1647B;

    /* JADX INFO: renamed from: C */
    public pv8 f1648C;

    /* JADX INFO: renamed from: D */
    public te8 f1649D;

    /* JADX INFO: renamed from: E */
    public boolean f1650E;

    /* JADX INFO: renamed from: F */
    public jy7 f1651F;

    /* JADX INFO: renamed from: G */
    public bv5 f1652G;

    /* JADX INFO: renamed from: H */
    public f09 f1653H;

    /* JADX INFO: renamed from: I */
    public x46 f1654I;

    /* JADX INFO: renamed from: J */
    public hu1 f1655J;

    /* JADX INFO: renamed from: K */
    public xf8 f1656K;

    /* JADX INFO: renamed from: L */
    public dx8 f1657L;

    /* JADX INFO: renamed from: M */
    public uj7 f1658M = new uj7(-1.0f, -1.0f, -1.0f, -1.0f);

    /* JADX INFO: renamed from: N */
    public int f1659N;

    /* JADX INFO: renamed from: O */
    public int f1660O;

    /* JADX INFO: renamed from: P */
    public final ku8 f1661P;

    /* JADX INFO: renamed from: Q */
    public final ls8 f1662Q;

    /* JADX INFO: renamed from: y */
    public boolean f1663y;

    /* JADX INFO: renamed from: z */
    public boolean f1664z;

    public at8(boolean z, boolean z2, boolean z3, uw8 uw8Var, p79 p79Var, pv8 pv8Var, te8 te8Var, boolean z4, jy7 jy7Var, bv5 bv5Var, f09 f09Var, x46 x46Var) {
        this.f1663y = z;
        this.f1664z = z2;
        this.f1646A = uw8Var;
        this.f1647B = p79Var;
        this.f1648C = pv8Var;
        this.f1649D = te8Var;
        this.f1650E = z4;
        this.f1651F = jy7Var;
        this.f1652G = bv5Var;
        this.f1653H = f09Var;
        this.f1654I = x46Var;
        byte b = 1;
        ku8 mu8Var = mv4.m7335a() ? new mu8(p79Var, pv8Var, uw8Var, z || z2 || z3) : new C0252gq();
        m5993n1(mu8Var);
        this.f1661P = mu8Var;
        ls8 ls8Var = new ls8(this.f1653H, new C0434lo(this, null, (byte) 5), new C0548or(this, null, (byte) 2), new es8(this, b));
        m5993n1(ls8Var);
        this.f1662Q = ls8Var;
    }

    @Override // p000.kd2
    /* JADX INFO: renamed from: E0 */
    public final void mo591E0(ve4 ve4Var) throws Throwable {
        int iM2614g;
        int iM2613f;
        ve4Var.m11009a();
        vs8 vs8VarM8327d = this.f1647B.m8327d();
        sw8 sw8VarM10814c = this.f1646A.m10814c();
        if (sw8VarM10814c == null) {
            return;
        }
        ox5 ox5Var = vs8VarM8327d.f37530n;
        ox5 ox5Var2 = vs8VarM8327d.f37530n;
        long j = vs8VarM8327d.f37528l;
        if (ox5Var != null) {
            boolean z = ((gw8) ox5Var.f26456i).f11886a;
            long j2 = ((dx8) ox5Var.f26457j).f6870a;
            if (!dx8.m2611d(j2)) {
                C0951zm c0951zmM9958k = sw8VarM10814c.m9958k(dx8.m2614g(j2), dx8.m2613f(j2));
                lx8 lx8Var = sw8VarM10814c.f32982a.f31252b;
                if (z) {
                    o01 o01VarM7013b = lx8Var.m7013b();
                    if (o01VarM7013b != null) {
                        md2.m7153t(ve4Var, c0951zmM9958k, o01VarM7013b, 0.2f, null, null, 0, 56);
                    } else {
                        long jM7014c = lx8Var.m7014c();
                        if (jM7014c == 16) {
                            jM7014c = bc1.f2448b;
                        }
                        md2.m7147Z0(ve4Var, c0951zmM9958k, bc1.m1005c(bc1.m1006d(jM7014c) * 0.2f, jM7014c), 0.0f, null, 60);
                    }
                } else {
                    md2.m7147Z0(ve4Var, c0951zmM9958k, ((fx8) z14.m12822v(this, gx8.f11915a)).f10203b, 0.0f, null, 60);
                }
            }
        }
        if (dx8.m2611d(j)) {
            lq4.m6958s(ve4Var.mo194y0().m7923v(), sw8VarM10814c);
            if (ox5Var2 == null) {
                te8 te8Var = this.f1649D;
                boolean zM592q1 = m592q1();
                hu1 hu1Var = this.f1655J;
                pv8 pv8Var = this.f1648C;
                float fM4324h = hu1Var != null ? hu1Var.f13324c.m4324h() : 0.0f;
                if (fM4324h != 0.0f && zM592q1) {
                    uj7 uj7VarM8546k = pv8Var.m8546k();
                    float f = uj7VarM8546k.f35801c;
                    float f2 = uj7VarM8546k.f35799a;
                    float f3 = f - f2;
                    md2.m7148a1(ve4Var, te8Var, (((long) Float.floatToRawIntBits((f3 / 2.0f) + f2)) << 32) | (((long) Float.floatToRawIntBits(uj7VarM8546k.f35800b)) & 4294967295L), uj7VarM8546k.m10729c(), f3, fM4324h, 432);
                }
            }
        } else {
            if (ox5Var2 == null && (iM2614g = dx8.m2614g(j)) != (iM2613f = dx8.m2613f(j))) {
                md2.m7147Z0(ve4Var, sw8VarM10814c.m9958k(iM2614g, iM2613f), ((fx8) z14.m12822v(this, gx8.f11915a)).f10203b, 0.0f, null, 60);
            }
            lq4.m6958s(ve4Var.mo194y0().m7923v(), sw8VarM10814c);
        }
        this.f1661P.mo591E0(ve4Var);
    }

    @Override // p000.f38
    /* JADX INFO: renamed from: T0 */
    public final void mo519T0(o38 o38Var) {
        this.f1661P.mo519T0(o38Var);
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(final u15 u15Var, o15 o15Var, long j) {
        bv5 bv5Var = this.f1652G;
        bv5 bv5Var2 = bv5.f3294i;
        xn2 xn2Var = xn2.f40641i;
        if (bv5Var == bv5Var2) {
            final l36 l36VarMo30s = o15Var.mo30s(nl1.m7596a(j, 0, 0, 0, Integer.MAX_VALUE, 7));
            final int iMin = Math.min(l36VarMo30s.f19044j, nl1.m7602g(j));
            final byte b = 1;
            return u15Var.mo7507T(l36VarMo30s.f19043i, iMin, xn2Var, new y73(this) { // from class: ys8

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ at8 f42310j;

                {
                    this.f42310j = this;
                }

                @Override // p000.y73
                /* JADX INFO: renamed from: c */
                public final Object mo37c(Object obj) {
                    byte b2 = b;
                    dc9 dc9Var = dc9.f5870a;
                    u15 u15Var2 = u15Var;
                    l36 l36Var = l36VarMo30s;
                    switch (b2) {
                        case 0:
                            k36 k36Var = (k36) obj;
                            int i = l36Var.f19043i;
                            at8 at8Var = this.f42310j;
                            at8Var.m594s1(k36Var, iMin, i, at8Var.f1647B.m8327d().f37528l, u15Var2.getLayoutDirection());
                            k36.m5998j(k36Var, l36Var, -at8Var.f1651F.f17010a.m4727h(), 0);
                            break;
                        default:
                            k36 k36Var2 = (k36) obj;
                            int i2 = l36Var.f19044j;
                            at8 at8Var2 = this.f42310j;
                            at8Var2.m594s1(k36Var2, iMin, i2, at8Var2.f1647B.m8327d().f37528l, u15Var2.getLayoutDirection());
                            k36.m5998j(k36Var2, l36Var, 0, -at8Var2.f1651F.f17010a.m4727h());
                            break;
                    }
                    return dc9Var;
                }
            });
        }
        final l36 l36VarMo30s2 = o15Var.mo30s(nl1.m7596a(j, 0, Integer.MAX_VALUE, 0, 0, 13));
        final int iMin2 = Math.min(l36VarMo30s2.f19043i, nl1.m7603h(j));
        final byte b2 = 0;
        return u15Var.mo7507T(iMin2, l36VarMo30s2.f19044j, xn2Var, new y73(this) { // from class: ys8

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ at8 f42310j;

            {
                this.f42310j = this;
            }

            @Override // p000.y73
            /* JADX INFO: renamed from: c */
            public final Object mo37c(Object obj) {
                byte b3 = b2;
                dc9 dc9Var = dc9.f5870a;
                u15 u15Var2 = u15Var;
                l36 l36Var = l36VarMo30s2;
                switch (b3) {
                    case 0:
                        k36 k36Var = (k36) obj;
                        int i = l36Var.f19043i;
                        at8 at8Var = this.f42310j;
                        at8Var.m594s1(k36Var, iMin2, i, at8Var.f1647B.m8327d().f37528l, u15Var2.getLayoutDirection());
                        k36.m5998j(k36Var, l36Var, -at8Var.f1651F.f17010a.m4727h(), 0);
                        break;
                    default:
                        k36 k36Var2 = (k36) obj;
                        int i2 = l36Var.f19044j;
                        at8 at8Var2 = this.f42310j;
                        at8Var2.m594s1(k36Var2, iMin2, i2, at8Var2.f1647B.m8327d().f37528l, u15Var2.getLayoutDirection());
                        k36.m5998j(k36Var2, l36Var, 0, -at8Var2.f1651F.f17010a.m4727h());
                        break;
                }
                return dc9Var;
            }
        });
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        pv8 pv8Var = this.f1648C;
        boolean z = this.f1663y;
        pv8Var.f27972h = z;
        if (z && m592q1()) {
            m593r1();
        }
    }

    @Override // p000.sb3
    /* JADX INFO: renamed from: p0 */
    public final void mo581p0(im5 im5Var) {
        this.f1646A.f36232d.setValue(im5Var);
        this.f1661P.mo6398p0(im5Var);
    }

    /* JADX INFO: renamed from: q1 */
    public final boolean m592q1() {
        if (!this.f1650E) {
            return false;
        }
        if (!this.f1663y && !this.f1664z) {
            return false;
        }
        te8 te8Var = this.f1649D;
        return te8Var == null || te8Var.f33868a != 16;
    }

    /* JADX INFO: renamed from: r1 */
    public final void m593r1() {
        if (this.f1655J == null) {
            this.f1655J = new hu1(((Boolean) z14.m12822v(this, oj1.f25542y)).booleanValue());
            x11.m11768C(this);
        }
        this.f1656K = e65.m2776G(m7465b1(), null, null, new w05(this, null, (byte) 25), 3);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e5  */
    /* JADX INFO: renamed from: s1 */
    public final void m594s1(k36 k36Var, int i, int i2, long j, ce4 ce4Var) {
        int i3;
        sw8 sw8VarM10814c;
        float f;
        float f2;
        this.f1651F.f17011b.m4728i(i);
        this.f1651F.m5900f(i2 - i);
        dx8 dx8Var = this.f1657L;
        if (dx8Var != null) {
            int i4 = dx8.f6869c;
            int i5 = (int) (j & 4294967295L);
            long j2 = dx8Var.f6870a;
            if (i5 == ((int) (j2 & 4294967295L))) {
                i3 = (int) (j >> 32);
                if (i3 == ((int) (j2 >> 32)) && i2 == this.f1659N && i == this.f1660O) {
                    i3 = -1;
                }
            } else {
                int i6 = dx8.f6869c;
                i3 = (int) (4294967295L & j);
            }
        } else {
            int i7 = dx8.f6869c;
            i3 = (int) (4294967295L & j);
        }
        if (i3 < 0 || !m592q1() || (sw8VarM10814c = this.f1646A.m10814c()) == null) {
            return;
        }
        uj7 uj7VarM9950c = sw8VarM10814c.m9950c(nv4.m7753l(i3, new s04(0, sw8VarM10814c.f32982a.f31251a.f32825j.length(), 1)));
        boolean z = ce4Var == ce4.f4131j;
        int iMo849H0 = k36Var.mo849H0(2.0f);
        float f3 = z ? i2 - uj7VarM9950c.f35801c : uj7VarM9950c.f35799a;
        float f4 = iMo849H0 + f3;
        float f5 = i2;
        if (f4 > f5) {
            f4 = f5;
        }
        uj7 uj7VarM10727b = uj7.m10727b(uj7VarM9950c, f3, f4, 10);
        float f6 = uj7VarM10727b.f35800b;
        float f7 = uj7VarM10727b.f35799a;
        uj7 uj7Var = this.f1658M;
        boolean z2 = (f7 == uj7Var.f35799a && f6 == uj7Var.f35800b && i2 == this.f1659N) ? false : true;
        if (z2 || i != this.f1660O) {
            if (this.f1652G == bv5.f3294i) {
                f = uj7VarM10727b.f35802d;
            } else {
                f = uj7VarM10727b.f35801c;
                f6 = f7;
            }
            int iM4727h = this.f1651F.f17010a.m4727h();
            float f8 = iM4727h + i;
            if (f <= f8) {
                float f9 = iM4727h;
                if (f6 < f9) {
                    float f10 = f - f6;
                    float f11 = i;
                    if (f10 > f11) {
                        f2 = f - f8;
                    } else if (f10 <= f11) {
                        f2 = f6 - f9;
                    } else {
                        f2 = 0.0f;
                    }
                } else {
                    f2 = 0.0f;
                }
            } else {
                f2 = f - f8;
            }
            this.f1657L = new dx8(j);
            this.f1658M = uj7VarM10727b;
            this.f1660O = i;
            this.f1659N = i2;
            e65.m2776G(m7465b1(), null, cp1.f4897l, new zs8(f2, this, z2, j, uj7VarM9950c, null), 1);
        }
    }
}
