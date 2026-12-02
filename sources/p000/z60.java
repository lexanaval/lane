package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z60 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final z60 f42956a;
    private static final g48 descriptor;

    static {
        z60 z60Var = new z60();
        f42956a = z60Var;
        ps6 ps6Var = new ps6("com.skiy.lane.ui.screens.echo.story.ArtworkBackgroundModel", z60Var, 7);
        ps6Var.m8493l("colors", false);
        ps6Var.m8493l("nodes", false);
        ps6Var.m8493l("meta", false);
        ps6Var.m8493l("regions", false);
        ps6Var.m8493l("darkFraction", false);
        ps6Var.m8493l("meanLightness", false);
        ps6Var.m8493l("lightnessQuantiles", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = b70.f2191h;
        vw2 vw2Var = vw2.f37701c;
        ra2 ra2Var = ra2.f30197a;
        return new a74[]{vw2Var, vw2Var, vw2Var, kf4VarArr[3].getValue(), ra2Var, ra2Var, la2.f19441c};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = b70.f2191h;
        Object obj = null;
        int i = 0;
        float[] fArr = null;
        float[] fArr2 = null;
        float[] fArr3 = null;
        List list = null;
        double dMo2654A = 0.0d;
        double dMo2654A2 = 0.0d;
        boolean z = true;
        double[] dArr = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    continue;
                case 0:
                    fArr = (float[]) yi1VarMo2661c.mo2672r(g48Var, 0, vw2.f37701c, fArr);
                    i |= 1;
                    break;
                case 1:
                    fArr2 = (float[]) yi1VarMo2661c.mo2672r(g48Var, 1, vw2.f37701c, fArr2);
                    i |= 2;
                    break;
                case 2:
                    fArr3 = (float[]) yi1VarMo2661c.mo2672r(g48Var, 2, vw2.f37701c, fArr3);
                    i |= 4;
                    break;
                case 3:
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 3, (a74) kf4VarArr[3].getValue(), list);
                    i |= 8;
                    break;
                case 4:
                    dMo2654A = yi1VarMo2661c.mo2654A(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    dMo2654A2 = yi1VarMo2661c.mo2654A(g48Var, 5);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    dArr = (double[]) yi1VarMo2661c.mo2672r(g48Var, 6, la2.f19441c, dArr);
                    i |= 64;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return obj;
            }
            obj = null;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new b70(i, fArr, fArr2, fArr3, list, dMo2654A, dMo2654A2, dArr);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        b70 b70Var = (b70) obj;
        b70Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = b70.f2191h;
        vw2 vw2Var = vw2.f37701c;
        float[] fArr = b70Var.f2192a;
        double[] dArr = b70Var.f2198g;
        zi1VarMo148c.mo161p(g48Var, 0, vw2Var, fArr);
        zi1VarMo148c.mo161p(g48Var, 1, vw2Var, b70Var.f2193b);
        zi1VarMo148c.mo161p(g48Var, 2, vw2Var, b70Var.f2194c);
        zi1VarMo148c.mo161p(g48Var, 3, (a74) kf4VarArr[3].getValue(), b70Var.f2195d);
        zi1VarMo148c.mo163r(g48Var, 4, b70Var.f2196e);
        zi1VarMo148c.mo163r(g48Var, 5, b70Var.f2197f);
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(dArr, new double[0])) {
            zi1VarMo148c.mo161p(g48Var, 6, la2.f19441c, dArr);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
