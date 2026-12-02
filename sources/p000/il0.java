package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class il0 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final il0 f14717a;
    private static final g48 descriptor;

    static {
        il0 il0Var = new il0();
        f14717a = il0Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.BadgeCatalogCollection", il0Var, 6);
        ps6Var.m8493l("id", false);
        ps6Var.m8493l("revision", false);
        ps6Var.m8493l("definition", false);
        ps6Var.m8493l("dropCount", false);
        ps6Var.m8493l("createdAt", false);
        ps6Var.m8493l("updatedAt", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{hl8.f12990a, ru4Var, ll0.f19997a, ru4Var, ru4Var, ru4Var};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        int i = 0;
        String strMo2668n = null;
        nl0 nl0Var = null;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        long jMo2657D3 = 0;
        long jMo2657D4 = 0;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    break;
                case 0:
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                    i |= 1;
                    break;
                case 1:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    nl0Var = (nl0) yi1VarMo2661c.mo2672r(g48Var, 2, ll0.f19997a, nl0Var);
                    i |= 4;
                    break;
                case 3:
                    jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    jMo2657D3 = yi1VarMo2661c.mo2657D(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    jMo2657D4 = yi1VarMo2661c.mo2657D(g48Var, 5);
                    i |= 32;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new kl0(i, strMo2668n, jMo2657D, nl0Var, jMo2657D2, jMo2657D3, jMo2657D4);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        kl0 kl0Var = (kl0) obj;
        kl0Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo170y(g48Var, 0, kl0Var.f18227a);
        zi1VarMo148c.mo155j(g48Var, 1, kl0Var.f18228b);
        zi1VarMo148c.mo161p(g48Var, 2, ll0.f19997a, kl0Var.f18229c);
        zi1VarMo148c.mo155j(g48Var, 3, kl0Var.f18230d);
        zi1VarMo148c.mo155j(g48Var, 4, kl0Var.f18231e);
        zi1VarMo148c.mo155j(g48Var, 5, kl0Var.f18232f);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
