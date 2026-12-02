package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g63 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ float f10592i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ float f10593j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f10594k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ jg8 f10595l;

    public /* synthetic */ g63(float f, float f2, float f3, jg8 jg8Var) {
        this.f10592i = f;
        this.f10593j = f2;
        this.f10594k = f3;
        this.f10595l = jg8Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        u15 u15Var = (u15) obj;
        o15 o15Var = (o15) obj2;
        nl1 nl1Var = (nl1) obj3;
        u15Var.getClass();
        o15Var.getClass();
        long j = nl1Var.f24018a;
        long j2 = nl1Var.f24018a;
        int iM7602g = nl1.m7602g(j) - u15Var.mo849H0(this.f10592i);
        if (iM7602g < 0) {
            iM7602g = 0;
        }
        int iMo849H0 = u15Var.mo849H0(this.f10593j);
        if (iMo849H0 <= iM7602g) {
            iM7602g = iMo849H0;
        }
        int iMo849H1 = u15Var.mo849H0(this.f10594k);
        int iM7602g2 = nl1.m7602g(j2);
        if (iMo849H1 > iM7602g2) {
            iMo849H1 = iM7602g2;
        }
        int iM4844n = i15.m4844n(((Number) this.f10595l.getValue()).floatValue(), iM7602g, iMo849H1);
        l36 l36VarMo30s = o15Var.mo30s(ol1.m8080j(0, -iM4844n, 1, j2));
        return u15Var.mo7507T(l36VarMo30s.f19043i, l36VarMo30s.f19044j + iM4844n, xn2.f40641i, new C0077c0(l36VarMo30s, (byte) 8));
    }
}
