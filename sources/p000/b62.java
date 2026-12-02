package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b62 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final b62 f2167a;
    private static final g48 descriptor;

    static {
        b62 b62Var = new b62();
        f2167a = b62Var;
        ps6 ps6Var = new ps6("com.skiy.lane.diagnostics.DiagnosticBatch", b62Var, 8);
        ps6Var.m8493l("schemaVersion", true);
        ps6Var.m8493l("batchId", false);
        ps6Var.m8493l("installationId", false);
        ps6Var.m8493l("appVersion", false);
        ps6Var.m8493l("platform", false);
        ps6Var.m8493l("osVersion", false);
        ps6Var.m8493l("deviceModel", false);
        ps6Var.m8493l("events", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = d62.f5562i;
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{v04.f36362a, hl8Var, hl8Var, hl8Var, hl8Var, hl8Var, hl8Var, kf4VarArr[7].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = d62.f5562i;
        Object obj = null;
        boolean z = true;
        List list = null;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        String strMo2668n5 = null;
        String strMo2668n6 = null;
        int i = 0;
        int iMo2673s = 0;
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
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    strMo2668n5 = yi1VarMo2661c.mo2668n(g48Var, 5);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    strMo2668n6 = yi1VarMo2661c.mo2668n(g48Var, 6);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 7, (a74) kf4VarArr[7].getValue(), list);
                    i |= 128;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return obj;
            }
            obj = null;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new d62(i, iMo2673s, strMo2668n, strMo2668n2, strMo2668n3, strMo2668n4, strMo2668n5, strMo2668n6, list);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        d62 d62Var = (d62) obj;
        d62Var.getClass();
        int i = d62Var.f5563a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = d62.f5562i;
        if (zi1VarMo148c.mo151f(g48Var) || i != 2) {
            zi1VarMo148c.mo169x(0, i, g48Var);
        }
        zi1VarMo148c.mo170y(g48Var, 1, d62Var.f5564b);
        zi1VarMo148c.mo170y(g48Var, 2, d62Var.f5565c);
        zi1VarMo148c.mo170y(g48Var, 3, d62Var.f5566d);
        zi1VarMo148c.mo170y(g48Var, 4, d62Var.f5567e);
        zi1VarMo148c.mo170y(g48Var, 5, d62Var.f5568f);
        zi1VarMo148c.mo170y(g48Var, 6, d62Var.f5569g);
        zi1VarMo148c.mo161p(g48Var, 7, (a74) kf4VarArr[7].getValue(), d62Var.f5570h);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
