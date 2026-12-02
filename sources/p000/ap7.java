package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ap7 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final ap7 f1446a;
    private static final g48 descriptor;

    static {
        ap7 ap7Var = new ap7();
        f1446a = ap7Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.ResourcePreloadItem", ap7Var, 6);
        ps6Var.m8493l("id", false);
        ps6Var.m8493l("url", false);
        ps6Var.m8493l("version", false);
        ps6Var.m8493l("mimeType", true);
        ps6Var.m8493l("bytes", true);
        ps6Var.m8493l("sha256", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, hl8Var, fy5.m3837z(hl8Var), fy5.m3837z(ru4.f31152a), fy5.m3837z(hl8Var)};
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
        String str = null;
        Long l = null;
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
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 3, hl8.f12990a, str);
                    i |= 8;
                    break;
                case 4:
                    l = (Long) yi1VarMo2661c.mo2678x(g48Var, 4, ru4.f31152a, l);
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
        return new cp7(i, strMo2668n, strMo2668n2, strMo2668n3, str, l, str2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        cp7 cp7Var = (cp7) obj;
        cp7Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = cp7Var.f4912a;
        String str2 = cp7Var.f4917f;
        Long l = cp7Var.f4916e;
        String str3 = cp7Var.f4915d;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, cp7Var.f4913b);
        zi1VarMo148c.mo170y(g48Var, 2, cp7Var.f4914c);
        if (zi1VarMo148c.mo151f(g48Var) || str3 != null) {
            zi1VarMo148c.mo134B(g48Var, 3, hl8.f12990a, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 4, ru4.f31152a, l);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 5, hl8.f12990a, str2);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
