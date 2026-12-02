package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jq1 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final jq1 f16669a;
    private static final g48 descriptor;

    static {
        jq1 jq1Var = new jq1();
        f16669a = jq1Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.CreateRecommendationWaveRequest", jq1Var, 5);
        ps6Var.m8493l("requestId", false);
        ps6Var.m8493l("trackId", true);
        ps6Var.m8493l("platform", true);
        ps6Var.m8493l("mode", true);
        ps6Var.m8493l("source", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = lq1.f20223f;
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, fy5.m3837z(hl8Var), fy5.m3837z(hl8Var), kf4VarArr[3].getValue(), fy5.m3837z(xi7.f40385a)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = lq1.f20223f;
        boolean z = true;
        int i = 0;
        String strMo2668n = null;
        String str = null;
        String str2 = null;
        ti7 ti7Var = null;
        zi7 zi7Var = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                str = (String) yi1VarMo2661c.mo2678x(g48Var, 1, hl8.f12990a, str);
                i |= 2;
            } else if (iMo3317j == 2) {
                str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 2, hl8.f12990a, str2);
                i |= 4;
            } else if (iMo3317j == 3) {
                ti7Var = (ti7) yi1VarMo2661c.mo2672r(g48Var, 3, (a74) kf4VarArr[3].getValue(), ti7Var);
                i |= 8;
            } else {
                if (iMo3317j != 4) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                zi7Var = (zi7) yi1VarMo2661c.mo2678x(g48Var, 4, xi7.f40385a, zi7Var);
                i |= 16;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new lq1(i, strMo2668n, str, str2, ti7Var, zi7Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        lq1 lq1Var = (lq1) obj;
        lq1Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = lq1.f20223f;
        String str = lq1Var.f20224a;
        zi7 zi7Var = lq1Var.f20228e;
        ti7 ti7Var = lq1Var.f20227d;
        String str2 = lq1Var.f20226c;
        String str3 = lq1Var.f20225b;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        if (zi1VarMo148c.mo151f(g48Var) || str3 != null) {
            zi1VarMo148c.mo134B(g48Var, 1, hl8.f12990a, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 2, hl8.f12990a, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || ti7Var != ti7.f34004k) {
            zi1VarMo148c.mo161p(g48Var, 3, (a74) kf4VarArr[3].getValue(), ti7Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || zi7Var != null) {
            zi1VarMo148c.mo134B(g48Var, 4, xi7.f40385a, zi7Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
