package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bw7 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final bw7 f3360a;
    private static final g48 descriptor;

    static {
        bw7 bw7Var = new bw7();
        f3360a = bw7Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.repository.SavedResourcePreloadManifest", bw7Var, 3);
        ps6Var.m8493l("ownerKey", false);
        ps6Var.m8493l("variantKey", false);
        ps6Var.m8493l("snapshot", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, n51.f23251a};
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
        p51 p51Var = null;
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
                p51Var = (p51) yi1VarMo2661c.mo2672r(g48Var, 2, n51.f23251a, p51Var);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new dw7(i, strMo2668n, strMo2668n2, p51Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        dw7 dw7Var = (dw7) obj;
        dw7Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo170y(g48Var, 0, dw7Var.f6806a);
        zi1VarMo148c.mo170y(g48Var, 1, dw7Var.f6807b);
        zi1VarMo148c.mo161p(g48Var, 2, n51.f23251a, dw7Var.f6808c);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
