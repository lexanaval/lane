package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pv7 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final pv7 f27964a;
    private static final g48 descriptor;

    static {
        pv7 pv7Var = new pv7();
        f27964a = pv7Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.repository.SavedAccount", pv7Var, 3);
        ps6Var.m8493l("schemaVersion", false);
        ps6Var.m8493l("ownerKey", false);
        ps6Var.m8493l("account", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{v04.f36362a, hl8.f12990a, C0487n3.f23161a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        int iMo2673s = 0;
        String strMo2668n = null;
        C0561p3 c0561p3 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 1);
                i |= 2;
            } else {
                if (iMo3317j != 2) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                c0561p3 = (C0561p3) yi1VarMo2661c.mo2672r(g48Var, 2, C0487n3.f23161a, c0561p3);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new rv7(i, iMo2673s, strMo2668n, c0561p3);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        rv7 rv7Var = (rv7) obj;
        rv7Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo169x(0, rv7Var.f31218a, g48Var);
        zi1VarMo148c.mo170y(g48Var, 1, rv7Var.f31219b);
        zi1VarMo148c.mo161p(g48Var, 2, C0487n3.f23161a, rv7Var.f31220c);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
