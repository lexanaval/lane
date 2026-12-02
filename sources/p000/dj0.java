package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dj0 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final dj0 f6237a;
    private static final g48 descriptor;

    static {
        dj0 dj0Var = new dj0();
        f6237a = dj0Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.BadgeAssetManifest", dj0Var, 8);
        ps6Var.m8493l("schemaVersion", false);
        ps6Var.m8493l("assetId", false);
        ps6Var.m8493l("version", false);
        ps6Var.m8493l("rendererProfileVersion", false);
        ps6Var.m8493l("variants", false);
        ps6Var.m8493l("thumbnail", false);
        ps6Var.m8493l("poster", false);
        ps6Var.m8493l("renderConfig", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = fj0.f9490i;
        v04 v04Var = v04.f36362a;
        hl8 hl8Var = hl8.f12990a;
        aj0 aj0Var = aj0.f877a;
        return new a74[]{v04Var, hl8Var, v04Var, hl8Var, kf4VarArr[4].getValue(), aj0Var, aj0Var, js0.f16728a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = fj0.f9490i;
        Object obj = null;
        boolean z = true;
        ls0 ls0Var = null;
        String strMo2668n = null;
        String strMo2668n2 = null;
        List list = null;
        cj0 cj0Var = null;
        cj0 cj0Var2 = null;
        int i = 0;
        int iMo2673s = 0;
        int iMo2673s2 = 0;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    continue;
                case 0:
                    iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 0);
                    i |= 1;
                    break;
                case 1:
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    iMo2673s2 = yi1VarMo2661c.mo2673s(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 4, (a74) kf4VarArr[4].getValue(), list);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    cj0Var = (cj0) yi1VarMo2661c.mo2672r(g48Var, 5, aj0.f877a, cj0Var);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    cj0Var2 = (cj0) yi1VarMo2661c.mo2672r(g48Var, 6, aj0.f877a, cj0Var2);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    ls0Var = (ls0) yi1VarMo2661c.mo2672r(g48Var, 7, js0.f16728a, ls0Var);
                    i |= 128;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return obj;
            }
            obj = null;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new fj0(i, iMo2673s, strMo2668n, iMo2673s2, strMo2668n2, list, cj0Var, cj0Var2, ls0Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        fj0 fj0Var = (fj0) obj;
        fj0Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = fj0.f9490i;
        zi1VarMo148c.mo169x(0, fj0Var.f9491a, g48Var);
        zi1VarMo148c.mo170y(g48Var, 1, fj0Var.f9492b);
        zi1VarMo148c.mo169x(2, fj0Var.f9493c, g48Var);
        zi1VarMo148c.mo170y(g48Var, 3, fj0Var.f9494d);
        zi1VarMo148c.mo161p(g48Var, 4, (a74) kf4VarArr[4].getValue(), fj0Var.f9495e);
        aj0 aj0Var = aj0.f877a;
        zi1VarMo148c.mo161p(g48Var, 5, aj0Var, fj0Var.f9496f);
        zi1VarMo148c.mo161p(g48Var, 6, aj0Var, fj0Var.f9497g);
        zi1VarMo148c.mo161p(g48Var, 7, js0.f16728a, fj0Var.f9498h);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
