package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eb6 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final eb6 f7433a;
    private static final g48 descriptor;

    static {
        eb6 eb6Var = new eb6();
        f7433a = eb6Var;
        ps6 ps6Var = new ps6("playback_summary", eb6Var, 12);
        ps6Var.m8493l("eventId", false);
        ps6Var.m8493l("sessionId", false);
        ps6Var.m8493l("occurredAt", false);
        ps6Var.m8493l("trackId", false);
        ps6Var.m8493l("playbackId", false);
        ps6Var.m8493l("startedAt", false);
        ps6Var.m8493l("playedMs", false);
        ps6Var.m8493l("endReason", false);
        ps6Var.m8493l("startedBy", false);
        ps6Var.m8493l("playbackToken", false);
        ps6Var.m8493l("context", false);
        ps6Var.m8493l("trackingToken", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = gb6.f10817m;
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{hl8Var, hl8Var, ru4Var, hl8Var, hl8Var, ru4Var, ru4Var, kf4VarArr[7].getValue(), kf4VarArr[8].getValue(), hl8Var, C0489n5.f23247a, fy5.m3837z(hl8Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        kf4[] kf4VarArr;
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr2 = gb6.f10817m;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        long jMo2657D3 = 0;
        String str = null;
        C0563p5 c0563p5 = null;
        boolean z = true;
        o86 o86Var = null;
        ra6 ra6Var = null;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        String strMo2668n5 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    kf4VarArr = kf4VarArr2;
                    z = false;
                    break;
                case 0:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                    i |= 1;
                    break;
                case 1:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    kf4VarArr = kf4VarArr2;
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    kf4VarArr = kf4VarArr2;
                    jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 5);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    kf4VarArr = kf4VarArr2;
                    jMo2657D3 = yi1VarMo2661c.mo2657D(g48Var, 6);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    kf4VarArr = kf4VarArr2;
                    o86Var = (o86) yi1VarMo2661c.mo2672r(g48Var, 7, (a74) kf4VarArr[7].getValue(), o86Var);
                    i |= 128;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    kf4VarArr = kf4VarArr2;
                    ra6Var = (ra6) yi1VarMo2661c.mo2672r(g48Var, 8, (a74) kf4VarArr[8].getValue(), ra6Var);
                    i |= 256;
                    break;
                case 9:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n5 = yi1VarMo2661c.mo2668n(g48Var, 9);
                    i |= 512;
                    break;
                case 10:
                    kf4VarArr = kf4VarArr2;
                    c0563p5 = (C0563p5) yi1VarMo2661c.mo2672r(g48Var, 10, C0489n5.f23247a, c0563p5);
                    i |= 1024;
                    break;
                case 11:
                    kf4VarArr = kf4VarArr2;
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 11, hl8.f12990a, str);
                    i |= 2048;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
            kf4VarArr2 = kf4VarArr;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new gb6(i, strMo2668n, strMo2668n2, jMo2657D, strMo2668n3, strMo2668n4, jMo2657D2, jMo2657D3, o86Var, ra6Var, strMo2668n5, c0563p5, str);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        gb6 gb6Var = (gb6) obj;
        gb6Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = gb6.f10817m;
        String str = gb6Var.f10818a;
        String str2 = gb6Var.f10829l;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, gb6Var.f10819b);
        zi1VarMo148c.mo155j(g48Var, 2, gb6Var.f10820c);
        zi1VarMo148c.mo170y(g48Var, 3, gb6Var.f10821d);
        zi1VarMo148c.mo170y(g48Var, 4, gb6Var.f10822e);
        zi1VarMo148c.mo155j(g48Var, 5, gb6Var.f10823f);
        zi1VarMo148c.mo155j(g48Var, 6, gb6Var.f10824g);
        zi1VarMo148c.mo161p(g48Var, 7, (a74) kf4VarArr[7].getValue(), gb6Var.f10825h);
        zi1VarMo148c.mo161p(g48Var, 8, (a74) kf4VarArr[8].getValue(), gb6Var.f10826i);
        zi1VarMo148c.mo170y(g48Var, 9, gb6Var.f10827j);
        zi1VarMo148c.mo161p(g48Var, 10, C0489n5.f23247a, gb6Var.f10828k);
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
