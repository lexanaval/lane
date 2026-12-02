package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m26 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final m26 f20723a;
    private static final g48 descriptor;

    static {
        m26 m26Var = new m26();
        f20723a = m26Var;
        ps6 ps6Var = new ps6("com.skiy.lane.player.PersonalWaveQueueItem", m26Var, 6);
        ps6Var.m8493l("track", false);
        ps6Var.m8493l("refId", false);
        ps6Var.m8493l("activityContext", false);
        ps6Var.m8493l("trackingToken", false);
        ps6Var.m8493l("batchCursor", true);
        ps6Var.m8493l("trackingPosition", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{h39.f12127a, fy5.m3837z(hl8Var), C0489n5.f23247a, fy5.m3837z(hl8Var), fy5.m3837z(hl8Var), fy5.m3837z(v04.f36362a)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        j39 j39Var = null;
        String str = null;
        C0563p5 c0563p5 = null;
        String str2 = null;
        String str3 = null;
        Integer num = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    break;
                case 0:
                    j39Var = (j39) yi1VarMo2661c.mo2672r(g48Var, 0, h39.f12127a, j39Var);
                    i |= 1;
                    break;
                case 1:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 1, hl8.f12990a, str);
                    i |= 2;
                    break;
                case 2:
                    c0563p5 = (C0563p5) yi1VarMo2661c.mo2672r(g48Var, 2, C0489n5.f23247a, c0563p5);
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
                    num = (Integer) yi1VarMo2661c.mo2678x(g48Var, 5, v04.f36362a, num);
                    i |= 32;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new o26(i, j39Var, str, c0563p5, str2, str3, num);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        o26 o26Var = (o26) obj;
        o26Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        h39 h39Var = h39.f12127a;
        j39 j39Var = o26Var.f24733a;
        Integer num = o26Var.f24738f;
        String str = o26Var.f24737e;
        zi1VarMo148c.mo161p(g48Var, 0, h39Var, j39Var);
        hl8 hl8Var = hl8.f12990a;
        zi1VarMo148c.mo134B(g48Var, 1, hl8Var, o26Var.f24734b);
        zi1VarMo148c.mo161p(g48Var, 2, C0489n5.f23247a, o26Var.f24735c);
        zi1VarMo148c.mo134B(g48Var, 3, hl8Var, o26Var.f24736d);
        if (zi1VarMo148c.mo151f(g48Var) || str != null) {
            zi1VarMo148c.mo134B(g48Var, 4, hl8Var, str);
        }
        if (zi1VarMo148c.mo151f(g48Var) || num != null) {
            zi1VarMo148c.mo134B(g48Var, 5, v04.f36362a, num);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
