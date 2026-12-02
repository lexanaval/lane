package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qk7 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final qk7 f28927a;
    private static final g48 descriptor;

    static {
        qk7 qk7Var = new qk7();
        f28927a = qk7Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.RefreshTokenRequest", qk7Var, 2);
        ps6Var.m8493l("refreshToken", false);
        ps6Var.m8493l("requestId", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var};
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
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                i |= 1;
            } else {
                if (iMo3317j != 1) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 1);
                i |= 2;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new sk7(i, strMo2668n, strMo2668n2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        sk7 sk7Var = (sk7) obj;
        sk7Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo170y(g48Var, 0, sk7Var.f32502a);
        zi1VarMo148c.mo170y(g48Var, 1, sk7Var.f32503b);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
