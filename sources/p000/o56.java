package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o56 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final o56 f24855a;
    private static final g48 descriptor;

    static {
        o56 o56Var = new o56();
        f24855a = o56Var;
        ps6 ps6Var = new ps6("com.skiy.lane.player.PlaybackActivityCheckpoint", o56Var, 12);
        ps6Var.m8493l("ownerKey", false);
        ps6Var.m8493l("eventId", false);
        ps6Var.m8493l("playbackId", false);
        ps6Var.m8493l("sessionId", false);
        ps6Var.m8493l("trackId", false);
        ps6Var.m8493l("startedAt", false);
        ps6Var.m8493l("playedMs", false);
        ps6Var.m8493l("updatedAt", false);
        ps6Var.m8493l("startedBy", false);
        ps6Var.m8493l("playbackToken", false);
        ps6Var.m8493l("context", true);
        ps6Var.m8493l("trackingToken", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = q56.f28381m;
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{hl8Var, hl8Var, hl8Var, hl8Var, hl8Var, ru4Var, ru4Var, ru4Var, kf4VarArr[8].getValue(), hl8Var, fy5.m3837z(C0489n5.f23247a), fy5.m3837z(hl8Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = q56.f28381m;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        long jMo2657D3 = 0;
        String str = null;
        boolean z = true;
        ra6 ra6Var = null;
        C0563p5 c0563p5 = null;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        String strMo2668n5 = null;
        String strMo2668n6 = null;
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
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 5);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 6);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    jMo2657D3 = yi1VarMo2661c.mo2657D(g48Var, 7);
                    i |= 128;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    ra6Var = (ra6) yi1VarMo2661c.mo2672r(g48Var, 8, (a74) kf4VarArr[8].getValue(), ra6Var);
                    i |= 256;
                    break;
                case 9:
                    strMo2668n6 = yi1VarMo2661c.mo2668n(g48Var, 9);
                    i |= 512;
                    break;
                case 10:
                    c0563p5 = (C0563p5) yi1VarMo2661c.mo2678x(g48Var, 10, C0489n5.f23247a, c0563p5);
                    i |= 1024;
                    break;
                case 11:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 11, hl8.f12990a, str);
                    i |= 2048;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new q56(i, strMo2668n, strMo2668n2, strMo2668n3, strMo2668n4, strMo2668n5, jMo2657D, jMo2657D2, jMo2657D3, ra6Var, strMo2668n6, c0563p5, str);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        q56 q56Var = (q56) obj;
        q56Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = q56.f28381m;
        String str = q56Var.f28382a;
        String str2 = q56Var.f28393l;
        C0563p5 c0563p5 = q56Var.f28392k;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, q56Var.f28383b);
        zi1VarMo148c.mo170y(g48Var, 2, q56Var.f28384c);
        zi1VarMo148c.mo170y(g48Var, 3, q56Var.f28385d);
        zi1VarMo148c.mo170y(g48Var, 4, q56Var.f28386e);
        zi1VarMo148c.mo155j(g48Var, 5, q56Var.f28387f);
        zi1VarMo148c.mo155j(g48Var, 6, q56Var.f28388g);
        zi1VarMo148c.mo155j(g48Var, 7, q56Var.f28389h);
        zi1VarMo148c.mo161p(g48Var, 8, (a74) kf4VarArr[8].getValue(), q56Var.f28390i);
        zi1VarMo148c.mo170y(g48Var, 9, q56Var.f28391j);
        if (zi1VarMo148c.mo151f(g48Var) || c0563p5 != null) {
            zi1VarMo148c.mo134B(g48Var, 10, C0489n5.f23247a, c0563p5);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 11, hl8.f12990a, str2);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
