package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xz4 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final xz4 f41081a;
    private static final g48 descriptor;

    static {
        xz4 xz4Var = new xz4();
        f41081a = xz4Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.ManagePremiumPaymentRequest", xz4Var, 4);
        ps6Var.m8493l("operation", false);
        ps6Var.m8493l("plan", false);
        ps6Var.m8493l("expectedRevision", false);
        ps6Var.m8493l("requestId", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, ru4.f31152a, hl8Var};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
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
                strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 1);
                i |= 2;
            } else if (iMo3317j == 2) {
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 2);
                i |= 4;
            } else {
                if (iMo3317j != 3) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 3);
                i |= 8;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new zz4(i, jMo2657D, strMo2668n, strMo2668n2, strMo2668n3);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        zz4 zz4Var = (zz4) obj;
        zz4Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo170y(g48Var, 0, zz4Var.f44133a);
        zi1VarMo148c.mo170y(g48Var, 1, zz4Var.f44134b);
        zi1VarMo148c.mo155j(g48Var, 2, zz4Var.f44135c);
        zi1VarMo148c.mo170y(g48Var, 3, zz4Var.f44136d);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
