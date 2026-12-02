package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class me9 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final me9 f22126a;
    private static final g48 descriptor;

    static {
        me9 me9Var = new me9();
        f22126a = me9Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.UserHomeFeed", me9Var, 10);
        ps6Var.m8493l("schemaVersion", true);
        ps6Var.m8493l("lastUpdated", false);
        ps6Var.m8493l("snapshotId", false);
        ps6Var.m8493l("modelVersion", false);
        ps6Var.m8493l("requestId", true);
        ps6Var.m8493l("status", true);
        ps6Var.m8493l("partial", true);
        ps6Var.m8493l("retryAfterMs", true);
        ps6Var.m8493l("sections", false);
        ps6Var.m8493l("nextCursor", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = oe9.f25261k;
        ru4 ru4Var = ru4.f31152a;
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{v04.f36362a, ru4Var, hl8Var, hl8Var, fy5.m3837z(hl8Var), hl8Var, ny0.f24549a, fy5.m3837z(ru4Var), kf4VarArr[8].getValue(), fy5.m3837z(hl8Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = oe9.f25261k;
        long jMo2657D = 0;
        boolean z = true;
        Long l = null;
        String str = null;
        List list = null;
        int i = 0;
        int iMo2673s = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String str2 = null;
        String strMo2668n3 = null;
        boolean zMo2679y = false;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    break;
                case 0:
                    iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 0);
                    i |= 1;
                    break;
                case 1:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 4, hl8.f12990a, str2);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 5);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 6);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    l = (Long) yi1VarMo2661c.mo2678x(g48Var, 7, ru4.f31152a, l);
                    i |= 128;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 8, (a74) kf4VarArr[8].getValue(), list);
                    i |= 256;
                    break;
                case 9:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 9, hl8.f12990a, str);
                    i |= 512;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new oe9(i, iMo2673s, jMo2657D, strMo2668n, strMo2668n2, str2, strMo2668n3, zMo2679y, l, list, str);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        oe9 oe9Var = (oe9) obj;
        oe9Var.getClass();
        int i = oe9Var.f25262a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = oe9.f25261k;
        if (zi1VarMo148c.mo151f(g48Var) || i != 3) {
            zi1VarMo148c.mo169x(0, i, g48Var);
        }
        long j = oe9Var.f25263b;
        String str = oe9Var.f25271j;
        Long l = oe9Var.f25269h;
        boolean z = oe9Var.f25268g;
        String str2 = oe9Var.f25267f;
        String str3 = oe9Var.f25266e;
        zi1VarMo148c.mo155j(g48Var, 1, j);
        zi1VarMo148c.mo170y(g48Var, 2, oe9Var.f25264c);
        zi1VarMo148c.mo170y(g48Var, 3, oe9Var.f25265d);
        if (zi1VarMo148c.mo151f(g48Var) || str3 != null) {
            zi1VarMo148c.mo134B(g48Var, 4, hl8.f12990a, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str2, "ready")) {
            zi1VarMo148c.mo170y(g48Var, 5, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z) {
            zi1VarMo148c.mo159n(g48Var, 6, z);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 7, ru4.f31152a, l);
        }
        zi1VarMo148c.mo161p(g48Var, 8, (a74) kf4VarArr[8].getValue(), oe9Var.f25270i);
        if (zi1VarMo148c.mo151f(g48Var) || str != null) {
            zi1VarMo148c.mo134B(g48Var, 9, hl8.f12990a, str);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
