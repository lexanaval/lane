package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bd4 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final bd4 f2505a;
    private static final g48 descriptor;

    static {
        bd4 bd4Var = new bd4();
        f2505a = bd4Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.LaneSearchResultItem", bd4Var, 7);
        ps6Var.m8493l("type", false);
        ps6Var.m8493l("track", true);
        ps6Var.m8493l("artist", true);
        ps6Var.m8493l("platform", true);
        ps6Var.m8493l("album", true);
        ps6Var.m8493l("playlist", true);
        ps6Var.m8493l("isTopResult", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, fy5.m3837z(h39.f12127a), fy5.m3837z(m60.f20930b), fy5.m3837z(hl8Var), fy5.m3837z(ua4.f35339a), fy5.m3837z(uc4.f35411a), ny0.f24549a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        boolean zMo2679y = false;
        String strMo2668n = null;
        j39 j39Var = null;
        fb4 fb4Var = null;
        String str = null;
        wa4 wa4Var = null;
        wc4 wc4Var = null;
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
                    j39Var = (j39) yi1VarMo2661c.mo2678x(g48Var, 1, h39.f12127a, j39Var);
                    i |= 2;
                    break;
                case 2:
                    fb4Var = (fb4) yi1VarMo2661c.mo2678x(g48Var, 2, m60.f20930b, fb4Var);
                    i |= 4;
                    break;
                case 3:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 3, hl8.f12990a, str);
                    i |= 8;
                    break;
                case 4:
                    wa4Var = (wa4) yi1VarMo2661c.mo2678x(g48Var, 4, ua4.f35339a, wa4Var);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    wc4Var = (wc4) yi1VarMo2661c.mo2678x(g48Var, 5, uc4.f35411a, wc4Var);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 6);
                    i |= 64;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new dd4(i, strMo2668n, j39Var, fb4Var, str, wa4Var, wc4Var, zMo2679y);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        dd4 dd4Var = (dd4) obj;
        dd4Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = dd4Var.f5916a;
        boolean z = dd4Var.f5922g;
        wc4 wc4Var = dd4Var.f5921f;
        wa4 wa4Var = dd4Var.f5920e;
        String str2 = dd4Var.f5919d;
        fb4 fb4Var = dd4Var.f5918c;
        j39 j39Var = dd4Var.f5917b;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        if (zi1VarMo148c.mo151f(g48Var) || j39Var != null) {
            zi1VarMo148c.mo134B(g48Var, 1, h39.f12127a, j39Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || fb4Var != null) {
            zi1VarMo148c.mo134B(g48Var, 2, m60.f20930b, fb4Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 3, hl8.f12990a, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || wa4Var != null) {
            zi1VarMo148c.mo134B(g48Var, 4, ua4.f35339a, wa4Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || wc4Var != null) {
            zi1VarMo148c.mo134B(g48Var, 5, uc4.f35411a, wc4Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z) {
            zi1VarMo148c.mo159n(g48Var, 6, z);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
