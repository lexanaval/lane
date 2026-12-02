package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mj0 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final mj0 f22302a;
    private static final g48 descriptor;

    static {
        mj0 mj0Var = new mj0();
        f22302a = mj0Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.BadgeAward", mj0Var, 3);
        ps6Var.m8493l("awardId", false);
        ps6Var.m8493l("createdAt", false);
        ps6Var.m8493l("badge", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{hl8.f12990a, ru4.f31152a, wp0.f39090a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        int i = 0;
        String strMo2668n = null;
        yp0 yp0Var = null;
        long jMo2657D = 0;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 1);
                i |= 2;
            } else {
                if (iMo3317j != 2) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                yp0Var = (yp0) yi1VarMo2661c.mo2672r(g48Var, 2, wp0.f39090a, yp0Var);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new oj0(i, strMo2668n, jMo2657D, yp0Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        oj0 oj0Var = (oj0) obj;
        oj0Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo170y(g48Var, 0, oj0Var.f25515a);
        zi1VarMo148c.mo155j(g48Var, 1, oj0Var.f25516b);
        zi1VarMo148c.mo161p(g48Var, 2, wp0.f39090a, oj0Var.f25517c);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
