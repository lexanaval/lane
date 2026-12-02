package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class em8 extends nb5 implements ke4 {

    /* JADX INFO: renamed from: w */
    public hm8 f8004w;

    @Override // p000.nb5
    /* JADX INFO: renamed from: c1 */
    public final boolean mo558c1() {
        return false;
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        hm8 hm8Var = this.f8004w;
        hm8Var.getClass();
        im8 im8VarM4621s1 = hm8.m4621s1(hm8Var, 1);
        float f = im8VarM4621s1.m5213t((byte) 8) ? im8VarM4621s1.f14855k : 0.0f;
        float f2 = (im8VarM4621s1.m5213t((byte) 0) ? im8VarM4621s1.f14847c : 0.0f) + f;
        float f3 = (im8VarM4621s1.m5213t((byte) 1) ? im8VarM4621s1.f14848d : 0.0f) + f;
        float f4 = (im8VarM4621s1.m5213t((byte) 2) ? im8VarM4621s1.f14849e : 0.0f) + f;
        float f5 = im8VarM4621s1.m5213t((byte) 3) ? im8VarM4621s1.f14850f : 0.0f;
        int iRound = Math.round(f3 + f2);
        int iRound2 = Math.round(f5 + f + f4);
        l36 l36VarMo30s = o15Var.mo30s(ol1.m8079i(-iRound, -iRound2, j));
        return u15Var.mo7507T(ol1.m8077g(l36VarMo30s.f19043i + iRound, j), ol1.m8076f(l36VarMo30s.f19044j + iRound2, j), xn2.f40641i, new d87(l36VarMo30s, f2, f4));
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        m89 m89VarM11200n = vz4.m11200n(this, "StyleOuterNode");
        m89VarM11200n.getClass();
        hm8 hm8Var = (hm8) m89VarM11200n;
        hm8Var.f13037y = this;
        this.f8004w = hm8Var;
        hm8Var.m4624t1(true);
    }
}
