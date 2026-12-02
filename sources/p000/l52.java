package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l52 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final l52 f19146a;
    private static final g48 descriptor;

    static {
        l52 l52Var = new l52();
        f19146a = l52Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.DeviceSession", l52Var, 12);
        ps6Var.m8493l("sessionId", false);
        ps6Var.m8493l("deviceId", false);
        ps6Var.m8493l("deviceName", false);
        ps6Var.m8493l("platform", false);
        ps6Var.m8493l("osVersion", true);
        ps6Var.m8493l("appVersion", true);
        ps6Var.m8493l("countryCode", false);
        ps6Var.m8493l("createdAt", false);
        ps6Var.m8493l("lastSeenAt", false);
        ps6Var.m8493l("expiresAt", false);
        ps6Var.m8493l("isCurrent", false);
        ps6Var.m8493l("isOnline", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        a74 a74VarM3837z = fy5.m3837z(hl8Var);
        a74 a74VarM3837z2 = fy5.m3837z(hl8Var);
        ru4 ru4Var = ru4.f31152a;
        ny0 ny0Var = ny0.f24549a;
        return new a74[]{hl8Var, hl8Var, hl8Var, hl8Var, a74VarM3837z, a74VarM3837z2, hl8Var, ru4Var, ru4Var, ru4Var, ny0Var, ny0Var};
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
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        String str = null;
        String str2 = null;
        String strMo2668n5 = null;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        long jMo2657D3 = 0;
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
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 3);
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
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    strMo2668n5 = yi1VarMo2661c.mo2668n(g48Var, 6);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 7);
                    i |= 128;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 8);
                    i |= 256;
                    break;
                case 9:
                    jMo2657D3 = yi1VarMo2661c.mo2657D(g48Var, 9);
                    i |= 512;
                    break;
                case 10:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 10);
                    i |= 1024;
                    break;
                case 11:
                    zMo2679y2 = yi1VarMo2661c.mo2679y(g48Var, 11);
                    i |= 2048;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new n52(i, strMo2668n, strMo2668n2, strMo2668n3, strMo2668n4, str, str2, strMo2668n5, jMo2657D, jMo2657D2, jMo2657D3, zMo2679y, zMo2679y2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        n52 n52Var = (n52) obj;
        n52Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = n52Var.f23252a;
        String str2 = n52Var.f23257f;
        String str3 = n52Var.f23256e;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, n52Var.f23253b);
        zi1VarMo148c.mo170y(g48Var, 2, n52Var.f23254c);
        zi1VarMo148c.mo170y(g48Var, 3, n52Var.f23255d);
        if (zi1VarMo148c.mo151f(g48Var) || str3 != null) {
            zi1VarMo148c.mo134B(g48Var, 4, hl8.f12990a, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 5, hl8.f12990a, str2);
        }
        zi1VarMo148c.mo170y(g48Var, 6, n52Var.f23258g);
        zi1VarMo148c.mo155j(g48Var, 7, n52Var.f23259h);
        zi1VarMo148c.mo155j(g48Var, 8, n52Var.f23260i);
        zi1VarMo148c.mo155j(g48Var, 9, n52Var.f23261j);
        zi1VarMo148c.mo159n(g48Var, 10, n52Var.f23262k);
        zi1VarMo148c.mo159n(g48Var, 11, n52Var.f23263l);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
