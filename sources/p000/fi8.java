package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fi8 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final fi8 f9486a;
    private static final g48 descriptor;

    static {
        fi8 fi8Var = new fi8();
        f9486a = fi8Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.local.StoredImportSession", fi8Var, 8);
        ps6Var.m8493l("importId", false);
        ps6Var.m8493l("platform", false);
        ps6Var.m8493l("sourceType", false);
        ps6Var.m8493l("sourceReference", true);
        ps6Var.m8493l("progress", true);
        ps6Var.m8493l("reverse", true);
        ps6Var.m8493l("applyOptions", true);
        ps6Var.m8493l("pendingApply", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = hi8.f12856i;
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, hl8Var, fy5.m3837z(hl8Var), fy5.m3837z(v36.f36504a), ny0.f24549a, kf4VarArr[6].getValue(), fy5.m3837z(C0482mz.f23022a)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = hi8.f12856i;
        Object obj = null;
        boolean z = true;
        C0556oz c0556oz = null;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String str = null;
        x36 x36Var = null;
        List list = null;
        int i = 0;
        boolean zMo2679y = false;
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
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 3, hl8.f12990a, str);
                    i |= 8;
                    break;
                case 4:
                    x36Var = (x36) yi1VarMo2661c.mo2678x(g48Var, 4, v36.f36504a, x36Var);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 5);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 6, (a74) kf4VarArr[6].getValue(), list);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    c0556oz = (C0556oz) yi1VarMo2661c.mo2678x(g48Var, 7, C0482mz.f23022a, c0556oz);
                    i |= 128;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return obj;
            }
            obj = null;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new hi8(i, strMo2668n, strMo2668n2, strMo2668n3, str, x36Var, zMo2679y, list, c0556oz);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        hi8 hi8Var = (hi8) obj;
        hi8Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = hi8.f12856i;
        String str = hi8Var.f12857a;
        C0556oz c0556oz = hi8Var.f12864h;
        List list = hi8Var.f12863g;
        boolean z = hi8Var.f12862f;
        x36 x36Var = hi8Var.f12861e;
        String str2 = hi8Var.f12860d;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, hi8Var.f12858b);
        zi1VarMo148c.mo170y(g48Var, 2, hi8Var.f12859c);
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 3, hl8.f12990a, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || x36Var != null) {
            zi1VarMo148c.mo134B(g48Var, 4, v36.f36504a, x36Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z) {
            zi1VarMo148c.mo159n(g48Var, 5, z);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list, wn2.f38991i)) {
            zi1VarMo148c.mo161p(g48Var, 6, (a74) kf4VarArr[6].getValue(), list);
        }
        if (zi1VarMo148c.mo151f(g48Var) || c0556oz != null) {
            zi1VarMo148c.mo134B(g48Var, 7, C0482mz.f23022a, c0556oz);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
