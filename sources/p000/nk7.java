package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nk7 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final nk7 f24003a;
    private static final g48 descriptor;

    static {
        nk7 nk7Var = new nk7();
        f24003a = nk7Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.RefreshRecoveryResponse", nk7Var, 5);
        ps6Var.m8493l("recoveryVersion", false);
        ps6Var.m8493l("refreshRequestId", false);
        ps6Var.m8493l("recoveredRefreshToken", false);
        ps6Var.m8493l("refreshTokenExpiresAt", false);
        ps6Var.m8493l("session", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{v04.f36362a, hl8Var, hl8Var, ru4.f31152a, l52.f19146a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        int i = 0;
        int iMo2673s = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        n52 n52Var = null;
        long jMo2657D = 0;
        boolean z = true;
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
            } else if (iMo3317j == 2) {
                strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 2);
                i |= 4;
            } else if (iMo3317j == 3) {
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 3);
                i |= 8;
            } else {
                if (iMo3317j != 4) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                n52Var = (n52) yi1VarMo2661c.mo2672r(g48Var, 4, l52.f19146a, n52Var);
                i |= 16;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new pk7(i, iMo2673s, strMo2668n, strMo2668n2, jMo2657D, n52Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        pk7 pk7Var = (pk7) obj;
        pk7Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo169x(0, pk7Var.f27411a, g48Var);
        zi1VarMo148c.mo170y(g48Var, 1, pk7Var.f27412b);
        zi1VarMo148c.mo170y(g48Var, 2, pk7Var.f27413c);
        zi1VarMo148c.mo155j(g48Var, 3, pk7Var.f27414d);
        zi1VarMo148c.mo161p(g48Var, 4, l52.f19146a, pk7Var.f27415e);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
