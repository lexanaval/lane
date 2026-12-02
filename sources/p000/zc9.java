package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zc9 extends nb5 implements ke4 {

    /* JADX INFO: renamed from: w */
    public float f43161w;

    /* JADX INFO: renamed from: x */
    public float f43162x;

    @Override // p000.ke4
    /* JADX INFO: renamed from: I0 */
    public final int mo4326I0(xu4 xu4Var, o15 o15Var, int i) {
        int iMo28l = o15Var.mo28l(i);
        int iMo849H0 = !Float.isNaN(this.f43161w) ? xu4Var.mo849H0(this.f43161w) : 0;
        return iMo28l < iMo849H0 ? iMo849H0 : iMo28l;
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        int iM7605j;
        int iM7604i;
        if (Float.isNaN(this.f43161w) || nl1.m7605j(j) != 0) {
            iM7605j = nl1.m7605j(j);
        } else {
            int iMo849H0 = u15Var.mo849H0(this.f43161w);
            iM7605j = nl1.m7603h(j);
            if (iMo849H0 < 0) {
                iMo849H0 = 0;
            }
            if (iMo849H0 <= iM7605j) {
                iM7605j = iMo849H0;
            }
        }
        int iM7603h = nl1.m7603h(j);
        if (Float.isNaN(this.f43162x) || nl1.m7604i(j) != 0) {
            iM7604i = nl1.m7604i(j);
        } else {
            int iMo849H1 = u15Var.mo849H0(this.f43162x);
            iM7604i = nl1.m7602g(j);
            int i = iMo849H1 >= 0 ? iMo849H1 : 0;
            if (i <= iM7604i) {
                iM7604i = i;
            }
        }
        l36 l36VarMo30s = o15Var.mo30s(ol1.m8071a(iM7605j, iM7603h, iM7604i, nl1.m7602g(j)));
        return u15Var.mo7507T(l36VarMo30s.f19043i, l36VarMo30s.f19044j, xn2.f40641i, new C0077c0(l36VarMo30s, (byte) 25));
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: j */
    public final int mo4327j(xu4 xu4Var, o15 o15Var, int i) {
        int iMo29q = o15Var.mo29q(i);
        int iMo849H0 = !Float.isNaN(this.f43161w) ? xu4Var.mo849H0(this.f43161w) : 0;
        return iMo29q < iMo849H0 ? iMo849H0 : iMo29q;
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: m0 */
    public final int mo4328m0(xu4 xu4Var, o15 o15Var, int i) {
        int iMo27a = o15Var.mo27a(i);
        int iMo849H0 = !Float.isNaN(this.f43162x) ? xu4Var.mo849H0(this.f43162x) : 0;
        return iMo27a < iMo849H0 ? iMo849H0 : iMo27a;
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: x0 */
    public final int mo4329x0(xu4 xu4Var, o15 o15Var, int i) {
        int iMo26S = o15Var.mo26S(i);
        int iMo849H0 = !Float.isNaN(this.f43162x) ? xu4Var.mo849H0(this.f43162x) : 0;
        return iMo26S < iMo849H0 ? iMo849H0 : iMo26S;
    }
}
