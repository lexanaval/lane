package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nd4 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final nd4 f23688a;
    private static final g48 descriptor;

    static {
        nd4 nd4Var = new nd4();
        f23688a = nd4Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.LaneTrackComment", nd4Var, 16);
        ps6Var.m8493l("id", false);
        ps6Var.m8493l("userName", false);
        ps6Var.m8493l("userAvatar", false);
        ps6Var.m8493l("userId", false);
        ps6Var.m8493l("text", false);
        ps6Var.m8493l("likesCount", false);
        ps6Var.m8493l("repliesCount", false);
        ps6Var.m8493l("isLiked", false);
        ps6Var.m8493l("attachment", false);
        ps6Var.m8493l("timestamp", false);
        ps6Var.m8493l("parentId", true);
        ps6Var.m8493l("replyToUserId", true);
        ps6Var.m8493l("replyToUserName", true);
        ps6Var.m8493l("isMyComment", true);
        ps6Var.m8493l("userAppearance", true);
        ps6Var.m8493l("premiumExpiresIn", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        a74 a74VarM3837z = fy5.m3837z(hl8Var);
        a74 a74VarM3837z2 = fy5.m3837z(hl8Var);
        a74 a74VarM3837z3 = fy5.m3837z(hl8Var);
        a74 a74VarM3837z4 = fy5.m3837z(hl8Var);
        a74 a74VarM3837z5 = fy5.m3837z(po5.f27583a);
        a74 a74VarM3837z6 = fy5.m3837z(ru4Var);
        ny0 ny0Var = ny0.f24549a;
        return new a74[]{hl8Var, hl8Var, hl8Var, hl8Var, hl8Var, ru4Var, ru4Var, ny0Var, a74VarM3837z, ru4Var, a74VarM3837z2, a74VarM3837z3, a74VarM3837z4, ny0Var, a74VarM3837z5, a74VarM3837z6};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        long jMo2657D3 = 0;
        ng0 ng0Var = null;
        String str = null;
        String str2 = null;
        Long l = null;
        String str3 = null;
        String str4 = null;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        String strMo2668n5 = null;
        boolean zMo2679y = false;
        boolean z = true;
        boolean zMo2679y2 = false;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    strMo2668n2 = strMo2668n2;
                    z = false;
                    strMo2668n2 = strMo2668n2;
                    break;
                case 0:
                    strMo2668n2 = strMo2668n2;
                    i |= 1;
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                    strMo2668n2 = strMo2668n2;
                    break;
                case 1:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 1);
                    i |= 2;
                    strMo2668n = strMo2668n;
                    break;
                case 2:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i |= 4;
                    strMo2668n = strMo2668n;
                    break;
                case 3:
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 3);
                    i |= 8;
                    strMo2668n = strMo2668n;
                    break;
                case 4:
                    strMo2668n5 = yi1VarMo2661c.mo2668n(g48Var, 4);
                    i |= 16;
                    strMo2668n = strMo2668n;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 5);
                    i |= 32;
                    strMo2668n = strMo2668n;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 6);
                    i |= 64;
                    strMo2668n = strMo2668n;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 7);
                    i |= 128;
                    strMo2668n = strMo2668n;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    str3 = (String) yi1VarMo2661c.mo2678x(g48Var, 8, hl8.f12990a, str3);
                    i |= 256;
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    break;
                case 9:
                    jMo2657D3 = yi1VarMo2661c.mo2657D(g48Var, 9);
                    i |= 512;
                    strMo2668n = strMo2668n;
                    break;
                case 10:
                    str4 = (String) yi1VarMo2661c.mo2678x(g48Var, 10, hl8.f12990a, str4);
                    i |= 1024;
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    break;
                case 11:
                    str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 11, hl8.f12990a, str2);
                    i |= 2048;
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    break;
                case 12:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 12, hl8.f12990a, str);
                    i |= 4096;
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    break;
                case 13:
                    zMo2679y2 = yi1VarMo2661c.mo2679y(g48Var, 13);
                    i |= 8192;
                    strMo2668n = strMo2668n;
                    break;
                case 14:
                    ng0Var = (ng0) yi1VarMo2661c.mo2678x(g48Var, 14, po5.f27583a, ng0Var);
                    i |= 16384;
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    break;
                case 15:
                    l = (Long) yi1VarMo2661c.mo2678x(g48Var, 15, ru4.f31152a, l);
                    i |= 32768;
                    strMo2668n = strMo2668n;
                    strMo2668n2 = strMo2668n2;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new pd4(i, strMo2668n, strMo2668n2, strMo2668n3, strMo2668n4, strMo2668n5, jMo2657D, jMo2657D2, zMo2679y, str3, jMo2657D3, str4, str2, str, zMo2679y2, ng0Var, l);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        pd4 pd4Var = (pd4) obj;
        pd4Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = pd4Var.f27138a;
        Long l = pd4Var.f27153p;
        ng0 ng0Var = pd4Var.f27152o;
        boolean z = pd4Var.f27151n;
        String str2 = pd4Var.f27150m;
        String str3 = pd4Var.f27149l;
        String str4 = pd4Var.f27148k;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, pd4Var.f27139b);
        zi1VarMo148c.mo170y(g48Var, 2, pd4Var.f27140c);
        zi1VarMo148c.mo170y(g48Var, 3, pd4Var.f27141d);
        zi1VarMo148c.mo170y(g48Var, 4, pd4Var.f27142e);
        zi1VarMo148c.mo155j(g48Var, 5, pd4Var.f27143f);
        zi1VarMo148c.mo155j(g48Var, 6, pd4Var.f27144g);
        zi1VarMo148c.mo159n(g48Var, 7, pd4Var.f27145h);
        hl8 hl8Var = hl8.f12990a;
        zi1VarMo148c.mo134B(g48Var, 8, hl8Var, pd4Var.f27146i);
        zi1VarMo148c.mo155j(g48Var, 9, pd4Var.f27147j);
        if (zi1VarMo148c.mo151f(g48Var) || str4 != null) {
            zi1VarMo148c.mo134B(g48Var, 10, hl8Var, str4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str3 != null) {
            zi1VarMo148c.mo134B(g48Var, 11, hl8Var, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 12, hl8Var, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z) {
            zi1VarMo148c.mo159n(g48Var, 13, z);
        }
        if (zi1VarMo148c.mo151f(g48Var) || ng0Var != null) {
            zi1VarMo148c.mo134B(g48Var, 14, po5.f27583a, ng0Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 15, ru4.f31152a, l);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
