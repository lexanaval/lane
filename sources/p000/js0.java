package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class js0 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final js0 f16728a;
    private static final g48 descriptor;

    static {
        js0 js0Var = new js0();
        f16728a = js0Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.BadgeRenderConfig", js0Var, 13);
        ps6Var.m8493l("schemaVersion", false);
        ps6Var.m8493l("renderPresetId", false);
        ps6Var.m8493l("coordinateSystem", false);
        ps6Var.m8493l("normalizedMaxDimension", false);
        ps6Var.m8493l("pivot", false);
        ps6Var.m8493l("initialRotationQuaternion", false);
        ps6Var.m8493l("camera", false);
        ps6Var.m8493l("background", false);
        ps6Var.m8493l("exposure", false);
        ps6Var.m8493l("interaction", false);
        ps6Var.m8493l("animation", false);
        ps6Var.m8493l("serialPresentation", false);
        ps6Var.m8493l("accentColorSrgb", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = ls0.f20303o;
        hl8 hl8Var = hl8.f12990a;
        ra2 ra2Var = ra2.f30197a;
        return new a74[]{v04.f36362a, hl8Var, hl8Var, ra2Var, kf4VarArr[4].getValue(), kf4VarArr[5].getValue(), uk0.f35806a, rk0.f30663a, ra2Var, zp0.f43702a, vi0.f37112a, au0.f1669a, fy5.m3837z(hl8Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = ls0.f20303o;
        double dMo2654A = 0.0d;
        double dMo2654A2 = 0.0d;
        cu0 cu0Var = null;
        xi0 xi0Var = null;
        bq0 bq0Var = null;
        tk0 tk0Var = null;
        String str = null;
        List list = null;
        wk0 wk0Var = null;
        int i = 0;
        int iMo2673s = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        List list2 = null;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    strMo2668n = strMo2668n;
                    z = false;
                    strMo2668n = strMo2668n;
                    break;
                case 0:
                    strMo2668n = strMo2668n;
                    i |= 1;
                    iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 0);
                    strMo2668n = strMo2668n;
                    break;
                case 1:
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 1);
                    i |= 2;
                    iMo2673s = iMo2673s;
                    break;
                case 2:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i |= 4;
                    iMo2673s = iMo2673s;
                    break;
                case 3:
                    dMo2654A = yi1VarMo2661c.mo2654A(g48Var, 3);
                    i |= 8;
                    iMo2673s = iMo2673s;
                    break;
                case 4:
                    list2 = (List) yi1VarMo2661c.mo2672r(g48Var, 4, (a74) kf4VarArr[4].getValue(), list2);
                    i |= 16;
                    iMo2673s = iMo2673s;
                    strMo2668n = strMo2668n;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 5, (a74) kf4VarArr[5].getValue(), list);
                    i |= 32;
                    iMo2673s = iMo2673s;
                    strMo2668n = strMo2668n;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    wk0Var = (wk0) yi1VarMo2661c.mo2672r(g48Var, 6, uk0.f35806a, wk0Var);
                    i |= 64;
                    iMo2673s = iMo2673s;
                    strMo2668n = strMo2668n;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    tk0Var = (tk0) yi1VarMo2661c.mo2672r(g48Var, 7, rk0.f30663a, tk0Var);
                    i |= 128;
                    iMo2673s = iMo2673s;
                    strMo2668n = strMo2668n;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    dMo2654A2 = yi1VarMo2661c.mo2654A(g48Var, 8);
                    i |= 256;
                    iMo2673s = iMo2673s;
                    break;
                case 9:
                    bq0Var = (bq0) yi1VarMo2661c.mo2672r(g48Var, 9, zp0.f43702a, bq0Var);
                    i |= 512;
                    iMo2673s = iMo2673s;
                    strMo2668n = strMo2668n;
                    break;
                case 10:
                    xi0Var = (xi0) yi1VarMo2661c.mo2672r(g48Var, 10, vi0.f37112a, xi0Var);
                    i |= 1024;
                    iMo2673s = iMo2673s;
                    strMo2668n = strMo2668n;
                    break;
                case 11:
                    cu0Var = (cu0) yi1VarMo2661c.mo2672r(g48Var, 11, au0.f1669a, cu0Var);
                    i |= 2048;
                    iMo2673s = iMo2673s;
                    strMo2668n = strMo2668n;
                    break;
                case 12:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 12, hl8.f12990a, str);
                    i |= 4096;
                    iMo2673s = iMo2673s;
                    strMo2668n = strMo2668n;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new ls0(i, iMo2673s, strMo2668n, strMo2668n2, dMo2654A, list2, list, wk0Var, tk0Var, dMo2654A2, bq0Var, xi0Var, cu0Var, str);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        ls0 ls0Var = (ls0) obj;
        ls0Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = ls0.f20303o;
        int i = ls0Var.f20304a;
        String str = ls0Var.f20316m;
        zi1VarMo148c.mo169x(0, i, g48Var);
        zi1VarMo148c.mo170y(g48Var, 1, ls0Var.f20305b);
        zi1VarMo148c.mo170y(g48Var, 2, ls0Var.f20306c);
        zi1VarMo148c.mo163r(g48Var, 3, ls0Var.f20307d);
        zi1VarMo148c.mo161p(g48Var, 4, (a74) kf4VarArr[4].getValue(), ls0Var.f20308e);
        zi1VarMo148c.mo161p(g48Var, 5, (a74) kf4VarArr[5].getValue(), ls0Var.f20309f);
        zi1VarMo148c.mo161p(g48Var, 6, uk0.f35806a, ls0Var.f20310g);
        zi1VarMo148c.mo161p(g48Var, 7, rk0.f30663a, ls0Var.f20311h);
        zi1VarMo148c.mo163r(g48Var, 8, ls0Var.f20312i);
        zi1VarMo148c.mo161p(g48Var, 9, zp0.f43702a, ls0Var.f20313j);
        zi1VarMo148c.mo161p(g48Var, 10, vi0.f37112a, ls0Var.f20314k);
        zi1VarMo148c.mo161p(g48Var, 11, au0.f1669a, ls0Var.f20315l);
        if (zi1VarMo148c.mo151f(g48Var) || str != null) {
            zi1VarMo148c.mo134B(g48Var, 12, hl8.f12990a, str);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
