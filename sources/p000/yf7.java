package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yf7 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final yf7 f41819a;
    private static final g48 descriptor;

    static {
        yf7 yf7Var = new yf7();
        f41819a = yf7Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.RecommendationExclusion", yf7Var, 3);
        ps6Var.m8493l("kind", false);
        ps6Var.m8493l("id", false);
        ps6Var.m8493l("addedAt", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{ag7.f744d[0].getValue(), hl8.f12990a, ru4.f31152a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = ag7.f744d;
        int i = 0;
        dg7 dg7Var = null;
        String strMo2668n = null;
        long jMo2657D = 0;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                dg7Var = (dg7) yi1VarMo2661c.mo2672r(g48Var, 0, (a74) kf4VarArr[0].getValue(), dg7Var);
                i |= 1;
            } else if (iMo3317j == 1) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 1);
                i |= 2;
            } else {
                if (iMo3317j != 2) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 2);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new ag7(i, dg7Var, strMo2668n, jMo2657D);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        ag7 ag7Var = (ag7) obj;
        ag7Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo161p(g48Var, 0, (a74) ag7.f744d[0].getValue(), ag7Var.f745a);
        zi1VarMo148c.mo170y(g48Var, 1, ag7Var.f746b);
        zi1VarMo148c.mo155j(g48Var, 2, ag7Var.f747c);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
