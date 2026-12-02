package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ew6 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final ew6 f8502a;
    private static final g48 descriptor;

    static {
        ew6 ew6Var = new ew6();
        f8502a = ew6Var;
        ps6 ps6Var = new ps6("PREMIUM_ACTIVATED", ew6Var, 2);
        ps6Var.m8493l("expirationDate", false);
        ps6Var.m8493l("isPremium", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{ru4.f31152a, ny0.f24549a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        long jMo2657D = 0;
        boolean z = true;
        int i = 0;
        boolean zMo2679y = false;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 0);
                i |= 1;
            } else {
                if (iMo3317j != 1) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 1);
                i |= 2;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new gw6(i, jMo2657D, zMo2679y);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        gw6 gw6Var = (gw6) obj;
        gw6Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        long j = gw6Var.f11883a;
        boolean z = gw6Var.f11884b;
        zi1VarMo148c.mo155j(g48Var, 0, j);
        if (zi1VarMo148c.mo151f(g48Var) || !z) {
            zi1VarMo148c.mo159n(g48Var, 1, z);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
