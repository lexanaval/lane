package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pb8 extends nb5 implements ke4 {

    /* JADX INFO: renamed from: A */
    public boolean f27084A;

    /* JADX INFO: renamed from: w */
    public float f27085w;

    /* JADX INFO: renamed from: x */
    public float f27086x;

    /* JADX INFO: renamed from: y */
    public float f27087y;

    /* JADX INFO: renamed from: z */
    public float f27088z;

    @Override // p000.ke4
    /* JADX INFO: renamed from: I0 */
    public final int mo4326I0(xu4 xu4Var, o15 o15Var, int i) {
        long jM8379n1 = m8379n1(xu4Var);
        if (nl1.m7601f(jM8379n1)) {
            return nl1.m7603h(jM8379n1);
        }
        if (!this.f27084A) {
            i = ol1.m8076f(i, jM8379n1);
        }
        return ol1.m8077g(o15Var.mo28l(i), jM8379n1);
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        int iM7605j;
        int iM7603h;
        int iM7604i;
        int iM7602g;
        long jM8071a;
        long jM8379n1 = m8379n1(u15Var);
        if (this.f27084A) {
            jM8071a = ol1.m8075e(j, jM8379n1);
        } else {
            if (Float.isNaN(this.f27085w)) {
                iM7605j = nl1.m7605j(j);
                int iM7603h2 = nl1.m7603h(jM8379n1);
                if (iM7605j > iM7603h2) {
                    iM7605j = iM7603h2;
                }
            } else {
                iM7605j = nl1.m7605j(jM8379n1);
            }
            if (Float.isNaN(this.f27087y)) {
                iM7603h = nl1.m7603h(j);
                int iM7605j2 = nl1.m7605j(jM8379n1);
                if (iM7603h < iM7605j2) {
                    iM7603h = iM7605j2;
                }
            } else {
                iM7603h = nl1.m7603h(jM8379n1);
            }
            if (Float.isNaN(this.f27086x)) {
                iM7604i = nl1.m7604i(j);
                int iM7602g2 = nl1.m7602g(jM8379n1);
                if (iM7604i > iM7602g2) {
                    iM7604i = iM7602g2;
                }
            } else {
                iM7604i = nl1.m7604i(jM8379n1);
            }
            if (Float.isNaN(this.f27088z)) {
                iM7602g = nl1.m7602g(j);
                int iM7604i2 = nl1.m7604i(jM8379n1);
                if (iM7602g < iM7604i2) {
                    iM7602g = iM7604i2;
                }
            } else {
                iM7602g = nl1.m7602g(jM8379n1);
            }
            jM8071a = ol1.m8071a(iM7605j, iM7603h, iM7604i, iM7602g);
        }
        l36 l36VarMo30s = o15Var.mo30s(jM8071a);
        return u15Var.mo7507T(l36VarMo30s.f19043i, l36VarMo30s.f19044j, xn2.f40641i, new C0077c0(l36VarMo30s, (byte) 18));
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: j */
    public final int mo4327j(xu4 xu4Var, o15 o15Var, int i) {
        long jM8379n1 = m8379n1(xu4Var);
        if (nl1.m7601f(jM8379n1)) {
            return nl1.m7603h(jM8379n1);
        }
        if (!this.f27084A) {
            i = ol1.m8076f(i, jM8379n1);
        }
        return ol1.m8077g(o15Var.mo29q(i), jM8379n1);
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: m0 */
    public final int mo4328m0(xu4 xu4Var, o15 o15Var, int i) {
        long jM8379n1 = m8379n1(xu4Var);
        if (nl1.m7600e(jM8379n1)) {
            return nl1.m7602g(jM8379n1);
        }
        if (!this.f27084A) {
            i = ol1.m8077g(i, jM8379n1);
        }
        return ol1.m8076f(o15Var.mo27a(i), jM8379n1);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0040  */
    /* JADX INFO: renamed from: n1 */
    public final long m8379n1(u15 u15Var) {
        int iMo849H0;
        int iMo849H1;
        int iMo849H2;
        int i = 0;
        if (Float.isNaN(this.f27087y)) {
            iMo849H0 = Integer.MAX_VALUE;
        } else {
            iMo849H0 = u15Var.mo849H0(this.f27087y);
            if (iMo849H0 < 0) {
                iMo849H0 = 0;
            }
        }
        if (Float.isNaN(this.f27088z)) {
            iMo849H1 = Integer.MAX_VALUE;
        } else {
            iMo849H1 = u15Var.mo849H0(this.f27088z);
            if (iMo849H1 < 0) {
                iMo849H1 = 0;
            }
        }
        if (Float.isNaN(this.f27085w)) {
            iMo849H2 = 0;
        } else {
            iMo849H2 = u15Var.mo849H0(this.f27085w);
            if (iMo849H2 < 0) {
                iMo849H2 = 0;
            }
            if (iMo849H2 > iMo849H0) {
                iMo849H2 = iMo849H0;
            }
            if (iMo849H2 == Integer.MAX_VALUE) {
                iMo849H2 = 0;
            }
        }
        if (!Float.isNaN(this.f27086x)) {
            int iMo849H3 = u15Var.mo849H0(this.f27086x);
            if (iMo849H3 < 0) {
                iMo849H3 = 0;
            }
            if (iMo849H3 > iMo849H1) {
                iMo849H3 = iMo849H1;
            }
            if (iMo849H3 != Integer.MAX_VALUE) {
                i = iMo849H3;
            }
        }
        return ol1.m8071a(iMo849H2, iMo849H0, i, iMo849H1);
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: x0 */
    public final int mo4329x0(xu4 xu4Var, o15 o15Var, int i) {
        long jM8379n1 = m8379n1(xu4Var);
        if (nl1.m7600e(jM8379n1)) {
            return nl1.m7602g(jM8379n1);
        }
        if (!this.f27084A) {
            i = ol1.m8077g(i, jM8379n1);
        }
        return ol1.m8076f(o15Var.mo26S(i), jM8379n1);
    }
}
