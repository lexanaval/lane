package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fd9 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final fd9 f9255a;
    private static final g48 descriptor;

    static {
        fd9 fd9Var = new fd9();
        f9255a = fd9Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.UpdatePresenceRequest", fd9Var, 6);
        ps6Var.m8493l("sessionId", false);
        ps6Var.m8493l("sequence", false);
        ps6Var.m8493l("trackId", false);
        ps6Var.m8493l("positionMs", false);
        ps6Var.m8493l("isPaused", false);
        ps6Var.m8493l("isBackground", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        a74 a74VarM3837z = fy5.m3837z(hl8Var);
        ru4 ru4Var = ru4.f31152a;
        ny0 ny0Var = ny0.f24549a;
        return new a74[]{hl8Var, ru4Var, a74VarM3837z, ru4Var, ny0Var, ny0Var};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        int i = 0;
        boolean zMo2679y = false;
        boolean zMo2679y2 = false;
        String strMo2668n = null;
        String str = null;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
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
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 2, hl8.f12990a, str);
                    i |= 4;
                    break;
                case 3:
                    jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    zMo2679y2 = yi1VarMo2661c.mo2679y(g48Var, 5);
                    i |= 32;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new hd9(i, strMo2668n, jMo2657D, str, jMo2657D2, zMo2679y, zMo2679y2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        hd9 hd9Var = (hd9) obj;
        hd9Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = hd9Var.f12590a;
        boolean z = hd9Var.f12595f;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo155j(g48Var, 1, hd9Var.f12591b);
        zi1VarMo148c.mo134B(g48Var, 2, hl8.f12990a, hd9Var.f12592c);
        zi1VarMo148c.mo155j(g48Var, 3, hd9Var.f12593d);
        zi1VarMo148c.mo159n(g48Var, 4, hd9Var.f12594e);
        if (zi1VarMo148c.mo151f(g48Var) || z) {
            zi1VarMo148c.mo159n(g48Var, 5, z);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
