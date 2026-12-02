package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u69 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final u69 f35220a;
    private static final g48 descriptor;

    static {
        u69 u69Var = new u69();
        f35220a = u69Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.TrackStreamingResult", u69Var, 12);
        ps6Var.m8493l("url", false);
        ps6Var.m8493l("trackId", false);
        ps6Var.m8493l("playbackToken", true);
        ps6Var.m8493l("ttl", false);
        ps6Var.m8493l("integratedLufs", true);
        ps6Var.m8493l("truePeakDbtp", true);
        ps6Var.m8493l("audioVersion", true);
        ps6Var.m8493l("delivery", true);
        ps6Var.m8493l("fallbackUrl", true);
        ps6Var.m8493l("quality", true);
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
        a74 a74VarM3837z6 = fy5.m3837z(hl8Var);
        ny0 ny0Var = ny0.f24549a;
        return new a74[]{hl8Var, hl8Var, hl8Var, ru4.f31152a, a74VarM3837z, a74VarM3837z2, a74VarM3837z3, a74VarM3837z4, a74VarM3837z5, a74VarM3837z6, ny0Var, ny0Var};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        long jMo2657D = 0;
        String str = null;
        String str2 = null;
        boolean z = true;
        String str3 = null;
        q90 q90Var = null;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        Double d = null;
        Double d2 = null;
        boolean zMo2679y = false;
        boolean zMo2679y2 = false;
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
                    continue;
                case 2:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i |= 4;
                    continue;
                case 3:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 3);
                    i |= 8;
                    continue;
                case 4:
                    d = (Double) yi1VarMo2661c.mo2678x(g48Var, 4, ra2.f30197a, d);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    d2 = (Double) yi1VarMo2661c.mo2678x(g48Var, 5, ra2.f30197a, d2);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    str3 = (String) yi1VarMo2661c.mo2678x(g48Var, 6, hl8.f12990a, str3);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    q90Var = (q90) yi1VarMo2661c.mo2678x(g48Var, 7, o90.f25013a, q90Var);
                    i |= 128;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 8, hl8.f12990a, str2);
                    i |= 256;
                    break;
                case 9:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 9, hl8.f12990a, str);
                    i |= 512;
                    break;
                case 10:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 10);
                    i |= 1024;
                    continue;
                case 11:
                    zMo2679y2 = yi1VarMo2661c.mo2679y(g48Var, 11);
                    i |= 2048;
                    continue;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
            z = z;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new w69(i, strMo2668n, strMo2668n2, strMo2668n3, jMo2657D, d, d2, str3, q90Var, str2, str, zMo2679y, zMo2679y2);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b6  */
    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        w69 w69Var = (w69) obj;
        w69Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = w69Var.f38305a;
        boolean z = w69Var.f38316l;
        boolean z2 = w69Var.f38315k;
        String str2 = w69Var.f38313i;
        q90 q90Var = w69Var.f38312h;
        String str3 = w69Var.f38311g;
        Double d = w69Var.f38310f;
        Double d2 = w69Var.f38309e;
        String str4 = w69Var.f38307c;
        String str5 = w69Var.f38314j;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, w69Var.f38306b);
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str4, "")) {
            zi1VarMo148c.mo170y(g48Var, 2, str4);
        }
        zi1VarMo148c.mo155j(g48Var, 3, w69Var.f38308d);
        if (zi1VarMo148c.mo151f(g48Var) || d2 != null) {
            zi1VarMo148c.mo134B(g48Var, 4, ra2.f30197a, d2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || d != null) {
            zi1VarMo148c.mo134B(g48Var, 5, ra2.f30197a, d);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str3 != null) {
            zi1VarMo148c.mo134B(g48Var, 6, hl8.f12990a, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || q90Var != null) {
            zi1VarMo148c.mo134B(g48Var, 7, o90.f25013a, q90Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 8, hl8.f12990a, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str5 != null) {
            zi1VarMo148c.mo134B(g48Var, 9, hl8.f12990a, str5);
        }
        if (zi1VarMo148c.mo151f(g48Var)) {
            zi1VarMo148c.mo159n(g48Var, 10, z2);
        } else {
            if (z2 != (z14.m12812k(str5, "flac") || z14.m12812k(str5, "320"))) {
                zi1VarMo148c.mo159n(g48Var, 10, z2);
            }
        }
        if (zi1VarMo148c.mo151f(g48Var) || z) {
            zi1VarMo148c.mo159n(g48Var, 11, z);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
