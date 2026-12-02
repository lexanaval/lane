package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n51 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final n51 f23251a;
    private static final g48 descriptor;

    static {
        n51 n51Var = new n51();
        f23251a = n51Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.repository.CachedResourcePreloadManifest", n51Var, 2);
        ps6Var.m8493l("manifest", false);
        ps6Var.m8493l("etag", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{fy5.m3837z(dp7.f6495a), fy5.m3837z(hl8.f12990a)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        fp7 fp7Var = null;
        String str = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                fp7Var = (fp7) yi1VarMo2661c.mo2678x(g48Var, 0, dp7.f6495a, fp7Var);
                i |= 1;
            } else {
                if (iMo3317j != 1) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                str = (String) yi1VarMo2661c.mo2678x(g48Var, 1, hl8.f12990a, str);
                i |= 2;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new p51(i, fp7Var, str);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        p51 p51Var = (p51) obj;
        p51Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo134B(g48Var, 0, dp7.f6495a, p51Var.f26824a);
        zi1VarMo148c.mo134B(g48Var, 1, hl8.f12990a, p51Var.f26825b);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
