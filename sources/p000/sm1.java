package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sm1 extends nb5 implements kd2, ke4, f38 {

    /* JADX INFO: renamed from: A */
    public boolean f32540A;

    /* JADX INFO: renamed from: B */
    public String f32541B;

    /* JADX INFO: renamed from: C */
    public ql1 f32542C;

    /* JADX INFO: renamed from: D */
    public final i80 f32543D;

    /* JADX INFO: renamed from: w */
    public mx0 f32544w;

    /* JADX INFO: renamed from: x */
    public um1 f32545x;

    /* JADX INFO: renamed from: y */
    public float f32546y;

    /* JADX INFO: renamed from: z */
    public fc1 f32547z;

    public sm1(i80 i80Var, mx0 mx0Var, um1 um1Var, float f, fc1 fc1Var, boolean z, String str, ql1 ql1Var) {
        this.f32544w = mx0Var;
        this.f32545x = um1Var;
        this.f32546y = f;
        this.f32547z = fc1Var;
        this.f32540A = z;
        this.f32541B = str;
        this.f32542C = ql1Var;
        this.f32543D = i80Var;
    }

    @Override // p000.kd2
    /* JADX INFO: renamed from: E0 */
    public final void mo591E0(ve4 ve4Var) {
        a71 a71Var = ve4Var.f36969i;
        long jM9902n1 = m9902n1(a71Var.mo7155h());
        long jMo5889a = this.f32544w.mo5889a(nh9.m7512d(jM9902n1), nh9.m7512d(a71Var.mo7155h()), ve4Var.getLayoutDirection());
        int i = (int) (jMo5889a >> 32);
        int i2 = (int) (jMo5889a & 4294967295L);
        oa1 oa1Var = a71Var.f301j;
        long jM7889E = oa1Var.m7889E();
        oa1Var.m7923v().mo9341i();
        try {
            ct7 ct7Var = (ct7) oa1Var.f25076j;
            if (this.f32540A) {
                ct7.m2109k(ct7Var, 0.0f, 0.0f, 31);
            }
            ct7Var.m2131x(i, i2);
            this.f32543D.m7001g(ve4Var, jM9902n1, this.f32546y, this.f32547z);
            oa1Var.m7923v().mo9349q();
            oa1Var.m7907Y(jM7889E);
            ve4Var.m11009a();
        } catch (Throwable th) {
            ov6.m8194v(oa1Var, jM7889E);
            throw th;
        }
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: I0 */
    public final int mo4326I0(xu4 xu4Var, o15 o15Var, int i) {
        long jM8072b = ol1.m8072b(0, 0, 0, i, 7);
        ql1 ql1Var = this.f32542C;
        if (ql1Var != null) {
            ql1Var.m8745b(jM8072b);
        }
        if (this.f32543D.mo713i() == 9205357640488583168L) {
            return o15Var.mo28l(i);
        }
        long jM9903o1 = m9903o1(jM8072b);
        return Math.max(nl1.m7605j(jM9903o1), o15Var.mo28l(i));
    }

    @Override // p000.f38
    /* JADX INFO: renamed from: T0 */
    public final void mo519T0(o38 o38Var) {
        String str = this.f32541B;
        if (str != null) {
            m38.m7089g(o38Var, str);
            m38.m7097o(o38Var, 5);
        }
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: c1 */
    public final boolean mo558c1() {
        return false;
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        ql1 ql1Var = this.f32542C;
        if (ql1Var != null) {
            ql1Var.m8745b(j);
        }
        l36 l36VarMo30s = o15Var.mo30s(m9903o1(j));
        return u15Var.mo7507T(l36VarMo30s.f19043i, l36VarMo30s.f19044j, xn2.f40641i, new C0077c0(l36VarMo30s, (byte) 0));
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        zo1 zo1VarM7465b1 = m7465b1();
        i80 i80Var = this.f32543D;
        i80Var.f14049t = zo1VarM7465b1;
        i80Var.mo1112c();
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        this.f32543D.mo1111b();
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: h1 */
    public final void mo3223h1() {
        this.f32543D.m4912m(null);
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: j */
    public final int mo4327j(xu4 xu4Var, o15 o15Var, int i) {
        long jM8072b = ol1.m8072b(0, 0, 0, i, 7);
        ql1 ql1Var = this.f32542C;
        if (ql1Var != null) {
            ql1Var.m8745b(jM8072b);
        }
        if (this.f32543D.mo713i() == 9205357640488583168L) {
            return o15Var.mo29q(i);
        }
        long jM9903o1 = m9903o1(jM8072b);
        return Math.max(nl1.m7605j(jM9903o1), o15Var.mo29q(i));
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: m0 */
    public final int mo4328m0(xu4 xu4Var, o15 o15Var, int i) {
        long jM8072b = ol1.m8072b(0, i, 0, 0, 13);
        ql1 ql1Var = this.f32542C;
        if (ql1Var != null) {
            ql1Var.m8745b(jM8072b);
        }
        if (this.f32543D.mo713i() == 9205357640488583168L) {
            return o15Var.mo27a(i);
        }
        long jM9903o1 = m9903o1(jM8072b);
        return Math.max(nl1.m7604i(jM9903o1), o15Var.mo27a(i));
    }

    /* JADX INFO: renamed from: n1 */
    public final long m9902n1(long j) {
        if (ib8.m4956e(j)) {
            return 0L;
        }
        long jMo713i = this.f32543D.mo713i();
        if (jMo713i != 9205357640488583168L) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jMo713i >> 32));
            if (Math.abs(fIntBitsToFloat) > Float.MAX_VALUE) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
            }
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jMo713i & 4294967295L));
            if (Math.abs(fIntBitsToFloat2) > Float.MAX_VALUE) {
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
            }
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
            long jMo5888d = this.f32545x.mo5888d(jFloatToRawIntBits, j);
            if (Math.abs(Float.intBitsToFloat((int) (jMo5888d >> 32))) <= Float.MAX_VALUE && Math.abs(Float.intBitsToFloat((int) (4294967295L & jMo5888d))) <= Float.MAX_VALUE) {
                return yy4.m12770x(jFloatToRawIntBits, jMo5888d);
            }
        }
        return j;
    }

    /* JADX INFO: renamed from: o1 */
    public final long m9903o1(long j) {
        float fM7605j;
        int iM7604i;
        float fM7751j;
        boolean zM7601f = nl1.m7601f(j);
        boolean zM7600e = nl1.m7600e(j);
        if (!zM7601f || !zM7600e) {
            boolean z = nl1.m7599d(j) && nl1.m7598c(j);
            i80 i80Var = this.f32543D;
            long jMo713i = i80Var.mo713i();
            if (jMo713i != 9205357640488583168L) {
                if (!z || (!zM7601f && !zM7600e)) {
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jMo713i >> 32));
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jMo713i & 4294967295L));
                    if (Math.abs(fIntBitsToFloat) <= Float.MAX_VALUE) {
                        int i = nh9.f23840b;
                        fM7605j = nv4.m7751j(fIntBitsToFloat, nl1.m7605j(j), nl1.m7603h(j));
                    } else {
                        fM7605j = nl1.m7605j(j);
                    }
                    if (Math.abs(fIntBitsToFloat2) <= Float.MAX_VALUE) {
                        int i2 = nh9.f23840b;
                        fM7751j = nv4.m7751j(fIntBitsToFloat2, nl1.m7604i(j), nl1.m7602g(j));
                    } else {
                        iM7604i = nl1.m7604i(j);
                    }
                    long jM9902n1 = m9902n1((((long) Float.floatToRawIntBits(fM7605j)) << 32) | (((long) Float.floatToRawIntBits(fM7751j)) & 4294967295L));
                    return nl1.m7596a(j, ol1.m8077g(j15.m5435C(Float.intBitsToFloat((int) (jM9902n1 >> 32))), j), 0, ol1.m8076f(j15.m5435C(Float.intBitsToFloat((int) (jM9902n1 & 4294967295L))), j), 0, 10);
                }
                fM7605j = nl1.m7603h(j);
                iM7604i = nl1.m7602g(j);
                fM7751j = iM7604i;
                long jM9902n2 = m9902n1((((long) Float.floatToRawIntBits(fM7605j)) << 32) | (((long) Float.floatToRawIntBits(fM7751j)) & 4294967295L));
                return nl1.m7596a(j, ol1.m8077g(j15.m5435C(Float.intBitsToFloat((int) (jM9902n2 >> 32))), j), 0, ol1.m8076f(j15.m5435C(Float.intBitsToFloat((int) (jM9902n2 & 4294967295L))), j), 0, 10);
            }
            if (z && ((h80) i80Var.f14042B.f32186i.getValue()).mo2273a() != null) {
                return nl1.m7596a(j, nl1.m7603h(j), 0, nl1.m7602g(j), 0, 10);
            }
        }
        return j;
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: x0 */
    public final int mo4329x0(xu4 xu4Var, o15 o15Var, int i) {
        long jM8072b = ol1.m8072b(0, i, 0, 0, 13);
        ql1 ql1Var = this.f32542C;
        if (ql1Var != null) {
            ql1Var.m8745b(jM8072b);
        }
        if (this.f32543D.mo713i() == 9205357640488583168L) {
            return o15Var.mo26S(i);
        }
        long jM9903o1 = m9903o1(jM8072b);
        return Math.max(nl1.m7604i(jM9903o1), o15Var.mo26S(i));
    }
}
