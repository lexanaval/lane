package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jw5 extends nb5 implements ke4 {

    /* JADX INFO: renamed from: w */
    public iw5 f16855w;

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        float fMo1368b = this.f16855w.mo1368b(u15Var.getLayoutDirection());
        iw5 iw5Var = this.f16855w;
        float f = iw5Var.f15307b;
        float fMo1369c = iw5Var.mo1369c(u15Var.getLayoutDirection());
        float f2 = this.f16855w.f15309d;
        if (!((gb2.m3990b(fMo1368b, 0.0f) >= 0) & (gb2.m3990b(f, 0.0f) >= 0) & (gb2.m3990b(fMo1369c, 0.0f) >= 0) & (gb2.m3990b(f2, 0.0f) >= 0))) {
            qy3.m9032a("Padding must be non-negative");
        }
        int iMo849H0 = u15Var.mo849H0(fMo1368b);
        int iMo849H1 = u15Var.mo849H0(fMo1369c) + iMo849H0;
        int iMo849H2 = u15Var.mo849H0(f);
        int iMo849H3 = u15Var.mo849H0(f2) + iMo849H2;
        l36 l36VarMo30s = o15Var.mo30s(ol1.m8079i(-iMo849H1, -iMo849H3, j));
        return u15Var.mo7507T(ol1.m8077g(l36VarMo30s.f19043i + iMo849H1, j), ol1.m8076f(l36VarMo30s.f19044j + iMo849H3, j), xn2.f40641i, new tz3(l36VarMo30s, iMo849H0, iMo849H2, (byte) 2));
    }
}
