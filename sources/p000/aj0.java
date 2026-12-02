package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class aj0 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final aj0 f877a;
    private static final g48 descriptor;

    static {
        aj0 aj0Var = new aj0();
        f877a = aj0Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.BadgeAssetFile", aj0Var, 7);
        ps6Var.m8493l("format", false);
        ps6Var.m8493l("mimeType", false);
        ps6Var.m8493l("bytes", false);
        ps6Var.m8493l("sha256", false);
        ps6Var.m8493l("url", false);
        ps6Var.m8493l("width", true);
        ps6Var.m8493l("height", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        v04 v04Var = v04.f36362a;
        a74 a74VarM3837z = fy5.m3837z(v04Var);
        a74 a74VarM3837z2 = fy5.m3837z(v04Var);
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, ru4.f31152a, hl8Var, hl8Var, a74VarM3837z, a74VarM3837z2};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        Object obj = null;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        Integer num = null;
        long jMo2657D = 0;
        boolean z = true;
        Integer num2 = null;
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
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 2);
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
                    num = (Integer) yi1VarMo2661c.mo2678x(g48Var, 5, v04.f36362a, num);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    num2 = (Integer) yi1VarMo2661c.mo2678x(g48Var, 6, v04.f36362a, num2);
                    i |= 64;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return obj;
            }
            obj = null;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new cj0(i, strMo2668n, strMo2668n2, jMo2657D, strMo2668n3, strMo2668n4, num, num2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        cj0 cj0Var = (cj0) obj;
        cj0Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = cj0Var.f4378a;
        Integer num = cj0Var.f4384g;
        Integer num2 = cj0Var.f4383f;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, cj0Var.f4379b);
        zi1VarMo148c.mo155j(g48Var, 2, cj0Var.f4380c);
        zi1VarMo148c.mo170y(g48Var, 3, cj0Var.f4381d);
        zi1VarMo148c.mo170y(g48Var, 4, cj0Var.f4382e);
        if (zi1VarMo148c.mo151f(g48Var) || num2 != null) {
            zi1VarMo148c.mo134B(g48Var, 5, v04.f36362a, num2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || num != null) {
            zi1VarMo148c.mo134B(g48Var, 6, v04.f36362a, num);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
