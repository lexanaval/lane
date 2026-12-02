package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u33 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final u33 f35045a;
    private static final g48 descriptor;

    static {
        u33 u33Var = new u33();
        f35045a = u33Var;
        ps6 ps6Var = new ps6("FRIEND_ACTIVITY", u33Var, 6);
        ps6Var.m8493l("laneId", false);
        ps6Var.m8493l("trackId", true);
        ps6Var.m8493l("positionMs", true);
        ps6Var.m8493l("isPaused", true);
        ps6Var.m8493l("updatedAt", true);
        ps6Var.m8493l("presence", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        a74 a74VarM3837z = fy5.m3837z(hl8Var);
        a74 a74VarM3837z2 = fy5.m3837z(se9.f32188a);
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{hl8Var, a74VarM3837z, ru4Var, ny0.f24549a, ru4Var, a74VarM3837z2};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        Object obj = null;
        int i = 0;
        boolean zMo2679y = false;
        String strMo2668n = null;
        String str = null;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        boolean z = true;
        ue9 ue9Var = null;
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
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 1, hl8.f12990a, str);
                    i |= 2;
                    break;
                case 2:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    ue9Var = (ue9) yi1VarMo2661c.mo2678x(g48Var, 5, se9.f32188a, ue9Var);
                    i |= 32;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return obj;
            }
            obj = null;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new w33(i, strMo2668n, str, jMo2657D, zMo2679y, jMo2657D2, ue9Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        w33 w33Var = (w33) obj;
        w33Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = w33Var.f38074a;
        ue9 ue9Var = w33Var.f38079f;
        long j = w33Var.f38078e;
        boolean z = w33Var.f38077d;
        long j2 = w33Var.f38076c;
        String str2 = w33Var.f38075b;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 1, hl8.f12990a, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j2 != 0) {
            zi1VarMo148c.mo155j(g48Var, 2, j2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z) {
            zi1VarMo148c.mo159n(g48Var, 3, z);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j != 0) {
            zi1VarMo148c.mo155j(g48Var, 4, j);
        }
        if (zi1VarMo148c.mo151f(g48Var) || ue9Var != null) {
            zi1VarMo148c.mo134B(g48Var, 5, se9.f32188a, ue9Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
