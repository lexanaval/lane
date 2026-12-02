package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q06 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final q06 f28188a;
    private static final g48 descriptor;

    static {
        q06 q06Var = new q06();
        f28188a = q06Var;
        ps6 ps6Var = new ps6("verified_listen", q06Var, 9);
        ps6Var.m8493l("eventId", false);
        ps6Var.m8493l("sessionId", false);
        ps6Var.m8493l("occurredAt", false);
        ps6Var.m8493l("trackId", false);
        ps6Var.m8493l("playbackToken", false);
        ps6Var.m8493l("tokenReceivedAtMs", true);
        ps6Var.m8493l("firstAttemptAtMs", true);
        ps6Var.m8493l("apiOrigin", true);
        ps6Var.m8493l("retryNotBeforeMs", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{hl8Var, hl8Var, ru4Var, hl8Var, hl8Var, fy5.m3837z(ru4Var), fy5.m3837z(ru4Var), fy5.m3837z(hl8Var), fy5.m3837z(ru4Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        long jMo2657D = 0;
        Long l = null;
        boolean z = true;
        Long l2 = null;
        String str = null;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        Long l3 = null;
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
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    l3 = (Long) yi1VarMo2661c.mo2678x(g48Var, 5, ru4.f31152a, l3);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    l2 = (Long) yi1VarMo2661c.mo2678x(g48Var, 6, ru4.f31152a, l2);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 7, hl8.f12990a, str);
                    i |= 128;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    l = (Long) yi1VarMo2661c.mo2678x(g48Var, 8, ru4.f31152a, l);
                    i |= 256;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new s06(i, strMo2668n, strMo2668n2, jMo2657D, strMo2668n3, strMo2668n4, l3, l2, str, l);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        s06 s06Var = (s06) obj;
        s06Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = s06Var.f31384a;
        Long l = s06Var.f31392i;
        String str2 = s06Var.f31391h;
        Long l2 = s06Var.f31390g;
        Long l3 = s06Var.f31389f;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, s06Var.f31385b);
        zi1VarMo148c.mo155j(g48Var, 2, s06Var.f31386c);
        zi1VarMo148c.mo170y(g48Var, 3, s06Var.f31387d);
        zi1VarMo148c.mo170y(g48Var, 4, s06Var.f31388e);
        if (zi1VarMo148c.mo151f(g48Var) || l3 != null) {
            zi1VarMo148c.mo134B(g48Var, 5, ru4.f31152a, l3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l2 != null) {
            zi1VarMo148c.mo134B(g48Var, 6, ru4.f31152a, l2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 7, hl8.f12990a, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 8, ru4.f31152a, l);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
