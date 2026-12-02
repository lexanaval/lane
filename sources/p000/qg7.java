package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qg7 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final qg7 f28798a;
    private static final g48 descriptor;

    static {
        qg7 qg7Var = new qg7();
        f28798a = qg7Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.RecommendationFeedback", qg7Var, 4);
        ps6Var.m8493l("kind", false);
        ps6Var.m8493l("id", false);
        ps6Var.m8493l("value", false);
        ps6Var.m8493l("updatedAt", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = sg7.f32254e;
        return new a74[]{kf4VarArr[0].getValue(), hl8.f12990a, kf4VarArr[2].getValue(), ru4.f31152a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = sg7.f32254e;
        int i = 0;
        EnumC0527o6 enumC0527o6 = null;
        String strMo2668n = null;
        nh7 nh7Var = null;
        long jMo2657D = 0;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                enumC0527o6 = (EnumC0527o6) yi1VarMo2661c.mo2672r(g48Var, 0, (a74) kf4VarArr[0].getValue(), enumC0527o6);
                i |= 1;
            } else if (iMo3317j == 1) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 1);
                i |= 2;
            } else if (iMo3317j == 2) {
                nh7Var = (nh7) yi1VarMo2661c.mo2672r(g48Var, 2, (a74) kf4VarArr[2].getValue(), nh7Var);
                i |= 4;
            } else {
                if (iMo3317j != 3) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 3);
                i |= 8;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new sg7(i, enumC0527o6, strMo2668n, nh7Var, jMo2657D);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        sg7 sg7Var = (sg7) obj;
        sg7Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = sg7.f32254e;
        zi1VarMo148c.mo161p(g48Var, 0, (a74) kf4VarArr[0].getValue(), sg7Var.f32255a);
        zi1VarMo148c.mo170y(g48Var, 1, sg7Var.f32256b);
        zi1VarMo148c.mo161p(g48Var, 2, (a74) kf4VarArr[2].getValue(), sg7Var.f32257c);
        zi1VarMo148c.mo155j(g48Var, 3, sg7Var.f32258d);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
