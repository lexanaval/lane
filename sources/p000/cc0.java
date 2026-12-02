package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cc0 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final cc0 f4052a;
    private static final g48 descriptor;

    static {
        cc0 cc0Var = new cc0();
        f4052a = cc0Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.AuthRefreshAttempt", cc0Var, 7);
        ps6Var.m8493l("refreshToken", false);
        ps6Var.m8493l("requestId", false);
        ps6Var.m8493l("startedAtMs", true);
        ps6Var.m8493l("deviceId", true);
        ps6Var.m8493l("sessionKey", true);
        ps6Var.m8493l("sessionRevision", true);
        ps6Var.m8493l("refreshRecoveryVersion", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{hl8Var, hl8Var, fy5.m3837z(ru4Var), fy5.m3837z(hl8Var), fy5.m3837z(hl8Var), fy5.m3837z(ru4Var), fy5.m3837z(v04.f36362a)};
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
        Long l = null;
        String str = null;
        String str2 = null;
        Long l2 = null;
        Integer num = null;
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
                    l = (Long) yi1VarMo2661c.mo2678x(g48Var, 2, ru4.f31152a, l);
                    i |= 4;
                    break;
                case 3:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 3, hl8.f12990a, str);
                    i |= 8;
                    break;
                case 4:
                    str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 4, hl8.f12990a, str2);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    l2 = (Long) yi1VarMo2661c.mo2678x(g48Var, 5, ru4.f31152a, l2);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    num = (Integer) yi1VarMo2661c.mo2678x(g48Var, 6, v04.f36362a, num);
                    i |= 64;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new ec0(i, strMo2668n, strMo2668n2, l, str, str2, l2, num);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        ec0 ec0Var = (ec0) obj;
        ec0Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = ec0Var.f7448a;
        Integer num = ec0Var.f7454g;
        Long l = ec0Var.f7453f;
        String str2 = ec0Var.f7452e;
        String str3 = ec0Var.f7451d;
        Long l2 = ec0Var.f7450c;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, ec0Var.f7449b);
        if (zi1VarMo148c.mo151f(g48Var) || l2 != null) {
            zi1VarMo148c.mo134B(g48Var, 2, ru4.f31152a, l2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str3 != null) {
            zi1VarMo148c.mo134B(g48Var, 3, hl8.f12990a, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 4, hl8.f12990a, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 5, ru4.f31152a, l);
        }
        if (zi1VarMo148c.mo151f(g48Var) || num != null) {
            zi1VarMo148c.mo134B(g48Var, 6, v04.f36362a, num);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
