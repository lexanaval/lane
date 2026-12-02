package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z62 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final z62 f42961a;
    private static final g48 descriptor;

    static {
        z62 z62Var = new z62();
        f42961a = z62Var;
        ps6 ps6Var = new ps6("com.skiy.lane.diagnostics.DiagnosticTlsDetails", z62Var, 11);
        ps6Var.m8493l("version", true);
        ps6Var.m8493l("backend", true);
        ps6Var.m8493l("backendVersion", true);
        ps6Var.m8493l("curlVersion", true);
        ps6Var.m8493l("libraryCode", true);
        ps6Var.m8493l("verifyResult", true);
        ps6Var.m8493l("certificateFlags", true);
        ps6Var.m8493l("osError", true);
        ps6Var.m8493l("protocol", true);
        ps6Var.m8493l("cipher", true);
        ps6Var.m8493l("caState", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        v04 v04Var = v04.f36362a;
        a74 a74VarM3837z = fy5.m3837z(v04Var);
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{v04Var, a74VarM3837z, fy5.m3837z(ru4Var), fy5.m3837z(v04Var), fy5.m3837z(v04Var), fy5.m3837z(ru4Var), fy5.m3837z(ru4Var), fy5.m3837z(v04Var), fy5.m3837z(v04Var), fy5.m3837z(v04Var), fy5.m3837z(v04Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        Integer num = null;
        Integer num2 = null;
        boolean z = true;
        Integer num3 = null;
        int i = 0;
        int iMo2673s = 0;
        Integer num4 = null;
        Long l = null;
        Integer num5 = null;
        Integer num6 = null;
        Long l2 = null;
        Long l3 = null;
        Integer num7 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    continue;
                case 0:
                    iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 0);
                    i |= 1;
                    break;
                case 1:
                    num4 = (Integer) yi1VarMo2661c.mo2678x(g48Var, 1, v04.f36362a, num4);
                    i |= 2;
                    break;
                case 2:
                    l = (Long) yi1VarMo2661c.mo2678x(g48Var, 2, ru4.f31152a, l);
                    i |= 4;
                    break;
                case 3:
                    num5 = (Integer) yi1VarMo2661c.mo2678x(g48Var, 3, v04.f36362a, num5);
                    i |= 8;
                    break;
                case 4:
                    num6 = (Integer) yi1VarMo2661c.mo2678x(g48Var, 4, v04.f36362a, num6);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    l2 = (Long) yi1VarMo2661c.mo2678x(g48Var, 5, ru4.f31152a, l2);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    l3 = (Long) yi1VarMo2661c.mo2678x(g48Var, 6, ru4.f31152a, l3);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    num7 = (Integer) yi1VarMo2661c.mo2678x(g48Var, 7, v04.f36362a, num7);
                    i |= 128;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    num3 = (Integer) yi1VarMo2661c.mo2678x(g48Var, 8, v04.f36362a, num3);
                    i |= 256;
                    break;
                case 9:
                    num2 = (Integer) yi1VarMo2661c.mo2678x(g48Var, 9, v04.f36362a, num2);
                    i |= 512;
                    break;
                case 10:
                    num = (Integer) yi1VarMo2661c.mo2678x(g48Var, 10, v04.f36362a, num);
                    i |= 1024;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
            z = z;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new b72(i, iMo2673s, num4, l, num5, num6, l2, l3, num7, num3, num2, num);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        b72 b72Var = (b72) obj;
        b72Var.getClass();
        Integer num = b72Var.f2210k;
        Integer num2 = b72Var.f2209j;
        Integer num3 = b72Var.f2208i;
        Integer num4 = b72Var.f2207h;
        Long l = b72Var.f2206g;
        Long l2 = b72Var.f2205f;
        Integer num5 = b72Var.f2204e;
        Integer num6 = b72Var.f2203d;
        Long l3 = b72Var.f2202c;
        Integer num7 = b72Var.f2201b;
        int i = b72Var.f2200a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        if (zi1VarMo148c.mo151f(g48Var) || i != 1) {
            zi1VarMo148c.mo169x(0, i, g48Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || num7 != null) {
            zi1VarMo148c.mo134B(g48Var, 1, v04.f36362a, num7);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l3 != null) {
            zi1VarMo148c.mo134B(g48Var, 2, ru4.f31152a, l3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || num6 != null) {
            zi1VarMo148c.mo134B(g48Var, 3, v04.f36362a, num6);
        }
        if (zi1VarMo148c.mo151f(g48Var) || num5 != null) {
            zi1VarMo148c.mo134B(g48Var, 4, v04.f36362a, num5);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l2 != null) {
            zi1VarMo148c.mo134B(g48Var, 5, ru4.f31152a, l2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 6, ru4.f31152a, l);
        }
        if (zi1VarMo148c.mo151f(g48Var) || num4 != null) {
            zi1VarMo148c.mo134B(g48Var, 7, v04.f36362a, num4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || num3 != null) {
            zi1VarMo148c.mo134B(g48Var, 8, v04.f36362a, num3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || num2 != null) {
            zi1VarMo148c.mo134B(g48Var, 9, v04.f36362a, num2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || num != null) {
            zi1VarMo148c.mo134B(g48Var, 10, v04.f36362a, num);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
