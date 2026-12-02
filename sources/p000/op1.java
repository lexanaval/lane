package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class op1 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final op1 f26033a;
    private static final g48 descriptor;

    static {
        op1 op1Var = new op1();
        f26033a = op1Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.CreatePlatformImportRequest", op1Var, 3);
        ps6Var.m8493l("importId", false);
        ps6Var.m8493l("platform", false);
        ps6Var.m8493l("source", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, e46.f7114a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        d46 d46Var = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 1);
                i |= 2;
            } else {
                if (iMo3317j != 2) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                d46Var = (d46) yi1VarMo2661c.mo2672r(g48Var, 2, e46.f7114a, d46Var);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new qp1(i, strMo2668n, strMo2668n2, d46Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        qp1 qp1Var = (qp1) obj;
        qp1Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo170y(g48Var, 0, qp1Var.f29177a);
        zi1VarMo148c.mo170y(g48Var, 1, qp1Var.f29178b);
        zi1VarMo148c.mo161p(g48Var, 2, e46.f7114a, qp1Var.f29179c);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
