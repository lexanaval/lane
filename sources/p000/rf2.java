package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rf2 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final rf2 f30402a;
    private static final g48 descriptor;

    static {
        rf2 rf2Var = new rf2();
        f30402a = rf2Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.EchoCoverage", rf2Var, 3);
        ps6Var.m8493l("firstMonth", false);
        ps6Var.m8493l("lastMonth", false);
        ps6Var.m8493l("completeYear", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        v04 v04Var = v04.f36362a;
        return new a74[]{v04Var, v04Var, ny0.f24549a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        int iMo2673s = 0;
        int iMo2673s2 = 0;
        boolean zMo2679y = false;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                iMo2673s2 = yi1VarMo2661c.mo2673s(g48Var, 1);
                i |= 2;
            } else {
                if (iMo3317j != 2) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 2);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new tf2(i, iMo2673s, iMo2673s2, zMo2679y);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        tf2 tf2Var = (tf2) obj;
        tf2Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo169x(0, tf2Var.f33882a, g48Var);
        zi1VarMo148c.mo169x(1, tf2Var.f33883b, g48Var);
        zi1VarMo148c.mo159n(g48Var, 2, tf2Var.f33884c);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
