package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class se9 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final se9 f32188a;
    private static final g48 descriptor;

    static {
        se9 se9Var = new se9();
        f32188a = se9Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.UserPresenceDto", se9Var, 16);
        ps6Var.m8493l("laneId", false);
        ps6Var.m8493l("isOnline", true);
        ps6Var.m8493l("onlineVisible", true);
        ps6Var.m8493l("activityVisible", true);
        ps6Var.m8493l("lastSeen", true);
        ps6Var.m8493l("trackId", true);
        ps6Var.m8493l("trackTitle", true);
        ps6Var.m8493l("trackArtist", true);
        ps6Var.m8493l("coverUrl", true);
        ps6Var.m8493l("durationMs", true);
        ps6Var.m8493l("positionMs", true);
        ps6Var.m8493l("isPaused", true);
        ps6Var.m8493l("positionUpdatedAt", true);
        ps6Var.m8493l("serverTime", true);
        ps6Var.m8493l("epoch", true);
        ps6Var.m8493l("revision", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        a74 a74VarM3837z = fy5.m3837z(ru4Var);
        a74 a74VarM3837z2 = fy5.m3837z(hl8Var);
        a74 a74VarM3837z3 = fy5.m3837z(hl8Var);
        a74 a74VarM3837z4 = fy5.m3837z(hl8Var);
        a74 a74VarM3837z5 = fy5.m3837z(hl8Var);
        a74 a74VarM3837z6 = fy5.m3837z(ru4Var);
        ny0 ny0Var = ny0.f24549a;
        return new a74[]{hl8Var, ny0Var, ny0Var, ny0Var, a74VarM3837z, a74VarM3837z2, a74VarM3837z3, a74VarM3837z4, a74VarM3837z5, a74VarM3837z6, ru4Var, ny0Var, ru4Var, ru4Var, hl8Var, ru4Var};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        long jMo2657D3 = 0;
        long jMo2657D4 = 0;
        Long l = null;
        boolean z = true;
        String str = null;
        String str2 = null;
        int i = 0;
        String strMo2668n = null;
        boolean zMo2679y = false;
        boolean zMo2679y2 = false;
        boolean zMo2679y3 = false;
        Long l2 = null;
        String str3 = null;
        String str4 = null;
        boolean zMo2679y4 = false;
        String strMo2668n2 = null;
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
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    zMo2679y2 = yi1VarMo2661c.mo2679y(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    zMo2679y3 = yi1VarMo2661c.mo2679y(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    l2 = (Long) yi1VarMo2661c.mo2678x(g48Var, 4, ru4.f31152a, l2);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    str3 = (String) yi1VarMo2661c.mo2678x(g48Var, 5, hl8.f12990a, str3);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    str4 = (String) yi1VarMo2661c.mo2678x(g48Var, 6, hl8.f12990a, str4);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 7, hl8.f12990a, str);
                    i |= 128;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 8, hl8.f12990a, str2);
                    i |= 256;
                    break;
                case 9:
                    l = (Long) yi1VarMo2661c.mo2678x(g48Var, 9, ru4.f31152a, l);
                    i |= 512;
                    break;
                case 10:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 10);
                    i |= 1024;
                    break;
                case 11:
                    zMo2679y4 = yi1VarMo2661c.mo2679y(g48Var, 11);
                    i |= 2048;
                    break;
                case 12:
                    jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 12);
                    i |= 4096;
                    break;
                case 13:
                    jMo2657D3 = yi1VarMo2661c.mo2657D(g48Var, 13);
                    i |= 8192;
                    break;
                case 14:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 14);
                    i |= 16384;
                    break;
                case 15:
                    jMo2657D4 = yi1VarMo2661c.mo2657D(g48Var, 15);
                    i |= 32768;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new ue9(i, strMo2668n, zMo2679y, zMo2679y2, zMo2679y3, l2, str3, str4, str, str2, l, jMo2657D, zMo2679y4, jMo2657D2, jMo2657D3, strMo2668n2, jMo2657D4);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0117  */
    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        String str;
        ue9 ue9Var = (ue9) obj;
        ue9Var.getClass();
        long j = ue9Var.f35584p;
        String str2 = ue9Var.f35583o;
        long j2 = ue9Var.f35582n;
        long j3 = ue9Var.f35581m;
        boolean z = ue9Var.f35580l;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str3 = ue9Var.f35569a;
        long j4 = ue9Var.f35579k;
        Long l = ue9Var.f35578j;
        String str4 = ue9Var.f35577i;
        String str5 = ue9Var.f35576h;
        String str6 = ue9Var.f35575g;
        String str7 = ue9Var.f35574f;
        Long l2 = ue9Var.f35573e;
        boolean z2 = ue9Var.f35572d;
        boolean z3 = ue9Var.f35571c;
        boolean z4 = ue9Var.f35570b;
        zi1VarMo148c.mo170y(g48Var, 0, str3);
        if (zi1VarMo148c.mo151f(g48Var) || z4) {
            zi1VarMo148c.mo159n(g48Var, 1, z4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z3) {
            zi1VarMo148c.mo159n(g48Var, 2, z3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z2) {
            zi1VarMo148c.mo159n(g48Var, 3, z2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l2 != null) {
            zi1VarMo148c.mo134B(g48Var, 4, ru4.f31152a, l2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str7 != null) {
            zi1VarMo148c.mo134B(g48Var, 5, hl8.f12990a, str7);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str6 != null) {
            zi1VarMo148c.mo134B(g48Var, 6, hl8.f12990a, str6);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str5 != null) {
            zi1VarMo148c.mo134B(g48Var, 7, hl8.f12990a, str5);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str4 != null) {
            zi1VarMo148c.mo134B(g48Var, 8, hl8.f12990a, str4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 9, ru4.f31152a, l);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j4 != 0) {
            zi1VarMo148c.mo155j(g48Var, 10, j4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z) {
            zi1VarMo148c.mo159n(g48Var, 11, z);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j3 != 0) {
            zi1VarMo148c.mo155j(g48Var, 12, j3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j2 != 0) {
            zi1VarMo148c.mo155j(g48Var, 13, j2);
        }
        if (!zi1VarMo148c.mo151f(g48Var)) {
            str = str2;
            if (!z14.m12812k(str, "")) {
            }
            if (zi1VarMo148c.mo151f(g48Var) || j != 0) {
                zi1VarMo148c.mo155j(g48Var, 15, j);
            }
            zi1VarMo148c.mo146a(g48Var);
        }
        str = str2;
        zi1VarMo148c.mo170y(g48Var, 14, str);
        if (zi1VarMo148c.mo151f(g48Var)) {
            zi1VarMo148c.mo155j(g48Var, 15, j);
        } else {
            zi1VarMo148c.mo155j(g48Var, 15, j);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
