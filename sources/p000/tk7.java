package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tk7 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final tk7 f34221a;
    private static final g48 descriptor;

    static {
        tk7 tk7Var = new tk7();
        f34221a = tk7Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.RefreshTokenResponse", tk7Var, 6);
        ps6Var.m8493l("token", false);
        ps6Var.m8493l("tokenExpiresAt", false);
        ps6Var.m8493l("refreshToken", false);
        ps6Var.m8493l("refreshTokenExpiresAt", false);
        ps6Var.m8493l("session", false);
        ps6Var.m8493l("refreshRecovery", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        a74 a74VarM3837z = fy5.m3837z(hk7.f12952a);
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{hl8Var, ru4Var, hl8Var, ru4Var, l52.f19146a, a74VarM3837z};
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
        n52 n52Var = null;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        boolean z = true;
        jk7 jk7Var = null;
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
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    n52Var = (n52) yi1VarMo2661c.mo2672r(g48Var, 4, l52.f19146a, n52Var);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    jk7Var = (jk7) yi1VarMo2661c.mo2678x(g48Var, 5, hk7.f12952a, jk7Var);
                    i |= 32;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return obj;
            }
            obj = null;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new vk7(i, strMo2668n, jMo2657D, strMo2668n2, jMo2657D2, n52Var, jk7Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        vk7 vk7Var = (vk7) obj;
        vk7Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = vk7Var.f37224a;
        jk7 jk7Var = vk7Var.f37229f;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo155j(g48Var, 1, vk7Var.f37225b);
        zi1VarMo148c.mo170y(g48Var, 2, vk7Var.f37226c);
        zi1VarMo148c.mo155j(g48Var, 3, vk7Var.f37227d);
        zi1VarMo148c.mo161p(g48Var, 4, l52.f19146a, vk7Var.f37228e);
        if (zi1VarMo148c.mo151f(g48Var) || jk7Var != null) {
            zi1VarMo148c.mo134B(g48Var, 5, hk7.f12952a, jk7Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
