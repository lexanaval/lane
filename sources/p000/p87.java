package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p87 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final p87 f26949a;
    private static final g48 descriptor;

    static {
        p87 p87Var = new p87();
        f26949a = p87Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.ProfilePlaylist", p87Var, 6);
        ps6Var.m8493l("playlistId", true);
        ps6Var.m8493l("playlistImageUrl", true);
        ps6Var.m8493l("playlistName", true);
        ps6Var.m8493l("playlistDescription", true);
        ps6Var.m8493l("kind", true);
        ps6Var.m8493l("platform", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{fy5.m3837z(hl8Var), hl8Var, hl8Var, hl8Var, hl8Var, fy5.m3837z(hl8Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        String str = null;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        String str2 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    break;
                case 0:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 0, hl8.f12990a, str);
                    i |= 1;
                    break;
                case 1:
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 5, hl8.f12990a, str2);
                    i |= 32;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new r87(i, str, strMo2668n, strMo2668n2, strMo2668n3, strMo2668n4, str2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        r87 r87Var = (r87) obj;
        r87Var.getClass();
        String str = r87Var.f30139f;
        String str2 = r87Var.f30138e;
        String str3 = r87Var.f30137d;
        String str4 = r87Var.f30136c;
        String str5 = r87Var.f30135b;
        String str6 = r87Var.f30134a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        if (zi1VarMo148c.mo151f(g48Var) || str6 != null) {
            zi1VarMo148c.mo134B(g48Var, 0, hl8.f12990a, str6);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str5, "")) {
            zi1VarMo148c.mo170y(g48Var, 1, str5);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str4, "")) {
            zi1VarMo148c.mo170y(g48Var, 2, str4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str3, "")) {
            zi1VarMo148c.mo170y(g48Var, 3, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str2, "PLAYLIST")) {
            zi1VarMo148c.mo170y(g48Var, 4, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str != null) {
            zi1VarMo148c.mo134B(g48Var, 5, hl8.f12990a, str);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
