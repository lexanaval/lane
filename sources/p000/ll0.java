package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ll0 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final ll0 f19997a;
    private static final g48 descriptor;

    static {
        ll0 ll0Var = new ll0();
        f19997a = ll0Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.BadgeCatalogCollectionDefinition", ll0Var, 4);
        ps6Var.m8493l("title", false);
        ps6Var.m8493l("description", false);
        ps6Var.m8493l("previewImageUrl", true);
        ps6Var.m8493l("headerImageUrl", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        a74 a74VarM3837z = fy5.m3837z(hl8Var);
        a74 a74VarM3837z2 = fy5.m3837z(hl8Var);
        ku0 ku0Var = ku0.f18592a;
        return new a74[]{ku0Var, ku0Var, a74VarM3837z, a74VarM3837z2};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        mu0 mu0Var = null;
        mu0 mu0Var2 = null;
        String str = null;
        String str2 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                mu0Var = (mu0) yi1VarMo2661c.mo2672r(g48Var, 0, ku0.f18592a, mu0Var);
                i |= 1;
            } else if (iMo3317j == 1) {
                mu0Var2 = (mu0) yi1VarMo2661c.mo2672r(g48Var, 1, ku0.f18592a, mu0Var2);
                i |= 2;
            } else if (iMo3317j == 2) {
                str = (String) yi1VarMo2661c.mo2678x(g48Var, 2, hl8.f12990a, str);
                i |= 4;
            } else {
                if (iMo3317j != 3) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 3, hl8.f12990a, str2);
                i |= 8;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new nl0(i, mu0Var, mu0Var2, str, str2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        nl0 nl0Var = (nl0) obj;
        nl0Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        ku0 ku0Var = ku0.f18592a;
        mu0 mu0Var = nl0Var.f24014a;
        String str = nl0Var.f24017d;
        String str2 = nl0Var.f24016c;
        zi1VarMo148c.mo161p(g48Var, 0, ku0Var, mu0Var);
        zi1VarMo148c.mo161p(g48Var, 1, ku0Var, nl0Var.f24015b);
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 2, hl8.f12990a, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str != null) {
            zi1VarMo148c.mo134B(g48Var, 3, hl8.f12990a, str);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
