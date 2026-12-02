package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wp0 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final wp0 f39090a;
    private static final g48 descriptor;

    static {
        wp0 wp0Var = new wp0();
        f39090a = wp0Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.BadgeInstanceDetails", wp0Var, 2);
        ps6Var.m8493l("instance", false);
        ps6Var.m8493l("drop", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{tp0.f34474a, mo0.f22540a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        vp0 vp0Var = null;
        oo0 oo0Var = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                vp0Var = (vp0) yi1VarMo2661c.mo2672r(g48Var, 0, tp0.f34474a, vp0Var);
                i |= 1;
            } else {
                if (iMo3317j != 1) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                oo0Var = (oo0) yi1VarMo2661c.mo2672r(g48Var, 1, mo0.f22540a, oo0Var);
                i |= 2;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new yp0(i, vp0Var, oo0Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        yp0 yp0Var = (yp0) obj;
        yp0Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo161p(g48Var, 0, tp0.f34474a, yp0Var.f42175a);
        zi1VarMo148c.mo161p(g48Var, 1, mo0.f22540a, yp0Var.f42176b);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
