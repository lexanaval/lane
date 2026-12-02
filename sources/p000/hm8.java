package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hm8 extends k32 implements ke4, kd2, m89, jj1, ip5, ij1 {

    /* JADX INFO: renamed from: A */
    public final ao7 f13019A;

    /* JADX INFO: renamed from: B */
    public im8 f13020B;

    /* JADX INFO: renamed from: C */
    public im8 f13021C;

    /* JADX INFO: renamed from: D */
    public dd3 f13022D;

    /* JADX INFO: renamed from: E */
    public mw7 f13023E;

    /* JADX INFO: renamed from: F */
    public final dc1 f13024F;

    /* JADX INFO: renamed from: G */
    public if5 f13025G;

    /* JADX INFO: renamed from: H */
    public ee5 f13026H;

    /* JADX INFO: renamed from: I */
    public j17 f13027I;

    /* JADX INFO: renamed from: J */
    public long f13028J;

    /* JADX INFO: renamed from: K */
    public ce4 f13029K;

    /* JADX INFO: renamed from: L */
    public k78 f13030L;

    /* JADX INFO: renamed from: M */
    public cr4 f13031M;

    /* JADX INFO: renamed from: N */
    public f78[] f13032N;

    /* JADX INFO: renamed from: O */
    public az3[] f13033O;

    /* JADX INFO: renamed from: P */
    public f78[] f13034P;

    /* JADX INFO: renamed from: Q */
    public me2[] f13035Q;

    /* JADX INFO: renamed from: R */
    public xf8 f13036R;

    /* JADX INFO: renamed from: y */
    public em8 f13037y;

    /* JADX INFO: renamed from: z */
    public zl8 f13038z;

    public hm8(if5 if5Var, zl8 zl8Var) {
        this.f13038z = zl8Var;
        ao7 ao7Var = new ao7();
        ao7Var.f1410i = 1.0f;
        this.f13019A = ao7Var;
        this.f13020B = new im8();
        this.f13024F = new dc1();
        this.f13025G = if5Var == null ? new if5(null) : if5Var;
        this.f13028J = 9205357640488583168L;
    }

    /* JADX INFO: renamed from: s1 */
    public static im8 m4621s1(hm8 hm8Var, int i) {
        im8 im8Var = hm8Var.f13020B;
        ao7 ao7Var = hm8Var.f13019A;
        if ((ao7Var.m522c() & i) == 0) {
            return im8Var;
        }
        im8 im8Var2 = new im8();
        ao7Var.m523d(i, im8Var2);
        return im8Var2;
    }

    @Override // p000.ip5
    /* JADX INFO: renamed from: B0 */
    public final void mo3222B0() {
        m4624t1(false);
    }

    @Override // p000.kd2
    /* JADX INFO: renamed from: E0 */
    public final void mo591E0(ve4 ve4Var) {
        o01 o01Var;
        o01 o01Var2;
        o01 o01Var3;
        float f;
        boolean z;
        nk3 nk3Var;
        long j;
        cr4 cr4VarMo6028a;
        cr4 cr4Var;
        float f2;
        Object obj;
        az3[] az3VarArr;
        dc1 dc1Var;
        y73 c0643ra;
        y73 sr0Var;
        Object obj2;
        me2[] me2VarArr;
        a71 a71Var = ve4Var.f36969i;
        nk3 nk3Var2 = e65.f7205r;
        im8 im8VarM4621s1 = m4621s1(this, 2);
        long j2 = bc1.f2455i;
        long j3 = im8VarM4621s1.m5213t((byte) 34) ? im8VarM4621s1.f14870z : j2;
        if (im8VarM4621s1.m5214u(51)) {
            o01Var = im8VarM4621s1.f14821A;
            o01Var.getClass();
        } else {
            o01Var = null;
        }
        if (im8VarM4621s1.m5213t((byte) 36)) {
            j2 = im8VarM4621s1.f14822B;
        }
        long j4 = j2;
        if (im8VarM4621s1.m5214u(52)) {
            o01 o01Var4 = im8VarM4621s1.f14823C;
            o01Var4.getClass();
            o01Var2 = o01Var4;
        } else {
            o01Var2 = null;
        }
        long j5 = bc1.f2448b;
        if (im8VarM4621s1.m5213t((byte) 35)) {
            j5 = im8VarM4621s1.f14868x;
        }
        long j6 = j5;
        if (im8VarM4621s1.m5214u(50)) {
            o01 o01Var5 = im8VarM4621s1.f14869y;
            o01Var5.getClass();
            o01Var3 = o01Var5;
        } else {
            o01Var3 = null;
        }
        float f3 = im8VarM4621s1.m5213t((byte) 8) ? im8VarM4621s1.f14855k : 0.0f;
        float f4 = f3 / 2.0f;
        k78 k78Var = im8VarM4621s1.f14824D;
        long j7 = j3;
        boolean z2 = f4 > 0.0f;
        boolean z3 = (j7 == 16 && o01Var == null) ? false : true;
        boolean z4 = (j4 == 16 && o01Var2 == null) ? false : true;
        if (!im8VarM4621s1.m5214u(55) || (obj2 = im8VarM4621s1.f14825E) == null) {
            f = f3;
            z = z3;
            nk3Var = nk3Var2;
            j = j4;
        } else {
            k78 k78Var2 = im8VarM4621s1.m5214u(53) ? im8VarM4621s1.f14824D : nk3Var2;
            f = f3;
            f78[] f78VarArr = this.f13034P;
            z = z3;
            me2[] me2VarArr2 = this.f13035Q;
            nk3Var = nk3Var2;
            boolean z5 = obj2 instanceof Object[];
            int length = z5 ? ((Object[]) obj2).length : 1;
            j = j4;
            if (f78VarArr == null || !z14.m12812k(this.f13030L, k78Var2)) {
                f78[] f78VarArr2 = new f78[length];
                for (int i = 0; i < length; i++) {
                    f78VarArr2[i] = null;
                }
                this.f13034P = f78VarArr2;
                me2[] me2VarArr3 = new me2[length];
                for (int i2 = 0; i2 < length; i2++) {
                    me2VarArr3[i2] = null;
                }
                this.f13035Q = me2VarArr3;
            } else if (f78VarArr.length != length) {
                this.f13034P = (f78[]) Arrays.copyOf(f78VarArr, length);
                if (me2VarArr2 != null) {
                    me2VarArr = (me2[]) Arrays.copyOf(me2VarArr2, length);
                } else {
                    me2VarArr = new me2[length];
                    for (int i3 = 0; i3 < length; i3++) {
                        me2VarArr[i3] = null;
                    }
                }
                this.f13035Q = me2VarArr;
            }
            if (z5) {
                Object[] objArr = (Object[]) obj2;
                int length2 = objArr.length;
                for (int i4 = 0; i4 < length2; i4++) {
                    Object obj3 = objArr[i4];
                    if (obj3 instanceof f78) {
                        m4622q1(ve4Var, i4, k78Var2, (f78) obj3);
                    }
                }
            } else if (obj2 instanceof f78) {
                m4622q1(ve4Var, 0, k78Var2, (f78) obj2);
            }
        }
        long jMo7155h = a71Var.mo7155h();
        if (ib8.m4952a(this.f13028J, jMo7155h) && this.f13029K == ve4Var.getLayoutDirection() && z14.m12812k(this.f13030L, k78Var)) {
            cr4VarMo6028a = this.f13031M;
            cr4VarMo6028a.getClass();
        } else {
            cr4VarMo6028a = k78Var.mo6028a(jMo7155h, ve4Var.getLayoutDirection(), ve4Var);
        }
        this.f13031M = cr4VarMo6028a;
        this.f13028J = jMo7155h;
        this.f13029K = ve4Var.getLayoutDirection();
        if (!z) {
            cr4Var = cr4VarMo6028a;
            f2 = 0.0f;
        } else if (o01Var != null) {
            qr4.m8913p(ve4Var, cr4VarMo6028a, o01Var, 0.0f, 60);
            f2 = 0.0f;
            cr4Var = cr4VarMo6028a;
        } else {
            cr4Var = cr4VarMo6028a;
            f2 = 0.0f;
            qr4.m8914q(ve4Var, cr4Var, j7, 0.0f, 60);
        }
        ve4Var.m11009a();
        if (z4) {
            if (o01Var2 != null) {
                qr4.m8913p(ve4Var, cr4Var, o01Var2, f2, 60);
            } else {
                qr4.m8914q(ve4Var, cr4Var, j, 0.0f, 60);
            }
        }
        if (z2) {
            o01 te8Var = o01Var3 == null ? new te8(j6) : o01Var3;
            fm8 fm8Var = new fm8(f);
            mw7 mw7Var = this.f13023E;
            if (mw7Var == null) {
                mw7Var = new mw7(this, (byte) 9);
                this.f13023E = mw7Var;
            }
            final mw7 mw7Var2 = mw7Var;
            final dc1 dc1Var2 = this.f13024F;
            dc1Var2.f5824j = fm8Var;
            if (te8Var.equals((o01) dc1Var2.f5825k) && z14.m12812k(cr4Var, (cr4) dc1Var2.f5826l) && ((y73) dc1Var2.f5827m) != null) {
                dc1Var = dc1Var2;
            } else {
                dc1Var2.f5825k = te8Var;
                dc1Var2.f5826l = cr4Var;
                if (cr4Var instanceof hv5) {
                    final hv5 hv5Var = (hv5) cr4Var;
                    C0951zm c0951zm = hv5Var.f13378b;
                    final uj7 uj7VarM13054f = c0951zm.m13054f();
                    float f5 = uj7VarM13054f.f35800b;
                    float f6 = uj7VarM13054f.f35802d;
                    float f7 = uj7VarM13054f.f35799a;
                    float f8 = uj7VarM13054f.f35801c;
                    final float fMin = Math.min(Math.abs(f8 - f7), Math.abs(f6 - f5));
                    C0951zm c0951zmM1818a = (C0951zm) dc1Var2.f5823i;
                    if (c0951zmM1818a == null) {
                        c0951zmM1818a = AbstractC0100cn.m1818a();
                        dc1Var2.f5823i = c0951zmM1818a;
                    }
                    c0951zmM1818a.m13058j();
                    C0951zm.m13050b(c0951zmM1818a, uj7VarM13054f);
                    c0951zmM1818a.m13057i(c0951zmM1818a, c0951zm, 0);
                    final long jCeil = (((long) ((int) Math.ceil(f8 - f7))) << 32) | (((long) ((int) Math.ceil(f6 - f5))) & 4294967295L);
                    final o01 o01Var6 = te8Var;
                    final C0951zm c0951zm2 = c0951zmM1818a;
                    c0643ra = new y73() { // from class: qy0
                        @Override // p000.y73
                        /* JADX INFO: renamed from: c */
                        public final Object mo37c(Object obj4) {
                            long j8 = jCeil;
                            C0951zm c0951zm3 = c0951zm2;
                            md2 md2Var = (md2) obj4;
                            fm8 fm8Var2 = (fm8) dc1Var2.f5824j;
                            fm8Var2.getClass();
                            float fFloatValue = Float.valueOf(fm8Var2.f9616i).floatValue();
                            float f9 = fFloatValue < 0.0f ? 0.0f : fFloatValue;
                            float f10 = 2.0f * f9;
                            float f11 = fMin;
                            hv5 hv5Var2 = hv5Var;
                            o01 o01Var7 = o01Var6;
                            if (f10 > f11) {
                                md2.m7153t(md2Var, hv5Var2.f13378b, o01Var7, 0.0f, null, null, 0, 60);
                            } else {
                                dd3 dd3Var = (dd3) mw7Var2.mo240b();
                                fd3 fd3Var = dd3Var.f5889a;
                                if (fd3Var.mo3438l() != 1) {
                                    fd3Var.mo3418H(1);
                                }
                                uj7 uj7Var = uj7VarM13054f;
                                float f12 = uj7Var.f35799a;
                                float f13 = uj7Var.f35800b;
                                ((ct7) md2Var.mo194y0().f25076j).m2131x(f12, f13);
                                try {
                                    md2Var.mo7156x(j8, new ry0(uj7Var, hv5Var2, o01Var7, f9, c0951zm3), dd3Var);
                                    b04.m781s(md2Var, dd3Var);
                                } finally {
                                    ((ct7) md2Var.mo194y0().f25076j).m2131x(-f12, -f13);
                                }
                            }
                            return dc9.f5870a;
                        }
                    };
                    dc1Var = dc1Var2;
                } else {
                    o01 o01Var7 = te8Var;
                    dc1Var = dc1Var2;
                    if (cr4Var instanceof jv5) {
                        jt7 jt7Var = ((jv5) cr4Var).f16824b;
                        if (f95.m3352t(jt7Var)) {
                            sr0Var = new C0643ra(dc1Var, jt7Var, o01Var7, (byte) 10);
                        } else {
                            C0951zm c0951zmM1818a2 = (C0951zm) dc1Var.f5823i;
                            if (c0951zmM1818a2 == null) {
                                c0951zmM1818a2 = AbstractC0100cn.m1818a();
                                dc1Var.f5823i = c0951zmM1818a2;
                            }
                            C0951zm c0951zm3 = c0951zmM1818a2;
                            zj7 zj7Var = new zj7();
                            zj7Var.f43474i = Float.NaN;
                            sr0Var = new sr0(dc1Var, jt7Var, zj7Var, new ck7(), c0951zm3, o01Var7, (byte) 1);
                        }
                        c0643ra = sr0Var;
                    } else {
                        if (!(cr4Var instanceof iv5)) {
                            fr2.m3615n();
                            return;
                        }
                        c0643ra = new C0643ra(dc1Var, ((iv5) cr4Var).f15269b, o01Var7, (byte) 11);
                    }
                }
                dc1Var.f5827m = c0643ra;
            }
            if (nq5.m7691c(0L, 0L)) {
                y73 y73Var = (y73) dc1Var.f5827m;
                y73Var.getClass();
                y73Var.mo37c(ve4Var);
            } else {
                ((ct7) a71Var.f301j.f25076j).m2131x(0.0f, 0.0f);
                try {
                    y73 y73Var2 = (y73) dc1Var.f5827m;
                    y73Var2.getClass();
                    y73Var2.mo37c(ve4Var);
                    ((ct7) a71Var.f301j.f25076j).m2131x(-0.0f, -0.0f);
                } catch (Throwable th) {
                    ((ct7) a71Var.f301j.f25076j).m2131x(-0.0f, -0.0f);
                    throw th;
                }
            }
        }
        if (im8VarM4621s1.m5214u(56) && (obj = im8VarM4621s1.f14826F) != null) {
            k78 k78Var3 = im8VarM4621s1.m5214u(53) ? im8VarM4621s1.f14824D : nk3Var;
            f78[] f78VarArr3 = this.f13032N;
            az3[] az3VarArr2 = this.f13033O;
            boolean z6 = obj instanceof Object[];
            int length3 = z6 ? ((Object[]) obj).length : 1;
            if (f78VarArr3 == null || !z14.m12812k(this.f13030L, k78Var3)) {
                f78[] f78VarArr4 = new f78[length3];
                for (int i5 = 0; i5 < length3; i5++) {
                    f78VarArr4[i5] = null;
                }
                this.f13032N = f78VarArr4;
                az3[] az3VarArr3 = new az3[length3];
                for (int i6 = 0; i6 < length3; i6++) {
                    az3VarArr3[i6] = null;
                }
                this.f13033O = az3VarArr3;
            } else if (f78VarArr3.length != length3) {
                this.f13032N = (f78[]) Arrays.copyOf(f78VarArr3, length3);
                if (az3VarArr2 != null) {
                    az3VarArr = (az3[]) Arrays.copyOf(az3VarArr2, length3);
                } else {
                    az3VarArr = new az3[length3];
                    for (int i7 = 0; i7 < length3; i7++) {
                        az3VarArr[i7] = null;
                    }
                }
                this.f13033O = az3VarArr;
            }
            if (z6) {
                Object[] objArr2 = (Object[]) obj;
                int length4 = objArr2.length;
                for (int i8 = 0; i8 < length4; i8++) {
                    Object obj4 = objArr2[i8];
                    if (obj4 instanceof f78) {
                        m4623r1(ve4Var, i8, k78Var3, (f78) obj4);
                    }
                }
            } else if (obj instanceof f78) {
                m4623r1(ve4Var, 0, k78Var3, (f78) obj);
            }
        }
        this.f13030L = k78Var;
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: c1 */
    public final boolean mo558c1() {
        return false;
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, final long j) {
        int iRound;
        int iRound2;
        int iRound3;
        int iRound4;
        im8 im8VarM4621s1 = m4621s1(this, 12);
        float f = im8VarM4621s1.m5213t((byte) 4) ? im8VarM4621s1.f14851g : 0.0f;
        float f2 = im8VarM4621s1.m5213t((byte) 13) ? im8VarM4621s1.f14860p : 0.0f;
        if (!Float.isNaN(f2)) {
            f += f2;
        }
        final float f3 = f;
        float f4 = im8VarM4621s1.m5213t((byte) 5) ? im8VarM4621s1.f14852h : 0.0f;
        float f5 = im8VarM4621s1.m5213t((byte) 15) ? im8VarM4621s1.f14862r : 0.0f;
        if (!Float.isNaN(f5)) {
            f4 += f5;
        }
        float f6 = im8VarM4621s1.m5213t((byte) 6) ? im8VarM4621s1.f14853i : 0.0f;
        float f7 = im8VarM4621s1.m5213t((byte) 14) ? im8VarM4621s1.f14861q : 0.0f;
        if (!Float.isNaN(f7)) {
            f6 += f7;
        }
        float f8 = im8VarM4621s1.m5213t((byte) 7) ? im8VarM4621s1.f14854j : 0.0f;
        float f9 = im8VarM4621s1.m5213t((byte) 16) ? im8VarM4621s1.f14863s : 0.0f;
        if (!Float.isNaN(f9)) {
            f8 += f9;
        }
        int iRound5 = Math.round(f3 + f4);
        int iRound6 = Math.round(f6 + f8);
        int iM7605j = nl1.m7605j(j) - iRound5;
        if (iM7605j < 0) {
            iM7605j = 0;
        }
        int iM7603h = nl1.m7603h(j);
        if (iM7603h != Integer.MAX_VALUE && (iM7603h = iM7603h + iRound5) < 0) {
            iM7603h = 0;
        }
        int iM7604i = nl1.m7604i(j) - iRound6;
        int i = iM7604i < 0 ? 0 : iM7604i;
        int iM7602g = nl1.m7602g(j);
        if (iM7602g != Integer.MAX_VALUE && (iM7602g = iM7602g + iRound6) < 0) {
            iM7602g = 0;
        }
        if (im8VarM4621s1.m5213t((byte) 19)) {
            iRound = Math.round(im8VarM4621s1.f14867w);
            if (iRound < 0) {
                iRound = 0;
            }
        } else {
            iRound = Integer.MAX_VALUE;
        }
        if (im8VarM4621s1.m5213t((byte) 17)) {
            iRound2 = Math.round(im8VarM4621s1.f14866v);
            if (iRound2 < 0) {
                iRound2 = 0;
            }
            if (iRound2 > iRound) {
                iRound2 = iRound;
            }
        } else {
            iRound2 = 0;
        }
        if (im8VarM4621s1.m5213t((byte) 9)) {
            int iRound7 = Math.round(im8VarM4621s1.f14856l);
            if (iRound7 >= iRound2) {
                iRound2 = iRound7;
            }
            if (iRound2 <= iRound) {
                iRound = iRound2;
            }
            iRound2 = iRound;
        }
        if (iRound2 != 0) {
            if (iRound2 >= iM7605j) {
                iM7605j = iRound2;
            }
            if (iM7605j > iM7603h) {
                iM7605j = iM7603h;
            }
        }
        if (iRound != Integer.MAX_VALUE) {
            if (iRound < iM7605j) {
                iRound = iM7605j;
            }
            if (iRound <= iM7603h) {
                iM7603h = iRound;
            }
        }
        if (!im8VarM4621s1.m5213t((byte) 9)) {
            if (im8VarM4621s1.m5213t((byte) 11) && nl1.m7599d(j)) {
                int iRound8 = Math.round(iM7603h * im8VarM4621s1.f14858n);
                if (iRound8 >= iM7605j) {
                    iM7605j = iRound8;
                }
                if (iM7605j > iM7603h) {
                    iM7605j = iM7603h;
                }
                iM7603h = iM7605j;
            } else if (im8VarM4621s1.m5213t((byte) 13) && im8VarM4621s1.m5213t((byte) 15)) {
                iM7605j = iM7603h;
            }
        }
        if (im8VarM4621s1.m5213t((byte) 20)) {
            iRound3 = Math.round(im8VarM4621s1.f14865u);
            if (iRound3 < 0) {
                iRound3 = 0;
            }
        } else {
            iRound3 = Integer.MAX_VALUE;
        }
        if (im8VarM4621s1.m5213t((byte) 18)) {
            iRound4 = Math.round(im8VarM4621s1.f14864t);
            if (iRound4 < 0) {
                iRound4 = 0;
            }
            if (iRound4 > iRound3) {
                iRound4 = iRound3;
            }
        } else {
            iRound4 = 0;
        }
        if (im8VarM4621s1.m5213t((byte) 10)) {
            int iRound9 = Math.round(im8VarM4621s1.f14857m);
            if (iRound9 >= iRound4) {
                iRound4 = iRound9;
            }
            if (iRound4 <= iRound3) {
                iRound3 = iRound4;
            }
            iRound4 = iRound3;
        }
        if (iRound4 != 0) {
            if (iRound4 >= i) {
                i = iRound4;
            }
            if (i > iM7602g) {
                i = iM7602g;
            }
        }
        if (iRound3 != Integer.MAX_VALUE) {
            if (iRound3 < i) {
                iRound3 = i;
            }
            if (iRound3 <= iM7602g) {
                iM7602g = iRound3;
            }
        }
        if (!im8VarM4621s1.m5213t((byte) 10)) {
            if (im8VarM4621s1.m5213t((byte) 12) && nl1.m7598c(j)) {
                int iRound10 = Math.round(iM7602g * im8VarM4621s1.f14859o);
                if (iRound10 >= i) {
                    i = iRound10;
                }
                if (i > iM7602g) {
                    i = iM7602g;
                }
                iM7602g = i;
            } else if (im8VarM4621s1.m5213t((byte) 14) && im8VarM4621s1.m5213t((byte) 16)) {
                i = iM7602g;
            }
        }
        final l36 l36VarMo30s = o15Var.mo30s(ol1.m8071a(iM7605j, iM7603h, i, iM7602g));
        final float f10 = f4;
        final float f11 = f6;
        final float f12 = f8;
        return u15Var.mo7507T(l36VarMo30s.f19043i + iRound5, l36VarMo30s.f19044j + iRound6, xn2.f40641i, new y73() { // from class: gm8
            @Override // p000.y73
            /* JADX INFO: renamed from: c */
            public final Object mo37c(Object obj) {
                k36 k36Var = (k36) obj;
                hm8 hm8Var = this.f11489i;
                im8 im8VarM4621s2 = hm8.m4621s1(hm8Var, 12);
                boolean zM5213t = im8VarM4621s2.m5213t((byte) 13);
                long j2 = j;
                l36 l36Var = l36VarMo30s;
                int iRound11 = (zM5213t || !im8VarM4621s2.m5213t((byte) 15)) ? Math.round(f3) : (nl1.m7603h(j2) - l36Var.f19043i) - Math.round(f10);
                int iRound12 = (!im8VarM4621s2.m5213t((byte) 16) || im8VarM4621s2.m5213t((byte) 14)) ? Math.round(f11) : (nl1.m7602g(j2) - l36Var.f19044j) - Math.round(f12);
                if ((im8VarM4621s2.m5209p() & 4) != 0) {
                    j17 j17Var = hm8Var.f13027I;
                    if (j17Var == null) {
                        j17Var = new j17(hm8Var, (byte) 27);
                        hm8Var.f13027I = j17Var;
                    }
                    k36.m6001n(k36Var, l36Var, iRound11, iRound12, j17Var, 4);
                } else {
                    k36Var.m6007f(l36Var, iRound11, iRound12, 0.0f);
                }
                return dc9.f5870a;
            }
        });
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        dd3 dd3Var = this.f13022D;
        if (dd3Var != null) {
            C0823w5.m11353P(this).mo242a(dd3Var);
            this.f13022D = null;
        }
        this.f13023E = null;
    }

    /* JADX INFO: renamed from: q1 */
    public final void m4622q1(ve4 ve4Var, int i, k78 k78Var, f78 f78Var) {
        f78[] f78VarArr = this.f13034P;
        f78 f78Var2 = f78VarArr != null ? (f78) r00.m9065Q(i, f78VarArr) : null;
        me2[] me2VarArr = this.f13035Q;
        me2 me2Var = me2VarArr != null ? (me2) r00.m9065Q(i, me2VarArr) : null;
        if (!z14.m12812k(f78Var2, f78Var) || me2Var == null) {
            oa1 oa1VarMo243b = C0823w5.m11353P(this).mo243b();
            oa1VarMo243b.getClass();
            me2Var = new me2(k78Var, f78Var, oa1VarMo243b);
        }
        me2 me2Var2 = me2Var;
        f78[] f78VarArr2 = this.f13034P;
        if (f78VarArr2 != null) {
            f78VarArr2[i] = f78Var;
        }
        me2[] me2VarArr2 = this.f13035Q;
        if (me2VarArr2 != null) {
            me2VarArr2[i] = me2Var2;
        }
        lx5.m7000h(me2Var2, ve4Var, ve4Var.f36969i.mo7155h(), null, 6);
    }

    /* JADX INFO: renamed from: r1 */
    public final void m4623r1(ve4 ve4Var, int i, k78 k78Var, f78 f78Var) {
        f78[] f78VarArr = this.f13032N;
        f78 f78Var2 = f78VarArr != null ? (f78) r00.m9065Q(i, f78VarArr) : null;
        az3[] az3VarArr = this.f13033O;
        az3 az3Var = az3VarArr != null ? (az3) r00.m9065Q(i, az3VarArr) : null;
        if (!z14.m12812k(f78Var2, f78Var) || az3Var == null) {
            oa1 oa1VarMo243b = C0823w5.m11353P(this).mo243b();
            oa1VarMo243b.getClass();
            az3Var = new az3(k78Var, f78Var, oa1VarMo243b);
        }
        az3 az3Var2 = az3Var;
        f78[] f78VarArr2 = this.f13032N;
        if (f78VarArr2 != null) {
            f78VarArr2[i] = f78Var;
        }
        az3[] az3VarArr2 = this.f13033O;
        if (az3VarArr2 != null) {
            az3VarArr2[i] = az3Var2;
        }
        lx5.m7000h(az3Var2, ve4Var, ve4Var.f36969i.mo7155h(), null, 6);
    }

    @Override // p000.m89
    /* JADX INFO: renamed from: s */
    public final Object mo3226s() {
        return "StyleOuterNode";
    }

    /* JADX INFO: renamed from: t1 */
    public final void m4624t1(boolean z) {
        im8 im8Var;
        int iM5209p;
        im8 im8Var2;
        if (this.f23514v) {
            im8 im8Var3 = z ? null : this.f13020B;
            if (z) {
                im8Var = this.f13020B;
            } else {
                im8Var = this.f13021C;
                if (im8Var == null) {
                    im8Var = new im8();
                    this.f13021C = im8Var;
                }
            }
            im8 im8Var4 = im8Var;
            e42 e42Var = C0823w5.m11355R(this).f33821G;
            ak7 ak7Var = new ak7();
            ao7 ao7Var = this.f13019A;
            ep3 ep3Var = ao7Var.f1416o;
            im8 im8Var5 = ao7Var.f1412k;
            if (ep3Var == null || im8Var5 == null) {
                ao7Var.f1414m = null;
            } else {
                long jM3101O = ep3Var.m3101O();
                if (jM3101O != 0) {
                    long j = jM3101O & 2251799813685247L;
                    int i = (int) (jM3101O >> 50);
                    im8 im8Var6 = new im8();
                    ep3 ep3Var2 = ao7Var.f1416o;
                    if (ep3Var2 != null && ((im8Var2 = ao7Var.f1415n) != null || (im8Var2 = ao7Var.f1413l) != null)) {
                        im8 im8Var7 = im8Var2;
                        im8 im8Var8 = ao7Var.f1412k;
                        if (im8Var8 != null) {
                            jm8.m5757a(im8Var7, im8Var8, ep3Var2, j, i, im8Var6);
                        }
                    }
                    ao7Var.f1414m = im8Var6;
                } else {
                    ao7Var.f1414m = null;
                }
            }
            bz4.m1402p(this, new C0656rn(this, e42Var, im8Var4, im8Var3, ak7Var, (byte) 10));
            int i2 = ak7Var.f987i;
            if (im8Var3 != null) {
                long j2 = jm8.f16444b | jm8.f16445c | jm8.f16446d;
                long j3 = jm8.f16447e;
                long j4 = j2 | j3 | jm8.f16448f | jm8.f16449g;
                int i3 = jm8.f16450h | jm8.f16451i | jm8.f16452j;
                int i4 = jm8.f16453k;
                int i5 = i3 | i4 | jm8.f16454l | jm8.f16455m;
                long jM5200g = im8Var3.m5200g(im8Var4, j4);
                int iM5199f = im8Var3.m5199f(i5, im8Var4);
                iM5209p = jm8.m5763g(jM5200g) | jm8.m5761e(iM5199f);
                if ((iM5199f & 8) != 0 && ((im8Var3.f14845a & j3) != 0 || (im8Var3.f14846b & i4) != 0 || (im8Var4.f14845a & j3) != 0 || (im8Var4.f14846b & i4) != 0)) {
                    iM5209p |= 4;
                }
            } else {
                iM5209p = im8Var4.m5209p();
            }
            int i6 = i2 | iM5209p;
            if (!z14.m12812k(this.f13025G.f14478a, this.f13026H)) {
                xf8 xf8Var = this.f13036R;
                if (xf8Var != null) {
                    xf8Var.mo895i(null);
                }
                ee5 ee5Var = this.f13025G.f14478a;
                this.f13026H = ee5Var;
                if (ee5Var != null) {
                    this.f13036R = e65.m2776G(m7465b1(), null, null, new m98(this, ee5Var, null, (byte) 4), 3);
                }
            }
            if (z) {
                return;
            }
            if ((i6 & 1) != 0) {
                em8 em8Var = this.f13037y;
                if (em8Var == null) {
                    fr2.m3619r("StyleOuterNode with no corresponding StyleInnerNode");
                    return;
                }
                yb4.m12594x(em8Var);
            }
            if ((i6 & 8) != 0) {
                yb4.m12594x(this);
            }
            if ((i6 & 2) != 0) {
                x11.m11768C(this);
                em8 em8Var2 = this.f13037y;
                if (em8Var2 == null) {
                    fr2.m3619r("StyleOuterNode with no corresponding StyleInnerNode");
                    return;
                }
                yb4.m12593w(em8Var2);
            }
            if ((i6 & 4) != 0) {
                j17 j17Var = this.f13027I;
                if (j17Var == null) {
                    j17Var = new j17(this, (byte) 27);
                    this.f13027I = j17Var;
                }
                yb4.m12569C(this, j17Var);
            }
            if ((i6 & 16) != 0 && this.f23501i.f23514v) {
                C0823w5.m11355R(this).m10209G();
            }
            if ((i6 & 32) == 0 || !this.f23501i.f23514v) {
                return;
            }
            C0823w5.m11355R(this).m10206D(true);
        }
    }

    @Override // p000.ij1
    /* JADX INFO: renamed from: v0 */
    public final Object mo524v0(cb7 cb7Var) {
        return z14.m12822v(this, cb7Var);
    }
}
