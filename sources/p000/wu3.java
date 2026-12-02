package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wu3 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final wu3 f39305a;
    private static final g48 descriptor;

    static {
        wu3 wu3Var = new wu3();
        f39305a = wu3Var;
        ps6 ps6Var = new ps6("IMPORT_PROGRESS", wu3Var, 1);
        ps6Var.m8493l("progress", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{v36.f36504a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        x36 x36Var = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else {
                if (iMo3317j != 0) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                x36Var = (x36) yi1VarMo2661c.mo2672r(g48Var, 0, v36.f36504a, x36Var);
                i = 1;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new yu3(i, x36Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        yu3 yu3Var = (yu3) obj;
        yu3Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo161p(g48Var, 0, v36.f36504a, yu3Var.f42364a);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
