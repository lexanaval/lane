package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y14 extends nb5 implements ke4 {

    /* JADX INFO: renamed from: w */
    public v14 f41172w;

    /* JADX INFO: renamed from: x */
    public boolean f41173x;

    @Override // p000.ke4
    /* JADX INFO: renamed from: I0 */
    public final int mo4326I0(xu4 xu4Var, o15 o15Var, int i) {
        return this.f41172w == v14.f36401i ? o15Var.mo28l(i) : o15Var.mo29q(i);
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        int iMo28l = this.f41172w == v14.f36401i ? o15Var.mo28l(nl1.m7602g(j)) : o15Var.mo29q(nl1.m7602g(j));
        if (iMo28l < 0) {
            iMo28l = 0;
        }
        if (iMo28l < 0) {
            uy3.m10832a("width must be >= 0");
        }
        long jM8078h = ol1.m8078h(iMo28l, iMo28l, 0, Integer.MAX_VALUE);
        if (this.f41173x) {
            jM8078h = ol1.m8075e(j, jM8078h);
        }
        l36 l36VarMo30s = o15Var.mo30s(jM8078h);
        return u15Var.mo7507T(l36VarMo30s.f19043i, l36VarMo30s.f19044j, xn2.f40641i, new C0077c0(l36VarMo30s, (byte) 11));
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: j */
    public final int mo4327j(xu4 xu4Var, o15 o15Var, int i) {
        return this.f41172w == v14.f36401i ? o15Var.mo28l(i) : o15Var.mo29q(i);
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: m0 */
    public final int mo4328m0(xu4 xu4Var, o15 o15Var, int i) {
        return o15Var.mo27a(i);
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: x0 */
    public final int mo4329x0(xu4 xu4Var, o15 o15Var, int i) {
        return o15Var.mo26S(i);
    }
}
