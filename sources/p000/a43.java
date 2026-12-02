package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a43 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final a43 f144a;
    private static final g48 descriptor;

    static {
        a43 a43Var = new a43();
        f144a = a43Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.FriendPresenceDto", a43Var, 14);
        ps6Var.m8493l("laneId", false);
        ps6Var.m8493l("userName", false);
        ps6Var.m8493l("displayedName", false);
        ps6Var.m8493l("avatarUrl", false);
        ps6Var.m8493l("trackId", true);
        ps6Var.m8493l("trackTitle", true);
        ps6Var.m8493l("trackArtist", true);
        ps6Var.m8493l("coverUrl", true);
        ps6Var.m8493l("positionMs", true);
        ps6Var.m8493l("isPaused", true);
        ps6Var.m8493l("lastEventAt", true);
        ps6Var.m8493l("isOnline", true);
        ps6Var.m8493l("premiumExpiresIn", true);
        ps6Var.m8493l("presence", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        a74 a74VarM3837z = fy5.m3837z(hl8Var);
        a74 a74VarM3837z2 = fy5.m3837z(hl8Var);
        a74 a74VarM3837z3 = fy5.m3837z(hl8Var);
        a74 a74VarM3837z4 = fy5.m3837z(hl8Var);
        a74 a74VarM3837z5 = fy5.m3837z(se9.f32188a);
        ru4 ru4Var = ru4.f31152a;
        ny0 ny0Var = ny0.f24549a;
        return new a74[]{hl8Var, hl8Var, hl8Var, hl8Var, a74VarM3837z, a74VarM3837z2, a74VarM3837z3, a74VarM3837z4, ru4Var, ny0Var, ru4Var, ny0Var, ru4Var, a74VarM3837z5};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        Object obj = null;
        ue9 ue9Var = null;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        long jMo2657D3 = 0;
        int i = 0;
        boolean zMo2679y = false;
        boolean zMo2679y2 = false;
        boolean z = true;
        String str4 = null;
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
                    str3 = (String) yi1VarMo2661c.mo2678x(g48Var, 6, hl8.f12990a, str3);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    str4 = (String) yi1VarMo2661c.mo2678x(g48Var, 7, hl8.f12990a, str4);
                    i |= 128;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 8);
                    i |= 256;
                    break;
                case 9:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 9);
                    i |= 512;
                    break;
                case 10:
                    jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 10);
                    i |= 1024;
                    break;
                case 11:
                    zMo2679y2 = yi1VarMo2661c.mo2679y(g48Var, 11);
                    i |= 2048;
                    break;
                case 12:
                    jMo2657D3 = yi1VarMo2661c.mo2657D(g48Var, 12);
                    i |= 4096;
                    break;
                case 13:
                    ue9Var = (ue9) yi1VarMo2661c.mo2678x(g48Var, 13, se9.f32188a, ue9Var);
                    i |= 8192;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return obj;
            }
            obj = null;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new c43(i, strMo2668n, strMo2668n2, strMo2668n3, strMo2668n4, str, str2, str3, str4, jMo2657D, zMo2679y, jMo2657D2, zMo2679y2, jMo2657D3, ue9Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        c43 c43Var = (c43) obj;
        c43Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = c43Var.f3686a;
        ue9 ue9Var = c43Var.f3699n;
        long j = c43Var.f3698m;
        boolean z = c43Var.f3697l;
        long j2 = c43Var.f3696k;
        boolean z2 = c43Var.f3695j;
        long j3 = c43Var.f3694i;
        String str2 = c43Var.f3693h;
        String str3 = c43Var.f3692g;
        String str4 = c43Var.f3691f;
        String str5 = c43Var.f3690e;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, c43Var.f3687b);
        zi1VarMo148c.mo170y(g48Var, 2, c43Var.f3688c);
        zi1VarMo148c.mo170y(g48Var, 3, c43Var.f3689d);
        if (zi1VarMo148c.mo151f(g48Var) || str5 != null) {
            zi1VarMo148c.mo134B(g48Var, 4, hl8.f12990a, str5);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str4 != null) {
            zi1VarMo148c.mo134B(g48Var, 5, hl8.f12990a, str4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str3 != null) {
            zi1VarMo148c.mo134B(g48Var, 6, hl8.f12990a, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 7, hl8.f12990a, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j3 != 0) {
            zi1VarMo148c.mo155j(g48Var, 8, j3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z2) {
            zi1VarMo148c.mo159n(g48Var, 9, z2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j2 != 0) {
            zi1VarMo148c.mo155j(g48Var, 10, j2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z) {
            zi1VarMo148c.mo159n(g48Var, 11, z);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j != 0) {
            zi1VarMo148c.mo155j(g48Var, 12, j);
        }
        if (zi1VarMo148c.mo151f(g48Var) || ue9Var != null) {
            zi1VarMo148c.mo134B(g48Var, 13, se9.f32188a, ue9Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
