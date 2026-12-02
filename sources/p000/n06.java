package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n06 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final n06 f23088a;
    private static final g48 descriptor;

    static {
        n06 n06Var = new n06();
        f23088a = n06Var;
        ps6 ps6Var = new ps6("search_click", n06Var, 1);
        ps6Var.m8493l("click", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{gz7.f11978a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        iz7 iz7Var = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else {
                if (iMo3317j != 0) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                iz7Var = (iz7) yi1VarMo2661c.mo2672r(g48Var, 0, gz7.f11978a, iz7Var);
                i = 1;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new p06(i, iz7Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        p06 p06Var = (p06) obj;
        p06Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo161p(g48Var, 0, gz7.f11978a, p06Var.f26555a);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
