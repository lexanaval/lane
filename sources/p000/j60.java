package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j60 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final j60 f15758a;
    private static final g48 descriptor;

    static {
        j60 j60Var = new j60();
        f15758a = j60Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.ArtistSearchTrack", j60Var, 7);
        ps6Var.m8493l("trackId", false);
        ps6Var.m8493l("title", false);
        ps6Var.m8493l("coverUrl", false);
        ps6Var.m8493l("artistsDisplayedName", false);
        ps6Var.m8493l("platform", false);
        ps6Var.m8493l("albumId", true);
        ps6Var.m8493l("albumName", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, hl8Var, hl8Var, hl8Var, fy5.m3837z(hl8Var), fy5.m3837z(hl8Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        String strMo2668n5 = null;
        String str = null;
        String str2 = null;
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
                    strMo2668n5 = yi1VarMo2661c.mo2668n(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 5, hl8.f12990a, str);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 6, hl8.f12990a, str2);
                    i |= 64;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new l60(i, strMo2668n, strMo2668n2, strMo2668n3, strMo2668n4, strMo2668n5, str, str2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        l60 l60Var = (l60) obj;
        l60Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = l60Var.f19190a;
        String str2 = l60Var.f19196g;
        String str3 = l60Var.f19195f;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, l60Var.f19191b);
        zi1VarMo148c.mo170y(g48Var, 2, l60Var.f19192c);
        zi1VarMo148c.mo170y(g48Var, 3, l60Var.f19193d);
        zi1VarMo148c.mo170y(g48Var, 4, l60Var.f19194e);
        if (zi1VarMo148c.mo151f(g48Var) || str3 != null) {
            zi1VarMo148c.mo134B(g48Var, 5, hl8.f12990a, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 6, hl8.f12990a, str2);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
