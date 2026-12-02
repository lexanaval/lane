package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kd4 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final kd4 f17674a;
    private static final g48 descriptor;

    static {
        kd4 kd4Var = new kd4();
        f17674a = kd4Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.LaneTokenResponse", kd4Var, 8);
        ps6Var.m8493l("token", false);
        ps6Var.m8493l("isFirstAuth", false);
        ps6Var.m8493l("user", false);
        ps6Var.m8493l("session", true);
        ps6Var.m8493l("tokenExpiresAt", true);
        ps6Var.m8493l("refreshToken", true);
        ps6Var.m8493l("refreshTokenExpiresAt", true);
        ps6Var.m8493l("refreshRecovery", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        a74 a74VarM3837z = fy5.m3837z(yd9.f41724a);
        a74 a74VarM3837z2 = fy5.m3837z(l52.f19146a);
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{hl8Var, ny0.f24549a, a74VarM3837z, a74VarM3837z2, fy5.m3837z(ru4Var), fy5.m3837z(hl8Var), fy5.m3837z(ru4Var), fy5.m3837z(hk7.f12952a)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        Object obj = null;
        boolean z = true;
        int i = 0;
        boolean zMo2679y = false;
        String strMo2668n = null;
        ae9 ae9Var = null;
        n52 n52Var = null;
        Long l = null;
        String str = null;
        Long l2 = null;
        jk7 jk7Var = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    continue;
                case 0:
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                    i |= 1;
                    break;
                case 1:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    ae9Var = (ae9) yi1VarMo2661c.mo2678x(g48Var, 2, yd9.f41724a, ae9Var);
                    i |= 4;
                    break;
                case 3:
                    n52Var = (n52) yi1VarMo2661c.mo2678x(g48Var, 3, l52.f19146a, n52Var);
                    i |= 8;
                    break;
                case 4:
                    l = (Long) yi1VarMo2661c.mo2678x(g48Var, 4, ru4.f31152a, l);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 5, hl8.f12990a, str);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    l2 = (Long) yi1VarMo2661c.mo2678x(g48Var, 6, ru4.f31152a, l2);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    jk7Var = (jk7) yi1VarMo2661c.mo2678x(g48Var, 7, hk7.f12952a, jk7Var);
                    i |= 128;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return obj;
            }
            obj = null;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new md4(i, strMo2668n, zMo2679y, ae9Var, n52Var, l, str, l2, jk7Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        md4 md4Var = (md4) obj;
        md4Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = md4Var.f22065a;
        jk7 jk7Var = md4Var.f22072h;
        Long l = md4Var.f22071g;
        String str2 = md4Var.f22070f;
        Long l2 = md4Var.f22069e;
        n52 n52Var = md4Var.f22068d;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo159n(g48Var, 1, md4Var.f22066b);
        zi1VarMo148c.mo134B(g48Var, 2, yd9.f41724a, md4Var.f22067c);
        if (zi1VarMo148c.mo151f(g48Var) || n52Var != null) {
            zi1VarMo148c.mo134B(g48Var, 3, l52.f19146a, n52Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l2 != null) {
            zi1VarMo148c.mo134B(g48Var, 4, ru4.f31152a, l2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 5, hl8.f12990a, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 6, ru4.f31152a, l);
        }
        if (zi1VarMo148c.mo151f(g48Var) || jk7Var != null) {
            zi1VarMo148c.mo134B(g48Var, 7, hk7.f12952a, jk7Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
