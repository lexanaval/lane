package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kk7 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final kk7 f18125a;
    private static final g48 descriptor;

    static {
        kk7 kk7Var = new kk7();
        f18125a = kk7Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.RefreshRecoveryRequest", kk7Var, 3);
        ps6Var.m8493l("recoveryVersion", false);
        ps6Var.m8493l("refreshToken", false);
        ps6Var.m8493l("requestId", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{v04.f36362a, hl8Var, hl8Var};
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
        String strMo2668n2 = null;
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
                strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 2);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new mk7(i, iMo2673s, strMo2668n, strMo2668n2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        mk7 mk7Var = (mk7) obj;
        mk7Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo169x(0, mk7Var.f22382a, g48Var);
        zi1VarMo148c.mo170y(g48Var, 1, mk7Var.f22383b);
        zi1VarMo148c.mo170y(g48Var, 2, mk7Var.f22384c);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
