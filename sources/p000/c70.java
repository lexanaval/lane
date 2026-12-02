package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c70 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final c70 f3792a;
    private static final g48 descriptor;

    static {
        c70 c70Var = new c70();
        f3792a = c70Var;
        ps6 ps6Var = new ps6("com.skiy.lane.ui.screens.echo.story.ArtworkColorRegion", c70Var, 8);
        ps6Var.m8493l("l", false);
        ps6Var.m8493l("a", false);
        ps6Var.m8493l("b", false);
        ps6Var.m8493l("weight", false);
        ps6Var.m8493l("x", false);
        ps6Var.m8493l("y", false);
        ps6Var.m8493l("sx", false);
        ps6Var.m8493l("sy", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        ra2 ra2Var = ra2.f30197a;
        return new a74[]{ra2Var, ra2Var, ra2Var, ra2Var, ra2Var, ra2Var, ra2Var, ra2Var};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        int i = 0;
        double dMo2654A = 0.0d;
        double dMo2654A2 = 0.0d;
        double dMo2654A3 = 0.0d;
        double dMo2654A4 = 0.0d;
        double dMo2654A5 = 0.0d;
        double dMo2654A6 = 0.0d;
        double dMo2654A7 = 0.0d;
        double dMo2654A8 = 0.0d;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    break;
                case 0:
                    dMo2654A = yi1VarMo2661c.mo2654A(g48Var, 0);
                    i |= 1;
                    break;
                case 1:
                    dMo2654A2 = yi1VarMo2661c.mo2654A(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    dMo2654A3 = yi1VarMo2661c.mo2654A(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    dMo2654A4 = yi1VarMo2661c.mo2654A(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    dMo2654A5 = yi1VarMo2661c.mo2654A(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    dMo2654A6 = yi1VarMo2661c.mo2654A(g48Var, 5);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    dMo2654A7 = yi1VarMo2661c.mo2654A(g48Var, 6);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    dMo2654A8 = yi1VarMo2661c.mo2654A(g48Var, 7);
                    i |= 128;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new e70(i, dMo2654A, dMo2654A2, dMo2654A3, dMo2654A4, dMo2654A5, dMo2654A6, dMo2654A7, dMo2654A8);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        e70 e70Var = (e70) obj;
        e70Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo163r(g48Var, 0, e70Var.f7235a);
        zi1VarMo148c.mo163r(g48Var, 1, e70Var.f7236b);
        zi1VarMo148c.mo163r(g48Var, 2, e70Var.f7237c);
        zi1VarMo148c.mo163r(g48Var, 3, e70Var.f7238d);
        zi1VarMo148c.mo163r(g48Var, 4, e70Var.f7239e);
        zi1VarMo148c.mo163r(g48Var, 5, e70Var.f7240f);
        zi1VarMo148c.mo163r(g48Var, 6, e70Var.f7241g);
        zi1VarMo148c.mo163r(g48Var, 7, e70Var.f7242h);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
