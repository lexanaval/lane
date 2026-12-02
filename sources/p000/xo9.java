package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xo9 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final xo9 f40714a;
    private static final g48 descriptor;

    static {
        xo9 xo9Var = new xo9();
        f40714a = xo9Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.WinterWishAuthor", xo9Var, 6);
        ps6Var.m8493l("laneId", false);
        ps6Var.m8493l("displayedName", false);
        ps6Var.m8493l("userName", false);
        ps6Var.m8493l("avatarUrl", false);
        ps6Var.m8493l("verified", false);
        ps6Var.m8493l("userAppearance", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        a74 a74VarM3837z = fy5.m3837z(po5.f27583a);
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, hl8Var, hl8Var, ny0.f24549a, a74VarM3837z};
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
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        ng0 ng0Var = null;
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
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    ng0Var = (ng0) yi1VarMo2661c.mo2678x(g48Var, 5, po5.f27583a, ng0Var);
                    i |= 32;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new zo9(i, strMo2668n, strMo2668n2, strMo2668n3, strMo2668n4, zMo2679y, ng0Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        zo9 zo9Var = (zo9) obj;
        zo9Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = zo9Var.f43694a;
        ng0 ng0Var = zo9Var.f43699f;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, zo9Var.f43695b);
        zi1VarMo148c.mo170y(g48Var, 2, zo9Var.f43696c);
        zi1VarMo148c.mo170y(g48Var, 3, zo9Var.f43697d);
        zi1VarMo148c.mo159n(g48Var, 4, zo9Var.f43698e);
        if (zi1VarMo148c.mo151f(g48Var) || ng0Var != null) {
            zi1VarMo148c.mo134B(g48Var, 5, po5.f27583a, ng0Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
