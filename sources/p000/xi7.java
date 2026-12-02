package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xi7 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final xi7 f40385a;
    private static final g48 descriptor;

    static {
        xi7 xi7Var = new xi7();
        f40385a = xi7Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.RecommendationWaveSource", xi7Var, 3);
        ps6Var.m8493l("type", false);
        ps6Var.m8493l("id", false);
        ps6Var.m8493l("platform", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{zi7.f43444d[0].getValue(), hl8Var, fy5.m3837z(hl8Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = zi7.f43444d;
        boolean z = true;
        int i = 0;
        bj7 bj7Var = null;
        String strMo2668n = null;
        String str = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                bj7Var = (bj7) yi1VarMo2661c.mo2672r(g48Var, 0, (a74) kf4VarArr[0].getValue(), bj7Var);
                i |= 1;
            } else if (iMo3317j == 1) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 1);
                i |= 2;
            } else {
                if (iMo3317j != 2) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                str = (String) yi1VarMo2661c.mo2678x(g48Var, 2, hl8.f12990a, str);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new zi7(i, bj7Var, strMo2668n, str);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        zi7 zi7Var = (zi7) obj;
        zi7Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        a74 a74Var = (a74) zi7.f43444d[0].getValue();
        bj7 bj7Var = zi7Var.f43445a;
        String str = zi7Var.f43447c;
        zi1VarMo148c.mo161p(g48Var, 0, a74Var, bj7Var);
        zi1VarMo148c.mo170y(g48Var, 1, zi7Var.f43446b);
        if (zi1VarMo148c.mo151f(g48Var) || str != null) {
            zi1VarMo148c.mo134B(g48Var, 2, hl8.f12990a, str);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
