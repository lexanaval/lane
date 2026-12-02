package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pr0 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final pr0 f27711a;
    private static final g48 descriptor;

    static {
        pr0 pr0Var = new pr0();
        f27711a = pr0Var;
        ps6 ps6Var = new ps6("com.skiy.lane.ui.navigation.BadgeOwnersRoute", pr0Var, 6);
        ps6Var.m8493l("dropId", false);
        ps6Var.m8493l("title", false);
        ps6Var.m8493l("mintedCount", false);
        ps6Var.m8493l("supply", false);
        ps6Var.m8493l("posterUrl", true);
        ps6Var.m8493l("accentColorSrgb", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        a74 a74VarM3837z = fy5.m3837z(hl8Var);
        a74 a74VarM3837z2 = fy5.m3837z(hl8Var);
        v04 v04Var = v04.f36362a;
        return new a74[]{hl8Var, hl8Var, v04Var, v04Var, a74VarM3837z, a74VarM3837z2};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        int iMo2673s = 0;
        int iMo2673s2 = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String str = null;
        String str2 = null;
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
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    iMo2673s2 = yi1VarMo2661c.mo2673s(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 4, hl8.f12990a, str);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 5, hl8.f12990a, str2);
                    i |= 32;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new rr0(i, strMo2668n, strMo2668n2, iMo2673s, iMo2673s2, str, str2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        rr0 rr0Var = (rr0) obj;
        rr0Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = rr0Var.f31045a;
        String str2 = rr0Var.f31050f;
        String str3 = rr0Var.f31049e;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, rr0Var.f31046b);
        zi1VarMo148c.mo169x(2, rr0Var.f31047c, g48Var);
        zi1VarMo148c.mo169x(3, rr0Var.f31048d, g48Var);
        if (zi1VarMo148c.mo151f(g48Var) || str3 != null) {
            zi1VarMo148c.mo134B(g48Var, 4, hl8.f12990a, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 5, hl8.f12990a, str2);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
