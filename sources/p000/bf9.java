package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bf9 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final bf9 f2591a;
    private static final g48 descriptor;

    static {
        bf9 bf9Var = new bf9();
        f2591a = bf9Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.UserProfile", bf9Var, 17);
        ps6Var.m8493l("displayedName", false);
        ps6Var.m8493l("userName", false);
        ps6Var.m8493l("avatarUrl", false);
        ps6Var.m8493l("laneId", false);
        ps6Var.m8493l("headerUrl", true);
        ps6Var.m8493l("statusTrack", true);
        ps6Var.m8493l("publicPlaylists", true);
        ps6Var.m8493l("followersCount", true);
        ps6Var.m8493l("followingCount", true);
        ps6Var.m8493l("isFollowing", true);
        ps6Var.m8493l("isSelf", true);
        ps6Var.m8493l("isPremium", true);
        ps6Var.m8493l("equippedBadgeInstanceId", true);
        ps6Var.m8493l("statusText", true);
        ps6Var.m8493l("presence", true);
        ps6Var.m8493l("verified", true);
        ps6Var.m8493l("premiumExpiresIn", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = df9.f6068r;
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        ny0 ny0Var = ny0.f24549a;
        return new a74[]{hl8Var, hl8Var, hl8Var, hl8Var, fy5.m3837z(hl8Var), fy5.m3837z(h39.f12127a), kf4VarArr[6].getValue(), ru4Var, ru4Var, ny0Var, ny0Var, ny0Var, fy5.m3837z(hl8Var), fy5.m3837z(hl8Var), fy5.m3837z(se9.f32188a), ny0Var, fy5.m3837z(ru4Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        kf4[] kf4VarArr;
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr2 = df9.f6068r;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        Long l = null;
        ue9 ue9Var = null;
        String str = null;
        boolean z = true;
        List list = null;
        String str2 = null;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        String str3 = null;
        j39 j39Var = null;
        boolean zMo2679y = false;
        boolean zMo2679y2 = false;
        boolean zMo2679y3 = false;
        boolean zMo2679y4 = false;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    break;
                case 0:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                    i |= 1;
                    kf4VarArr2 = kf4VarArr;
                    z = z;
                    break;
                case 1:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 1);
                    i |= 2;
                    kf4VarArr2 = kf4VarArr2;
                    break;
                case 2:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i |= 4;
                    kf4VarArr2 = kf4VarArr2;
                    break;
                case 3:
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 3);
                    i |= 8;
                    kf4VarArr2 = kf4VarArr2;
                    break;
                case 4:
                    kf4VarArr = kf4VarArr2;
                    str3 = (String) yi1VarMo2661c.mo2678x(g48Var, 4, hl8.f12990a, str3);
                    i |= 16;
                    kf4VarArr2 = kf4VarArr;
                    z = z;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    kf4VarArr = kf4VarArr2;
                    j39Var = (j39) yi1VarMo2661c.mo2678x(g48Var, 5, h39.f12127a, j39Var);
                    i |= 32;
                    kf4VarArr2 = kf4VarArr;
                    z = z;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    kf4VarArr = kf4VarArr2;
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 6, (a74) kf4VarArr[6].getValue(), list);
                    i |= 64;
                    kf4VarArr2 = kf4VarArr;
                    z = z;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 7);
                    i |= 128;
                    kf4VarArr2 = kf4VarArr2;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 8);
                    i |= 256;
                    kf4VarArr2 = kf4VarArr2;
                    break;
                case 9:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 9);
                    i |= 512;
                    kf4VarArr2 = kf4VarArr2;
                    break;
                case 10:
                    zMo2679y2 = yi1VarMo2661c.mo2679y(g48Var, 10);
                    i |= 1024;
                    kf4VarArr2 = kf4VarArr2;
                    break;
                case 11:
                    zMo2679y3 = yi1VarMo2661c.mo2679y(g48Var, 11);
                    i |= 2048;
                    kf4VarArr2 = kf4VarArr2;
                    break;
                case 12:
                    kf4VarArr = kf4VarArr2;
                    str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 12, hl8.f12990a, str2);
                    i |= 4096;
                    kf4VarArr2 = kf4VarArr;
                    z = z;
                    break;
                case 13:
                    kf4VarArr = kf4VarArr2;
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 13, hl8.f12990a, str);
                    i |= 8192;
                    kf4VarArr2 = kf4VarArr;
                    z = z;
                    break;
                case 14:
                    kf4VarArr = kf4VarArr2;
                    ue9Var = (ue9) yi1VarMo2661c.mo2678x(g48Var, 14, se9.f32188a, ue9Var);
                    i |= 16384;
                    kf4VarArr2 = kf4VarArr;
                    z = z;
                    break;
                case 15:
                    zMo2679y4 = yi1VarMo2661c.mo2679y(g48Var, 15);
                    i |= 32768;
                    kf4VarArr2 = kf4VarArr2;
                    break;
                case 16:
                    kf4VarArr = kf4VarArr2;
                    l = (Long) yi1VarMo2661c.mo2678x(g48Var, 16, ru4.f31152a, l);
                    i |= 65536;
                    kf4VarArr2 = kf4VarArr;
                    z = z;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new df9(i, strMo2668n, strMo2668n2, strMo2668n3, strMo2668n4, str3, j39Var, list, jMo2657D, jMo2657D2, zMo2679y, zMo2679y2, zMo2679y3, str2, str, ue9Var, zMo2679y4, l);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        df9 df9Var = (df9) obj;
        df9Var.getClass();
        Long l = df9Var.f6085q;
        boolean z = df9Var.f6084p;
        ue9 ue9Var = df9Var.f6083o;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = df9.f6068r;
        String str = df9Var.f6069a;
        String str2 = df9Var.f6082n;
        String str3 = df9Var.f6081m;
        boolean z2 = df9Var.f6080l;
        boolean z3 = df9Var.f6079k;
        boolean z4 = df9Var.f6078j;
        long j = df9Var.f6077i;
        long j2 = df9Var.f6076h;
        List list = df9Var.f6075g;
        j39 j39Var = df9Var.f6074f;
        String str4 = df9Var.f6073e;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, df9Var.f6070b);
        zi1VarMo148c.mo170y(g48Var, 2, df9Var.f6071c);
        zi1VarMo148c.mo170y(g48Var, 3, df9Var.f6072d);
        if (zi1VarMo148c.mo151f(g48Var) || str4 != null) {
            zi1VarMo148c.mo134B(g48Var, 4, hl8.f12990a, str4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j39Var != null) {
            zi1VarMo148c.mo134B(g48Var, 5, h39.f12127a, j39Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list, wn2.f38991i)) {
            zi1VarMo148c.mo161p(g48Var, 6, (a74) kf4VarArr[6].getValue(), list);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j2 != 0) {
            zi1VarMo148c.mo155j(g48Var, 7, j2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j != 0) {
            zi1VarMo148c.mo155j(g48Var, 8, j);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z4) {
            zi1VarMo148c.mo159n(g48Var, 9, z4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z3) {
            zi1VarMo148c.mo159n(g48Var, 10, z3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z2) {
            zi1VarMo148c.mo159n(g48Var, 11, z2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str3 != null) {
            zi1VarMo148c.mo134B(g48Var, 12, hl8.f12990a, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 13, hl8.f12990a, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || ue9Var != null) {
            zi1VarMo148c.mo134B(g48Var, 14, se9.f32188a, ue9Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z) {
            zi1VarMo148c.mo159n(g48Var, 15, z);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 16, ru4.f31152a, l);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
