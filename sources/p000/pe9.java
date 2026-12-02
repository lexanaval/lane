package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pe9 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final pe9 f27205a;
    private static final g48 descriptor;

    static {
        pe9 pe9Var = new pe9();
        f27205a = pe9Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.UserInfo", pe9Var, 15);
        ps6Var.m8493l("displayedName", false);
        ps6Var.m8493l("premiumExpiresIn", false);
        ps6Var.m8493l("userName", false);
        ps6Var.m8493l("platform", true);
        ps6Var.m8493l("avatarUrl", false);
        ps6Var.m8493l("headerUrl", true);
        ps6Var.m8493l("laneId", false);
        ps6Var.m8493l("statusTrack", true);
        ps6Var.m8493l("statusTrackId", true);
        ps6Var.m8493l("publicPlaylists", false);
        ps6Var.m8493l("followersCount", true);
        ps6Var.m8493l("followingCount", true);
        ps6Var.m8493l("isFollowing", true);
        ps6Var.m8493l("statusText", true);
        ps6Var.m8493l("privacySettings", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = re9.f30382q;
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{hl8Var, ru4Var, hl8Var, hl8Var, hl8Var, fy5.m3837z(hl8Var), hl8Var, fy5.m3837z(h39.f12127a), fy5.m3837z(hl8Var), kf4VarArr[9].getValue(), ru4Var, ru4Var, ny0.f24549a, fy5.m3837z(hl8Var), ye9.f41781a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = re9.f30382q;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        long jMo2657D3 = 0;
        af9 af9Var = null;
        String str = null;
        List list = null;
        String str2 = null;
        boolean z = true;
        String str3 = null;
        j39 j39Var = null;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        String strMo2668n5 = null;
        boolean zMo2679y = false;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    strMo2668n = strMo2668n;
                    z = false;
                    strMo2668n = strMo2668n;
                    break;
                case 0:
                    i |= 1;
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                    z = z;
                    break;
                case 1:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 1);
                    i |= 2;
                    z = z;
                    break;
                case 2:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i |= 4;
                    z = z;
                    break;
                case 3:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 3);
                    i |= 8;
                    z = z;
                    break;
                case 4:
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 4);
                    i |= 16;
                    z = z;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    str3 = (String) yi1VarMo2661c.mo2678x(g48Var, 5, hl8.f12990a, str3);
                    i |= 32;
                    z = z;
                    strMo2668n = strMo2668n;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    strMo2668n5 = yi1VarMo2661c.mo2668n(g48Var, 6);
                    i |= 64;
                    z = z;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    j39Var = (j39) yi1VarMo2661c.mo2678x(g48Var, 7, h39.f12127a, j39Var);
                    i |= 128;
                    z = z;
                    strMo2668n = strMo2668n;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 8, hl8.f12990a, str2);
                    i |= 256;
                    z = z;
                    strMo2668n = strMo2668n;
                    break;
                case 9:
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 9, (a74) kf4VarArr[9].getValue(), list);
                    i |= 512;
                    z = z;
                    strMo2668n = strMo2668n;
                    break;
                case 10:
                    jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 10);
                    i |= 1024;
                    z = z;
                    break;
                case 11:
                    jMo2657D3 = yi1VarMo2661c.mo2657D(g48Var, 11);
                    i |= 2048;
                    z = z;
                    break;
                case 12:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 12);
                    i |= 4096;
                    z = z;
                    break;
                case 13:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 13, hl8.f12990a, str);
                    i |= 8192;
                    z = z;
                    strMo2668n = strMo2668n;
                    break;
                case 14:
                    af9Var = (af9) yi1VarMo2661c.mo2672r(g48Var, 14, ye9.f41781a, af9Var);
                    i |= 16384;
                    z = z;
                    strMo2668n = strMo2668n;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new re9(i, strMo2668n, jMo2657D, strMo2668n2, strMo2668n3, strMo2668n4, str3, strMo2668n5, j39Var, str2, list, jMo2657D2, jMo2657D3, zMo2679y, str, af9Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        af9 af9Var;
        re9 re9Var = (re9) obj;
        re9Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = re9.f30382q;
        String str = re9Var.f30383a;
        af9 af9Var2 = re9Var.f30397o;
        String str2 = re9Var.f30396n;
        boolean z = re9Var.f30395m;
        long j = re9Var.f30394l;
        long j2 = re9Var.f30393k;
        String str3 = re9Var.f30391i;
        j39 j39Var = re9Var.f30390h;
        String str4 = re9Var.f30388f;
        String str5 = re9Var.f30386d;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo155j(g48Var, 1, re9Var.f30384b);
        zi1VarMo148c.mo170y(g48Var, 2, re9Var.f30385c);
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str5, "Lane")) {
            zi1VarMo148c.mo170y(g48Var, 3, str5);
        }
        zi1VarMo148c.mo170y(g48Var, 4, re9Var.f30387e);
        if (zi1VarMo148c.mo151f(g48Var) || str4 != null) {
            zi1VarMo148c.mo134B(g48Var, 5, hl8.f12990a, str4);
        }
        zi1VarMo148c.mo170y(g48Var, 6, re9Var.f30389g);
        if (zi1VarMo148c.mo151f(g48Var) || j39Var != null) {
            zi1VarMo148c.mo134B(g48Var, 7, h39.f12127a, j39Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str3 != null) {
            zi1VarMo148c.mo134B(g48Var, 8, hl8.f12990a, str3);
        }
        zi1VarMo148c.mo161p(g48Var, 9, (a74) kf4VarArr[9].getValue(), re9Var.f30392j);
        if (zi1VarMo148c.mo151f(g48Var) || j2 != 0) {
            zi1VarMo148c.mo155j(g48Var, 10, j2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j != 0) {
            zi1VarMo148c.mo155j(g48Var, 11, j);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z) {
            zi1VarMo148c.mo159n(g48Var, 12, z);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 13, hl8.f12990a, str2);
        }
        if (!zi1VarMo148c.mo151f(g48Var)) {
            af9Var = af9Var2;
            if (!z14.m12812k(af9Var, new af9())) {
            }
            zi1VarMo148c.mo146a(g48Var);
        }
        af9Var = af9Var2;
        zi1VarMo148c.mo161p(g48Var, 14, ye9.f41781a, af9Var);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
