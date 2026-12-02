package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pb0 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final pb0 f27055a;
    private static final g48 descriptor;

    static {
        pb0 pb0Var = new pb0();
        f27055a = pb0Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.AuthCredentials", pb0Var, 13);
        ps6Var.m8493l("token", false);
        ps6Var.m8493l("tokenExpiresAt", true);
        ps6Var.m8493l("refreshToken", true);
        ps6Var.m8493l("refreshTokenExpiresAt", true);
        ps6Var.m8493l("sessionId", true);
        ps6Var.m8493l("sessionKey", false);
        ps6Var.m8493l("pendingRefreshAttempt", true);
        ps6Var.m8493l("isOnboarding", true);
        ps6Var.m8493l("onboardingUser", true);
        ps6Var.m8493l("generation", true);
        ps6Var.m8493l("refreshRecovery", true);
        ps6Var.m8493l("session", true);
        ps6Var.m8493l("accessRefreshRequired", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        a74 a74VarM3837z = fy5.m3837z(ru4Var);
        a74 a74VarM3837z2 = fy5.m3837z(hl8Var);
        a74 a74VarM3837z3 = fy5.m3837z(ru4Var);
        a74 a74VarM3837z4 = fy5.m3837z(hl8Var);
        a74 a74VarM3837z5 = fy5.m3837z(cc0.f4052a);
        a74 a74VarM3837z6 = fy5.m3837z(yd9.f41724a);
        a74 a74VarM3837z7 = fy5.m3837z(hk7.f12952a);
        a74 a74VarM3837z8 = fy5.m3837z(l52.f19146a);
        ny0 ny0Var = ny0.f24549a;
        return new a74[]{hl8Var, a74VarM3837z, a74VarM3837z2, a74VarM3837z3, a74VarM3837z4, hl8Var, a74VarM3837z5, ny0Var, a74VarM3837z6, ru4Var, a74VarM3837z7, a74VarM3837z8, ny0Var};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        long jMo2657D = 0;
        n52 n52Var = null;
        boolean z = true;
        ae9 ae9Var = null;
        jk7 jk7Var = null;
        int i = 0;
        String strMo2668n = null;
        Long l = null;
        String str = null;
        Long l2 = null;
        String str2 = null;
        String strMo2668n2 = null;
        ec0 ec0Var = null;
        boolean zMo2679y = false;
        boolean zMo2679y2 = false;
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
                    l = (Long) yi1VarMo2661c.mo2678x(g48Var, 1, ru4.f31152a, l);
                    i |= 2;
                    break;
                case 2:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 2, hl8.f12990a, str);
                    i |= 4;
                    break;
                case 3:
                    l2 = (Long) yi1VarMo2661c.mo2678x(g48Var, 3, ru4.f31152a, l2);
                    i |= 8;
                    break;
                case 4:
                    str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 4, hl8.f12990a, str2);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 5);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    ec0Var = (ec0) yi1VarMo2661c.mo2678x(g48Var, 6, cc0.f4052a, ec0Var);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 7);
                    i |= 128;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    ae9Var = (ae9) yi1VarMo2661c.mo2678x(g48Var, 8, yd9.f41724a, ae9Var);
                    i |= 256;
                    break;
                case 9:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 9);
                    i |= 512;
                    break;
                case 10:
                    jk7Var = (jk7) yi1VarMo2661c.mo2678x(g48Var, 10, hk7.f12952a, jk7Var);
                    i |= 1024;
                    break;
                case 11:
                    n52Var = (n52) yi1VarMo2661c.mo2678x(g48Var, 11, l52.f19146a, n52Var);
                    i |= 2048;
                    break;
                case 12:
                    zMo2679y2 = yi1VarMo2661c.mo2679y(g48Var, 12);
                    i |= 4096;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new rb0(i, strMo2668n, l, str, l2, str2, strMo2668n2, ec0Var, zMo2679y, ae9Var, jMo2657D, jk7Var, n52Var, zMo2679y2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        rb0 rb0Var = (rb0) obj;
        rb0Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = rb0Var.f30247a;
        boolean z = rb0Var.f30259m;
        n52 n52Var = rb0Var.f30258l;
        jk7 jk7Var = rb0Var.f30257k;
        long j = rb0Var.f30256j;
        ae9 ae9Var = rb0Var.f30255i;
        boolean z2 = rb0Var.f30254h;
        ec0 ec0Var = rb0Var.f30253g;
        String str2 = rb0Var.f30251e;
        Long l = rb0Var.f30250d;
        String str3 = rb0Var.f30249c;
        Long l2 = rb0Var.f30248b;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        if (zi1VarMo148c.mo151f(g48Var) || l2 != null) {
            zi1VarMo148c.mo134B(g48Var, 1, ru4.f31152a, l2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str3 != null) {
            zi1VarMo148c.mo134B(g48Var, 2, hl8.f12990a, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 3, ru4.f31152a, l);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 4, hl8.f12990a, str2);
        }
        zi1VarMo148c.mo170y(g48Var, 5, rb0Var.f30252f);
        if (zi1VarMo148c.mo151f(g48Var) || ec0Var != null) {
            zi1VarMo148c.mo134B(g48Var, 6, cc0.f4052a, ec0Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z2) {
            zi1VarMo148c.mo159n(g48Var, 7, z2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || ae9Var != null) {
            zi1VarMo148c.mo134B(g48Var, 8, yd9.f41724a, ae9Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j != 0) {
            zi1VarMo148c.mo155j(g48Var, 9, j);
        }
        if (zi1VarMo148c.mo151f(g48Var) || jk7Var != null) {
            zi1VarMo148c.mo134B(g48Var, 10, hk7.f12952a, jk7Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || n52Var != null) {
            zi1VarMo148c.mo134B(g48Var, 11, l52.f19146a, n52Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z) {
            zi1VarMo148c.mo159n(g48Var, 12, z);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
