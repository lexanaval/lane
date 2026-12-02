package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o70 extends nb5 implements ke4 {

    /* JADX INFO: renamed from: w */
    public float f24896w;

    @Override // p000.ke4
    /* JADX INFO: renamed from: I0 */
    public final int mo4326I0(xu4 xu4Var, o15 o15Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.f24896w) : o15Var.mo28l(i);
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        long jM7809o1 = m7809o1(j, true);
        if (x04.m11749a(jM7809o1, 0L)) {
            jM7809o1 = m7808n1(j, true);
            if (x04.m11749a(jM7809o1, 0L)) {
                jM7809o1 = m7811q1(j, true);
                if (x04.m11749a(jM7809o1, 0L)) {
                    jM7809o1 = m7810p1(j, true);
                    if (x04.m11749a(jM7809o1, 0L)) {
                        jM7809o1 = m7809o1(j, false);
                        if (x04.m11749a(jM7809o1, 0L)) {
                            jM7809o1 = m7808n1(j, false);
                            if (x04.m11749a(jM7809o1, 0L)) {
                                jM7809o1 = m7811q1(j, false);
                                if (x04.m11749a(jM7809o1, 0L)) {
                                    jM7809o1 = m7810p1(j, false);
                                    if (x04.m11749a(jM7809o1, 0L)) {
                                        jM7809o1 = 0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!x04.m11749a(jM7809o1, 0L)) {
            int i = (int) (jM7809o1 >> 32);
            int i2 = (int) (jM7809o1 & 4294967295L);
            if (!((i >= 0) & (i2 >= 0))) {
                uy3.m10832a("width and height must be >= 0");
            }
            j = ol1.m8078h(i, i, i2, i2);
        }
        l36 l36VarMo30s = o15Var.mo30s(j);
        return u15Var.mo7507T(l36VarMo30s.f19043i, l36VarMo30s.f19044j, xn2.f40641i, new C0077c0(l36VarMo30s, (byte) 2));
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: j */
    public final int mo4327j(xu4 xu4Var, o15 o15Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.f24896w) : o15Var.mo29q(i);
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: m0 */
    public final int mo4328m0(xu4 xu4Var, o15 o15Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.f24896w) : o15Var.mo27a(i);
    }

    /* JADX INFO: renamed from: n1 */
    public final long m7808n1(long j, boolean z) {
        int iRound;
        int iM7602g = nl1.m7602g(j);
        if (iM7602g == Integer.MAX_VALUE || (iRound = Math.round(iM7602g * this.f24896w)) <= 0) {
            return 0L;
        }
        if (!z || b04.m743G(iRound, iM7602g, j)) {
            return (((long) iRound) << 32) | (((long) iM7602g) & 4294967295L);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: o1 */
    public final long m7809o1(long j, boolean z) {
        int iRound;
        int iM7603h = nl1.m7603h(j);
        if (iM7603h == Integer.MAX_VALUE || (iRound = Math.round(iM7603h / this.f24896w)) <= 0) {
            return 0L;
        }
        if (!z || b04.m743G(iM7603h, iRound, j)) {
            return (((long) iM7603h) << 32) | (((long) iRound) & 4294967295L);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: p1 */
    public final long m7810p1(long j, boolean z) {
        int iM7604i = nl1.m7604i(j);
        int iRound = Math.round(iM7604i * this.f24896w);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z || b04.m743G(iRound, iM7604i, j)) {
            return (((long) iRound) << 32) | (((long) iM7604i) & 4294967295L);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: q1 */
    public final long m7811q1(long j, boolean z) {
        int iM7605j = nl1.m7605j(j);
        int iRound = Math.round(iM7605j / this.f24896w);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z || b04.m743G(iM7605j, iRound, j)) {
            return (((long) iM7605j) << 32) | (((long) iRound) & 4294967295L);
        }
        return 0L;
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: x0 */
    public final int mo4329x0(xu4 xu4Var, o15 o15Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.f24896w) : o15Var.mo26S(i);
    }
}
