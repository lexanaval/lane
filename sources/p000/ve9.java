package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ve9 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final ve9 f36987a;
    private static final g48 descriptor;

    static {
        ve9 ve9Var = new ve9();
        f36987a = ve9Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.UserPricing", ve9Var, 4);
        ps6Var.m8493l("countryCode", false);
        ps6Var.m8493l("monthly", false);
        ps6Var.m8493l("lifetime", false);
        ps6Var.m8493l("yearly", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        j37 j37Var = j37.f15646a;
        return new a74[]{hl8.f12990a, j37Var, j37Var, j37Var};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        String strMo2668n = null;
        l37 l37Var = null;
        l37 l37Var2 = null;
        l37 l37Var3 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                l37Var = (l37) yi1VarMo2661c.mo2672r(g48Var, 1, j37.f15646a, l37Var);
                i |= 2;
            } else if (iMo3317j == 2) {
                l37Var2 = (l37) yi1VarMo2661c.mo2672r(g48Var, 2, j37.f15646a, l37Var2);
                i |= 4;
            } else {
                if (iMo3317j != 3) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                l37Var3 = (l37) yi1VarMo2661c.mo2672r(g48Var, 3, j37.f15646a, l37Var3);
                i |= 8;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new xe9(i, strMo2668n, l37Var, l37Var2, l37Var3);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        xe9 xe9Var = (xe9) obj;
        xe9Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo170y(g48Var, 0, xe9Var.f40216a);
        j37 j37Var = j37.f15646a;
        zi1VarMo148c.mo161p(g48Var, 1, j37Var, xe9Var.f40217b);
        zi1VarMo148c.mo161p(g48Var, 2, j37Var, xe9Var.f40218c);
        zi1VarMo148c.mo161p(g48Var, 3, j37Var, xe9Var.f40219d);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
