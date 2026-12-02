package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gy6 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final gy6 f11942a;
    private static final g48 descriptor;

    static {
        gy6 gy6Var = new gy6();
        f11942a = gy6Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.PremiumGift", gy6Var, 9);
        ps6Var.m8493l("id", false);
        ps6Var.m8493l("sender", false);
        ps6Var.m8493l("recipientId", false);
        ps6Var.m8493l("plan", false);
        ps6Var.m8493l("message", true);
        ps6Var.m8493l("status", false);
        ps6Var.m8493l("createdAt", false);
        ps6Var.m8493l("claimedAt", true);
        ps6Var.m8493l("premiumExpiresAt", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        a74 a74VarM3837z = fy5.m3837z(hl8Var);
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{hl8Var, pe9.f27205a, hl8Var, hl8Var, a74VarM3837z, hl8Var, ru4Var, fy5.m3837z(ru4Var), fy5.m3837z(ru4Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        Object obj = null;
        Long l = null;
        String strMo2668n = null;
        re9 re9Var = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String str = null;
        String strMo2668n4 = null;
        long jMo2657D = 0;
        int i = 0;
        boolean z = true;
        Long l2 = null;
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
                    re9Var = (re9) yi1VarMo2661c.mo2672r(g48Var, 1, pe9.f27205a, re9Var);
                    i |= 2;
                    break;
                case 2:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 4, hl8.f12990a, str);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 5);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 6);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    l2 = (Long) yi1VarMo2661c.mo2678x(g48Var, 7, ru4.f31152a, l2);
                    i |= 128;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    l = (Long) yi1VarMo2661c.mo2678x(g48Var, 8, ru4.f31152a, l);
                    i |= 256;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return obj;
            }
            obj = null;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new iy6(i, strMo2668n, re9Var, strMo2668n2, strMo2668n3, str, strMo2668n4, jMo2657D, l2, l);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        iy6 iy6Var = (iy6) obj;
        iy6Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = iy6Var.f15372a;
        Long l = iy6Var.f15380i;
        Long l2 = iy6Var.f15379h;
        String str2 = iy6Var.f15376e;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo161p(g48Var, 1, pe9.f27205a, iy6Var.f15373b);
        zi1VarMo148c.mo170y(g48Var, 2, iy6Var.f15374c);
        zi1VarMo148c.mo170y(g48Var, 3, iy6Var.f15375d);
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 4, hl8.f12990a, str2);
        }
        zi1VarMo148c.mo170y(g48Var, 5, iy6Var.f15377f);
        zi1VarMo148c.mo155j(g48Var, 6, iy6Var.f15378g);
        if (zi1VarMo148c.mo151f(g48Var) || l2 != null) {
            zi1VarMo148c.mo134B(g48Var, 7, ru4.f31152a, l2);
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
