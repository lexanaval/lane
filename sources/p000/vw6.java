package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vw6 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final vw6 f37712a;
    private static final g48 descriptor;

    static {
        vw6 vw6Var = new vw6();
        f37712a = vw6Var;
        ps6 ps6Var = new ps6("com.skiy.lane.premium.PremiumActivationRecord", vw6Var, 3);
        ps6Var.m8493l("confirmedExpiresAt", false);
        ps6Var.m8493l("celebratedExpiresAt", true);
        ps6Var.m8493l("pendingExpiresAt", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{ru4Var, ru4Var, ru4Var};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        int i = 0;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        long jMo2657D3 = 0;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 1);
                i |= 2;
            } else {
                if (iMo3317j != 2) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                jMo2657D3 = yi1VarMo2661c.mo2657D(g48Var, 2);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new xw6(i, jMo2657D, jMo2657D2, jMo2657D3);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        xw6 xw6Var = (xw6) obj;
        xw6Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        long j = xw6Var.f40990a;
        long j2 = xw6Var.f40992c;
        long j3 = xw6Var.f40991b;
        zi1VarMo148c.mo155j(g48Var, 0, j);
        if (zi1VarMo148c.mo151f(g48Var) || j3 != 0) {
            zi1VarMo148c.mo155j(g48Var, 1, j3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j2 != 0) {
            zi1VarMo148c.mo155j(g48Var, 2, j2);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
