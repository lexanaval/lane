package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eh7 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final eh7 f7699a;
    private static final g48 descriptor;

    static {
        eh7 eh7Var = new eh7();
        f7699a = eh7Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.RecommendationFeedbackRequest", eh7Var, 1);
        ps6Var.m8493l("value", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{gh7.f11122b[0].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = gh7.f11122b;
        boolean z = true;
        int i = 0;
        nh7 nh7Var = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else {
                if (iMo3317j != 0) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                nh7Var = (nh7) yi1VarMo2661c.mo2672r(g48Var, 0, (a74) kf4VarArr[0].getValue(), nh7Var);
                i = 1;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new gh7(i, nh7Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        gh7 gh7Var = (gh7) obj;
        gh7Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo161p(g48Var, 0, (a74) gh7.f11122b[0].getValue(), gh7Var.f11123a);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
