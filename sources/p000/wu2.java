package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wu2 extends nb5 implements ke4 {

    /* JADX INFO: renamed from: w */
    public b92 f39303w;

    /* JADX INFO: renamed from: x */
    public float f39304x;

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        int iM7605j;
        int iM7603h;
        int iM7602g;
        int i;
        if (!nl1.m7599d(j) || this.f39303w == b92.f2308i) {
            iM7605j = nl1.m7605j(j);
            iM7603h = nl1.m7603h(j);
        } else {
            int iRound = Math.round(nl1.m7603h(j) * this.f39304x);
            int iM7605j2 = nl1.m7605j(j);
            iM7605j = nl1.m7603h(j);
            if (iRound < iM7605j2) {
                iRound = iM7605j2;
            }
            if (iRound <= iM7605j) {
                iM7605j = iRound;
            }
            iM7603h = iM7605j;
        }
        if (!nl1.m7598c(j) || this.f39303w == b92.f2309j) {
            int iM7604i = nl1.m7604i(j);
            int iM7602g2 = nl1.m7602g(j);
            iM7602g = iM7604i;
            i = iM7602g2;
        } else {
            int iRound2 = Math.round(nl1.m7602g(j) * this.f39304x);
            int iM7604i2 = nl1.m7604i(j);
            iM7602g = nl1.m7602g(j);
            if (iRound2 < iM7604i2) {
                iRound2 = iM7604i2;
            }
            if (iRound2 <= iM7602g) {
                iM7602g = iRound2;
            }
            i = iM7602g;
        }
        l36 l36VarMo30s = o15Var.mo30s(ol1.m8071a(iM7605j, iM7603h, iM7602g, i));
        return u15Var.mo7507T(l36VarMo30s.f19043i, l36VarMo30s.f19044j, xn2.f40641i, new C0077c0(l36VarMo30s, (byte) 7));
    }
}
