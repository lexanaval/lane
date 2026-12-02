package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pi7 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final pi7 f27352a;
    private static final g48 descriptor;

    static {
        pi7 pi7Var = new pi7();
        f27352a = pi7Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.RecommendationTracking", pi7Var, 5);
        ps6Var.m8493l("token", false);
        ps6Var.m8493l("position", false);
        ps6Var.m8493l("kind", false);
        ps6Var.m8493l("entityId", false);
        ps6Var.m8493l("modelVersion", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = ri7.f30600f;
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, v04.f36362a, kf4VarArr[2].getValue(), hl8Var, hl8Var};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = ri7.f30600f;
        boolean z = true;
        int i = 0;
        int iMo2673s = 0;
        String strMo2668n = null;
        EnumC0527o6 enumC0527o6 = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 1);
                i |= 2;
            } else if (iMo3317j == 2) {
                enumC0527o6 = (EnumC0527o6) yi1VarMo2661c.mo2672r(g48Var, 2, (a74) kf4VarArr[2].getValue(), enumC0527o6);
                i |= 4;
            } else if (iMo3317j == 3) {
                strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 3);
                i |= 8;
            } else {
                if (iMo3317j != 4) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 4);
                i |= 16;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new ri7(i, strMo2668n, iMo2673s, enumC0527o6, strMo2668n2, strMo2668n3);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        ri7 ri7Var = (ri7) obj;
        ri7Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = ri7.f30600f;
        zi1VarMo148c.mo170y(g48Var, 0, ri7Var.f30601a);
        zi1VarMo148c.mo169x(1, ri7Var.f30602b, g48Var);
        zi1VarMo148c.mo161p(g48Var, 2, (a74) kf4VarArr[2].getValue(), ri7Var.f30603c);
        zi1VarMo148c.mo170y(g48Var, 3, ri7Var.f30604d);
        zi1VarMo148c.mo170y(g48Var, 4, ri7Var.f30605e);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
