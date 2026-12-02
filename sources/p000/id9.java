package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class id9 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final id9 f14409a;
    private static final g48 descriptor;

    static {
        id9 id9Var = new id9();
        f14409a = id9Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.UpdatePrivacyRequest", id9Var, 12);
        ps6Var.m8493l("showPlaylists", true);
        ps6Var.m8493l("showFollowers", true);
        ps6Var.m8493l("showFollowing", true);
        ps6Var.m8493l("showOnlineStatus", true);
        ps6Var.m8493l("showListeningActivity", true);
        ps6Var.m8493l("showLastSeen", true);
        ps6Var.m8493l("presenceFriendsOnly", true);
        ps6Var.m8493l("onlineStatusAudience", true);
        ps6Var.m8493l("listeningActivityAudience", true);
        ps6Var.m8493l("publicPlaylistsAudience", true);
        ps6Var.m8493l("followingAudience", true);
        ps6Var.m8493l("followersAudience", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = kd9.f17692m;
        ny0 ny0Var = ny0.f24549a;
        return new a74[]{fy5.m3837z(ny0Var), fy5.m3837z(ny0Var), fy5.m3837z(ny0Var), fy5.m3837z(ny0Var), fy5.m3837z(ny0Var), fy5.m3837z(ny0Var), fy5.m3837z(ny0Var), fy5.m3837z((a74) kf4VarArr[7].getValue()), fy5.m3837z((a74) kf4VarArr[8].getValue()), fy5.m3837z((a74) kf4VarArr[9].getValue()), fy5.m3837z((a74) kf4VarArr[10].getValue()), fy5.m3837z((a74) kf4VarArr[11].getValue())};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = kd9.f17692m;
        z37 z37Var = null;
        z37 z37Var2 = null;
        z37 z37Var3 = null;
        z37 z37Var4 = null;
        boolean z = true;
        z37 z37Var5 = null;
        int i = 0;
        Boolean bool = null;
        Boolean bool2 = null;
        Boolean bool3 = null;
        Boolean bool4 = null;
        Boolean bool5 = null;
        Boolean bool6 = null;
        Boolean bool7 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    z37Var = z37Var;
                    break;
                case 0:
                    bool = (Boolean) yi1VarMo2661c.mo2678x(g48Var, 0, ny0.f24549a, bool);
                    i |= 1;
                    z = z;
                    z37Var = z37Var;
                    break;
                case 1:
                    bool2 = (Boolean) yi1VarMo2661c.mo2678x(g48Var, 1, ny0.f24549a, bool2);
                    i |= 2;
                    z = z;
                    bool = bool;
                    break;
                case 2:
                    bool3 = (Boolean) yi1VarMo2661c.mo2678x(g48Var, 2, ny0.f24549a, bool3);
                    i |= 4;
                    z = z;
                    bool = bool;
                    break;
                case 3:
                    bool4 = (Boolean) yi1VarMo2661c.mo2678x(g48Var, 3, ny0.f24549a, bool4);
                    i |= 8;
                    z = z;
                    bool = bool;
                    break;
                case 4:
                    bool5 = (Boolean) yi1VarMo2661c.mo2678x(g48Var, 4, ny0.f24549a, bool5);
                    i |= 16;
                    z = z;
                    bool = bool;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    bool6 = (Boolean) yi1VarMo2661c.mo2678x(g48Var, 5, ny0.f24549a, bool6);
                    i |= 32;
                    z = z;
                    bool = bool;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    bool7 = (Boolean) yi1VarMo2661c.mo2678x(g48Var, 6, ny0.f24549a, bool7);
                    i |= 64;
                    z = z;
                    bool = bool;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    z37Var5 = (z37) yi1VarMo2661c.mo2678x(g48Var, 7, (a74) kf4VarArr[7].getValue(), z37Var5);
                    i |= 128;
                    z = z;
                    bool = bool;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    z37Var4 = (z37) yi1VarMo2661c.mo2678x(g48Var, 8, (a74) kf4VarArr[8].getValue(), z37Var4);
                    i |= 256;
                    z = z;
                    bool = bool;
                    break;
                case 9:
                    z37Var3 = (z37) yi1VarMo2661c.mo2678x(g48Var, 9, (a74) kf4VarArr[9].getValue(), z37Var3);
                    i |= 512;
                    z = z;
                    bool = bool;
                    break;
                case 10:
                    z37Var2 = (z37) yi1VarMo2661c.mo2678x(g48Var, 10, (a74) kf4VarArr[10].getValue(), z37Var2);
                    i |= 1024;
                    z = z;
                    bool = bool;
                    break;
                case 11:
                    z37Var = (z37) yi1VarMo2661c.mo2678x(g48Var, 11, (a74) kf4VarArr[11].getValue(), z37Var);
                    i |= 2048;
                    z = z;
                    bool = bool;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new kd9(i, bool, bool2, bool3, bool4, bool5, bool6, bool7, z37Var5, z37Var4, z37Var3, z37Var2, z37Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        kd9 kd9Var = (kd9) obj;
        kd9Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = kd9.f17692m;
        Boolean bool = kd9Var.f17693a;
        z37 z37Var = kd9Var.f17704l;
        z37 z37Var2 = kd9Var.f17703k;
        z37 z37Var3 = kd9Var.f17702j;
        z37 z37Var4 = kd9Var.f17701i;
        z37 z37Var5 = kd9Var.f17700h;
        if (bool != null) {
            zi1VarMo148c.mo134B(g48Var, 0, ny0.f24549a, bool);
        }
        Boolean bool2 = kd9Var.f17694b;
        if (bool2 != null) {
            zi1VarMo148c.mo134B(g48Var, 1, ny0.f24549a, bool2);
        }
        Boolean bool3 = kd9Var.f17695c;
        if (bool3 != null) {
            zi1VarMo148c.mo134B(g48Var, 2, ny0.f24549a, bool3);
        }
        Boolean bool4 = kd9Var.f17696d;
        if (bool4 != null) {
            zi1VarMo148c.mo134B(g48Var, 3, ny0.f24549a, bool4);
        }
        Boolean bool5 = kd9Var.f17697e;
        if (bool5 != null) {
            zi1VarMo148c.mo134B(g48Var, 4, ny0.f24549a, bool5);
        }
        Boolean bool6 = kd9Var.f17698f;
        if (bool6 != null) {
            zi1VarMo148c.mo134B(g48Var, 5, ny0.f24549a, bool6);
        }
        Boolean bool7 = kd9Var.f17699g;
        if (bool7 != null) {
            zi1VarMo148c.mo134B(g48Var, 6, ny0.f24549a, bool7);
        }
        if (z37Var5 != null) {
            zi1VarMo148c.mo134B(g48Var, 7, (a74) kf4VarArr[7].getValue(), z37Var5);
        }
        if (z37Var4 != null) {
            zi1VarMo148c.mo134B(g48Var, 8, (a74) kf4VarArr[8].getValue(), z37Var4);
        }
        if (z37Var3 != null) {
            zi1VarMo148c.mo134B(g48Var, 9, (a74) kf4VarArr[9].getValue(), z37Var3);
        }
        if (z37Var2 != null) {
            zi1VarMo148c.mo134B(g48Var, 10, (a74) kf4VarArr[10].getValue(), z37Var2);
        }
        if (z37Var != null) {
            zi1VarMo148c.mo134B(g48Var, 11, (a74) kf4VarArr[11].getValue(), z37Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
