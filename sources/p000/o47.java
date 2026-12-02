package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o47 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final o47 f24827a;
    private static final g48 descriptor;

    static {
        o47 o47Var = new o47();
        f24827a = o47Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.network.PrivacyUpdateResponse", o47Var, 1);
        ps6Var.m8493l("privacySettings", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{ye9.f41781a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        af9 af9Var = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else {
                if (iMo3317j != 0) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                af9Var = (af9) yi1VarMo2661c.mo2672r(g48Var, 0, ye9.f41781a, af9Var);
                i = 1;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new q47(i, af9Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        q47 q47Var = (q47) obj;
        q47Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo161p(g48Var, 0, ye9.f41781a, q47Var.f28343a);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
