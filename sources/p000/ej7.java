package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ej7 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final ej7 f7849a;
    private static final g48 descriptor;

    static {
        ej7 ej7Var = new ej7();
        f7849a = ej7Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.RecommendationWaveTrack", ej7Var, 2);
        ps6Var.m8493l("track", false);
        ps6Var.m8493l("tracking", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{h39.f12127a, pi7.f27352a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        j39 j39Var = null;
        ri7 ri7Var = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                j39Var = (j39) yi1VarMo2661c.mo2672r(g48Var, 0, h39.f12127a, j39Var);
                i |= 1;
            } else {
                if (iMo3317j != 1) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                ri7Var = (ri7) yi1VarMo2661c.mo2672r(g48Var, 1, pi7.f27352a, ri7Var);
                i |= 2;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new gj7(i, j39Var, ri7Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        gj7 gj7Var = (gj7) obj;
        gj7Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo161p(g48Var, 0, h39.f12127a, gj7Var.f11215a);
        zi1VarMo148c.mo161p(g48Var, 1, pi7.f27352a, gj7Var.f11216b);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
