package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rc4 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final rc4 f30293a;
    private static final g48 descriptor;

    static {
        rc4 rc4Var = new rc4();
        f30293a = rc4Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.LaneOpenShareItem", rc4Var, 10);
        ps6Var.m8493l("shareContentType", false);
        ps6Var.m8493l("shareItemId", false);
        ps6Var.m8493l("trackName", true);
        ps6Var.m8493l("albumName", true);
        ps6Var.m8493l("playlistName", true);
        ps6Var.m8493l("artistName", true);
        ps6Var.m8493l("shareCoverUrl", true);
        ps6Var.m8493l("userName", true);
        ps6Var.m8493l("userId", true);
        ps6Var.m8493l("userAvatarUrl", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, fy5.m3837z(hl8Var), fy5.m3837z(hl8Var), fy5.m3837z(hl8Var), fy5.m3837z(hl8Var), hl8Var, hl8Var, hl8Var, hl8Var};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        Object obj = null;
        boolean z = true;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        String strMo2668n5 = null;
        String strMo2668n6 = null;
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
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 2, hl8.f12990a, str);
                    i |= 4;
                    break;
                case 3:
                    str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 3, hl8.f12990a, str2);
                    i |= 8;
                    break;
                case 4:
                    str3 = (String) yi1VarMo2661c.mo2678x(g48Var, 4, hl8.f12990a, str3);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    str4 = (String) yi1VarMo2661c.mo2678x(g48Var, 5, hl8.f12990a, str4);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 6);
                    i |= 64;
                    continue;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 7);
                    i |= 128;
                    continue;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    strMo2668n5 = yi1VarMo2661c.mo2668n(g48Var, 8);
                    i |= 256;
                    continue;
                case 9:
                    strMo2668n6 = yi1VarMo2661c.mo2668n(g48Var, 9);
                    i |= 512;
                    continue;
                default:
                    bf2.m1137g(iMo3317j);
                    return obj;
            }
            obj = null;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new tc4(i, strMo2668n, strMo2668n2, str, str2, str3, str4, strMo2668n3, strMo2668n4, strMo2668n5, strMo2668n6);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        tc4 tc4Var = (tc4) obj;
        tc4Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = tc4Var.f33699a;
        String str2 = tc4Var.f33708j;
        String str3 = tc4Var.f33707i;
        String str4 = tc4Var.f33706h;
        String str5 = tc4Var.f33705g;
        String str6 = tc4Var.f33704f;
        String str7 = tc4Var.f33703e;
        String str8 = tc4Var.f33702d;
        String str9 = tc4Var.f33701c;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, tc4Var.f33700b);
        if (zi1VarMo148c.mo151f(g48Var) || str9 != null) {
            zi1VarMo148c.mo134B(g48Var, 2, hl8.f12990a, str9);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str8 != null) {
            zi1VarMo148c.mo134B(g48Var, 3, hl8.f12990a, str8);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str7 != null) {
            zi1VarMo148c.mo134B(g48Var, 4, hl8.f12990a, str7);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str6 != null) {
            zi1VarMo148c.mo134B(g48Var, 5, hl8.f12990a, str6);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str5, "")) {
            zi1VarMo148c.mo170y(g48Var, 6, str5);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str4, "")) {
            zi1VarMo148c.mo170y(g48Var, 7, str4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str3, "")) {
            zi1VarMo148c.mo170y(g48Var, 8, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str2, "")) {
            zi1VarMo148c.mo170y(g48Var, 9, str2);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
