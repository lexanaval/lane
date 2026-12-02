package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q51 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final q51 f28366a;
    private static final g48 descriptor;

    static {
        q51 q51Var = new q51();
        f28366a = q51Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.CachedStreamItem", q51Var, 9);
        ps6Var.m8493l("url", false);
        ps6Var.m8493l("playbackToken", false);
        ps6Var.m8493l("integratedLufs", true);
        ps6Var.m8493l("truePeakDbtp", true);
        ps6Var.m8493l("audioVersion", true);
        ps6Var.m8493l("delivery", true);
        ps6Var.m8493l("fallbackUrl", true);
        ps6Var.m8493l("lossless", true);
        ps6Var.m8493l("playbackCheckpoints", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        ra2 ra2Var = ra2.f30197a;
        a74 a74VarM3837z = fy5.m3837z(ra2Var);
        a74 a74VarM3837z2 = fy5.m3837z(ra2Var);
        a74 a74VarM3837z3 = fy5.m3837z(hl8Var);
        a74 a74VarM3837z4 = fy5.m3837z(o90.f25013a);
        a74 a74VarM3837z5 = fy5.m3837z(hl8Var);
        ny0 ny0Var = ny0.f24549a;
        return new a74[]{hl8Var, hl8Var, a74VarM3837z, a74VarM3837z2, a74VarM3837z3, a74VarM3837z4, a74VarM3837z5, ny0Var, ny0Var};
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
        boolean zMo2679y2 = false;
        String strMo2668n = null;
        String strMo2668n2 = null;
        Double d = null;
        Double d2 = null;
        String str = null;
        q90 q90Var = null;
        String str2 = null;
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
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    d = (Double) yi1VarMo2661c.mo2678x(g48Var, 2, ra2.f30197a, d);
                    i |= 4;
                    break;
                case 3:
                    d2 = (Double) yi1VarMo2661c.mo2678x(g48Var, 3, ra2.f30197a, d2);
                    i |= 8;
                    break;
                case 4:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 4, hl8.f12990a, str);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    q90Var = (q90) yi1VarMo2661c.mo2678x(g48Var, 5, o90.f25013a, q90Var);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 6, hl8.f12990a, str2);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 7);
                    i |= 128;
                    continue;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    zMo2679y2 = yi1VarMo2661c.mo2679y(g48Var, 8);
                    i |= 256;
                    continue;
                default:
                    bf2.m1137g(iMo3317j);
                    return obj;
            }
            obj = null;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new s51(i, strMo2668n, strMo2668n2, d, d2, str, q90Var, str2, zMo2679y, zMo2679y2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        s51 s51Var = (s51) obj;
        s51Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = s51Var.f31591a;
        boolean z = s51Var.f31599i;
        boolean z2 = s51Var.f31598h;
        String str2 = s51Var.f31597g;
        q90 q90Var = s51Var.f31596f;
        String str3 = s51Var.f31595e;
        Double d = s51Var.f31594d;
        Double d2 = s51Var.f31593c;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, s51Var.f31592b);
        if (zi1VarMo148c.mo151f(g48Var) || d2 != null) {
            zi1VarMo148c.mo134B(g48Var, 2, ra2.f30197a, d2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || d != null) {
            zi1VarMo148c.mo134B(g48Var, 3, ra2.f30197a, d);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str3 != null) {
            zi1VarMo148c.mo134B(g48Var, 4, hl8.f12990a, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || q90Var != null) {
            zi1VarMo148c.mo134B(g48Var, 5, o90.f25013a, q90Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 6, hl8.f12990a, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z2) {
            zi1VarMo148c.mo159n(g48Var, 7, z2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z) {
            zi1VarMo148c.mo159n(g48Var, 8, z);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
