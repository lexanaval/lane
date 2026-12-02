package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ye9 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final ye9 f41781a;
    private static final g48 descriptor;

    static {
        ye9 ye9Var = new ye9();
        f41781a = ye9Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.UserPrivacySettings", ye9Var, 12);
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
        kf4[] kf4VarArr = af9.f709m;
        a74 a74VarM3837z = fy5.m3837z((a74) kf4VarArr[7].getValue());
        a74 a74VarM3837z2 = fy5.m3837z((a74) kf4VarArr[8].getValue());
        a74 a74VarM3837z3 = fy5.m3837z((a74) kf4VarArr[9].getValue());
        a74 a74VarM3837z4 = fy5.m3837z((a74) kf4VarArr[10].getValue());
        a74 a74VarM3837z5 = fy5.m3837z((a74) kf4VarArr[11].getValue());
        ny0 ny0Var = ny0.f24549a;
        return new a74[]{ny0Var, ny0Var, ny0Var, ny0Var, ny0Var, ny0Var, ny0Var, a74VarM3837z, a74VarM3837z2, a74VarM3837z3, a74VarM3837z4, a74VarM3837z5};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = af9.f709m;
        z37 z37Var = null;
        z37 z37Var2 = null;
        z37 z37Var3 = null;
        z37 z37Var4 = null;
        boolean z = true;
        z37 z37Var5 = null;
        int i = 0;
        boolean zMo2679y = false;
        boolean zMo2679y2 = false;
        boolean zMo2679y3 = false;
        boolean zMo2679y4 = false;
        boolean zMo2679y5 = false;
        boolean zMo2679y6 = false;
        boolean zMo2679y7 = false;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    zMo2679y = zMo2679y;
                    z = false;
                    zMo2679y = zMo2679y;
                    break;
                case 0:
                    i |= 1;
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 0);
                    z = z;
                    break;
                case 1:
                    zMo2679y2 = yi1VarMo2661c.mo2679y(g48Var, 1);
                    i |= 2;
                    z = z;
                    break;
                case 2:
                    zMo2679y3 = yi1VarMo2661c.mo2679y(g48Var, 2);
                    i |= 4;
                    z = z;
                    break;
                case 3:
                    zMo2679y4 = yi1VarMo2661c.mo2679y(g48Var, 3);
                    i |= 8;
                    z = z;
                    break;
                case 4:
                    zMo2679y5 = yi1VarMo2661c.mo2679y(g48Var, 4);
                    i |= 16;
                    z = z;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    zMo2679y6 = yi1VarMo2661c.mo2679y(g48Var, 5);
                    i |= 32;
                    z = z;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    zMo2679y7 = yi1VarMo2661c.mo2679y(g48Var, 6);
                    i |= 64;
                    z = z;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    z37Var5 = (z37) yi1VarMo2661c.mo2678x(g48Var, 7, (a74) kf4VarArr[7].getValue(), z37Var5);
                    i |= 128;
                    z = z;
                    zMo2679y = zMo2679y;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    z37Var4 = (z37) yi1VarMo2661c.mo2678x(g48Var, 8, (a74) kf4VarArr[8].getValue(), z37Var4);
                    i |= 256;
                    z = z;
                    zMo2679y = zMo2679y;
                    break;
                case 9:
                    z37Var3 = (z37) yi1VarMo2661c.mo2678x(g48Var, 9, (a74) kf4VarArr[9].getValue(), z37Var3);
                    i |= 512;
                    z = z;
                    zMo2679y = zMo2679y;
                    break;
                case 10:
                    z37Var2 = (z37) yi1VarMo2661c.mo2678x(g48Var, 10, (a74) kf4VarArr[10].getValue(), z37Var2);
                    i |= 1024;
                    z = z;
                    zMo2679y = zMo2679y;
                    break;
                case 11:
                    z37Var = (z37) yi1VarMo2661c.mo2678x(g48Var, 11, (a74) kf4VarArr[11].getValue(), z37Var);
                    i |= 2048;
                    z = z;
                    zMo2679y = zMo2679y;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new af9(i, zMo2679y, zMo2679y2, zMo2679y3, zMo2679y4, zMo2679y5, zMo2679y6, zMo2679y7, z37Var5, z37Var4, z37Var3, z37Var2, z37Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        af9 af9Var = (af9) obj;
        af9Var.getClass();
        z37 z37Var = af9Var.f721l;
        z37 z37Var2 = af9Var.f720k;
        z37 z37Var3 = af9Var.f719j;
        z37 z37Var4 = af9Var.f718i;
        z37 z37Var5 = af9Var.f717h;
        boolean z = af9Var.f716g;
        boolean z2 = af9Var.f715f;
        boolean z3 = af9Var.f714e;
        boolean z4 = af9Var.f713d;
        boolean z5 = af9Var.f712c;
        boolean z6 = af9Var.f711b;
        boolean z7 = af9Var.f710a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = af9.f709m;
        if (zi1VarMo148c.mo151f(g48Var) || !z7) {
            zi1VarMo148c.mo159n(g48Var, 0, z7);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z6) {
            zi1VarMo148c.mo159n(g48Var, 1, z6);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z5) {
            zi1VarMo148c.mo159n(g48Var, 2, z5);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z4) {
            zi1VarMo148c.mo159n(g48Var, 3, z4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z3) {
            zi1VarMo148c.mo159n(g48Var, 4, z3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z2) {
            zi1VarMo148c.mo159n(g48Var, 5, z2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z) {
            zi1VarMo148c.mo159n(g48Var, 6, z);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z37Var5 != null) {
            zi1VarMo148c.mo134B(g48Var, 7, (a74) kf4VarArr[7].getValue(), z37Var5);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z37Var4 != null) {
            zi1VarMo148c.mo134B(g48Var, 8, (a74) kf4VarArr[8].getValue(), z37Var4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z37Var3 != null) {
            zi1VarMo148c.mo134B(g48Var, 9, (a74) kf4VarArr[9].getValue(), z37Var3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z37Var2 != null) {
            zi1VarMo148c.mo134B(g48Var, 10, (a74) kf4VarArr[10].getValue(), z37Var2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z37Var != null) {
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
