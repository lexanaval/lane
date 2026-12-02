package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f07 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final f07 f8669a;
    private static final g48 descriptor;

    static {
        f07 f07Var = new f07();
        f8669a = f07Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.PremiumSubscriptionDetails", f07Var, 6);
        ps6Var.m8493l("revision", false);
        ps6Var.m8493l("plan", true);
        ps6Var.m8493l("autoRenewal", true);
        ps6Var.m8493l("canCancel", true);
        ps6Var.m8493l("canRenew", true);
        ps6Var.m8493l("changePlans", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = h07.f11993g;
        hl8 hl8Var = hl8.f12990a;
        ny0 ny0Var = ny0.f24549a;
        return new a74[]{ru4.f31152a, fy5.m3837z(hl8Var), hl8Var, ny0Var, ny0Var, kf4VarArr[5].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = h07.f11993g;
        Object obj = null;
        int i = 0;
        boolean zMo2679y = false;
        boolean zMo2679y2 = false;
        long jMo2657D = 0;
        List list = null;
        String str = null;
        String strMo2668n = null;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    continue;
                case 0:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 0);
                    i |= 1;
                    break;
                case 1:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 1, hl8.f12990a, str);
                    i |= 2;
                    break;
                case 2:
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    zMo2679y2 = yi1VarMo2661c.mo2679y(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 5, (a74) kf4VarArr[5].getValue(), list);
                    i |= 32;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return obj;
            }
            obj = null;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new h07(i, jMo2657D, str, strMo2668n, zMo2679y, zMo2679y2, list);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        h07 h07Var = (h07) obj;
        h07Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = h07.f11993g;
        long j = h07Var.f11994a;
        List list = h07Var.f11999f;
        boolean z = h07Var.f11998e;
        boolean z2 = h07Var.f11997d;
        String str = h07Var.f11996c;
        String str2 = h07Var.f11995b;
        zi1VarMo148c.mo155j(g48Var, 0, j);
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 1, hl8.f12990a, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str, "unknown")) {
            zi1VarMo148c.mo170y(g48Var, 2, str);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z2) {
            zi1VarMo148c.mo159n(g48Var, 3, z2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z) {
            zi1VarMo148c.mo159n(g48Var, 4, z);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list, wn2.f38991i)) {
            zi1VarMo148c.mo161p(g48Var, 5, (a74) kf4VarArr[5].getValue(), list);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
