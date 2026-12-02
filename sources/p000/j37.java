package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j37 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final j37 f15646a;
    private static final g48 descriptor;

    static {
        j37 j37Var = new j37();
        f15646a = j37Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.PricePlan", j37Var, 3);
        ps6Var.m8493l("amount", false);
        ps6Var.m8493l("premiumCurrency", false);
        ps6Var.m8493l("periodName", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{ra2.f30197a, l37.f19048d[1].getValue(), hl8.f12990a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = l37.f19048d;
        int i = 0;
        double dMo2654A = 0.0d;
        ay6 ay6Var = null;
        String strMo2668n = null;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                dMo2654A = yi1VarMo2661c.mo2654A(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                ay6Var = (ay6) yi1VarMo2661c.mo2672r(g48Var, 1, (a74) kf4VarArr[1].getValue(), ay6Var);
                i |= 2;
            } else {
                if (iMo3317j != 2) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 2);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new l37(i, dMo2654A, ay6Var, strMo2668n);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        l37 l37Var = (l37) obj;
        l37Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = l37.f19048d;
        zi1VarMo148c.mo163r(g48Var, 0, l37Var.f19049a);
        zi1VarMo148c.mo161p(g48Var, 1, (a74) kf4VarArr[1].getValue(), l37Var.f19050b);
        zi1VarMo148c.mo170y(g48Var, 2, l37Var.f19051c);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
