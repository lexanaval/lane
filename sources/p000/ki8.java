package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ki8 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final ki8 f17937a;
    private static final g48 descriptor;

    static {
        ki8 ki8Var = new ki8();
        f17937a = ki8Var;
        ps6 ps6Var = new ps6("com.skiy.lane.ui.screens.echo.StoredTrack", ki8Var, 7);
        ps6Var.m8493l("key", false);
        ps6Var.m8493l("size", false);
        ps6Var.m8493l("version", false);
        ps6Var.m8493l("delivery", false);
        ps6Var.m8493l("integratedLufs", false);
        ps6Var.m8493l("truePeakDbtp", false);
        ps6Var.m8493l("lossless", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        a74 a74VarM3837z = fy5.m3837z(hl8Var);
        a74 a74VarM3837z2 = fy5.m3837z(o90.f25013a);
        ra2 ra2Var = ra2.f30197a;
        return new a74[]{hl8Var, ru4.f31152a, a74VarM3837z, a74VarM3837z2, fy5.m3837z(ra2Var), fy5.m3837z(ra2Var), ny0.f24549a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        int i = 0;
        boolean zMo2679y = false;
        String strMo2668n = null;
        String str = null;
        q90 q90Var = null;
        Double d = null;
        Double d2 = null;
        long jMo2657D = 0;
        boolean z = true;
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
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 2, hl8.f12990a, str);
                    i |= 4;
                    break;
                case 3:
                    q90Var = (q90) yi1VarMo2661c.mo2678x(g48Var, 3, o90.f25013a, q90Var);
                    i |= 8;
                    break;
                case 4:
                    d = (Double) yi1VarMo2661c.mo2678x(g48Var, 4, ra2.f30197a, d);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    d2 = (Double) yi1VarMo2661c.mo2678x(g48Var, 5, ra2.f30197a, d2);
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
        return new mi8(i, strMo2668n, jMo2657D, str, q90Var, d, d2, zMo2679y);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        mi8 mi8Var = (mi8) obj;
        mi8Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo170y(g48Var, 0, mi8Var.f22290a);
        zi1VarMo148c.mo155j(g48Var, 1, mi8Var.f22291b);
        zi1VarMo148c.mo134B(g48Var, 2, hl8.f12990a, mi8Var.f22292c);
        zi1VarMo148c.mo134B(g48Var, 3, o90.f25013a, mi8Var.f22293d);
        ra2 ra2Var = ra2.f30197a;
        zi1VarMo148c.mo134B(g48Var, 4, ra2Var, mi8Var.f22294e);
        zi1VarMo148c.mo134B(g48Var, 5, ra2Var, mi8Var.f22295f);
        zi1VarMo148c.mo159n(g48Var, 6, mi8Var.f22296g);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
