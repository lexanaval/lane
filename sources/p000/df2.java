package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class df2 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final df2 f6035a;
    private static final g48 descriptor;

    static {
        df2 df2Var = new df2();
        f6035a = df2Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.EchoAlbumData", df2Var, 6);
        ps6Var.m8493l("id", false);
        ps6Var.m8493l("title", false);
        ps6Var.m8493l("artistIds", false);
        ps6Var.m8493l("cover", true);
        ps6Var.m8493l("plays", true);
        ps6Var.m8493l("listeningSeconds", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = ff2.f9299g;
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{hl8Var, hl8Var, kf4VarArr[2].getValue(), fy5.m3837z(lg2.f19713a), fy5.m3837z(ru4Var), fy5.m3837z(ru4Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = ff2.f9299g;
        boolean z = true;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        List list = null;
        ng2 ng2Var = null;
        Long l = null;
        Long l2 = null;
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
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 2, (a74) kf4VarArr[2].getValue(), list);
                    i |= 4;
                    break;
                case 3:
                    ng2Var = (ng2) yi1VarMo2661c.mo2678x(g48Var, 3, lg2.f19713a, ng2Var);
                    i |= 8;
                    break;
                case 4:
                    l = (Long) yi1VarMo2661c.mo2678x(g48Var, 4, ru4.f31152a, l);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    l2 = (Long) yi1VarMo2661c.mo2678x(g48Var, 5, ru4.f31152a, l2);
                    i |= 32;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new ff2(i, strMo2668n, strMo2668n2, list, ng2Var, l, l2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        ff2 ff2Var = (ff2) obj;
        ff2Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = ff2.f9299g;
        String str = ff2Var.f9300a;
        Long l = ff2Var.f9305f;
        Long l2 = ff2Var.f9304e;
        ng2 ng2Var = ff2Var.f9303d;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, ff2Var.f9301b);
        zi1VarMo148c.mo161p(g48Var, 2, (a74) kf4VarArr[2].getValue(), ff2Var.f9302c);
        if (zi1VarMo148c.mo151f(g48Var) || ng2Var != null) {
            zi1VarMo148c.mo134B(g48Var, 3, lg2.f19713a, ng2Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l2 != null) {
            zi1VarMo148c.mo134B(g48Var, 4, ru4.f31152a, l2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 5, ru4.f31152a, l);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
