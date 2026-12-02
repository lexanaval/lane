package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ui7 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final ui7 f35738a;
    private static final g48 descriptor;

    static {
        ui7 ui7Var = new ui7();
        f35738a = ui7Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.RecommendationWaveResponse", ui7Var, 9);
        ps6Var.m8493l("waveId", false);
        ps6Var.m8493l("status", false);
        ps6Var.m8493l("cursor", false);
        ps6Var.m8493l("nextCursor", true);
        ps6Var.m8493l("playlistId", true);
        ps6Var.m8493l("tracks", true);
        ps6Var.m8493l("modelVersion", true);
        ps6Var.m8493l("expiresAt", false);
        ps6Var.m8493l("retryAfterMs", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = wi7.f38818j;
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{hl8Var, kf4VarArr[1].getValue(), hl8Var, fy5.m3837z(hl8Var), fy5.m3837z(hl8Var), kf4VarArr[5].getValue(), fy5.m3837z(hl8Var), ru4Var, fy5.m3837z(ru4Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = wi7.f38818j;
        Object obj = null;
        Long l = null;
        String strMo2668n = null;
        dj7 dj7Var = null;
        String strMo2668n2 = null;
        String str = null;
        String str2 = null;
        List list = null;
        long jMo2657D = 0;
        int i = 0;
        boolean z = true;
        String str3 = null;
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
                    dj7Var = (dj7) yi1VarMo2661c.mo2672r(g48Var, 1, (a74) kf4VarArr[1].getValue(), dj7Var);
                    i |= 2;
                    break;
                case 2:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 3, hl8.f12990a, str);
                    i |= 8;
                    break;
                case 4:
                    str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 4, hl8.f12990a, str2);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 5, (a74) kf4VarArr[5].getValue(), list);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    str3 = (String) yi1VarMo2661c.mo2678x(g48Var, 6, hl8.f12990a, str3);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 7);
                    i |= 128;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    l = (Long) yi1VarMo2661c.mo2678x(g48Var, 8, ru4.f31152a, l);
                    i |= 256;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return obj;
            }
            obj = null;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new wi7(i, strMo2668n, dj7Var, strMo2668n2, str, str2, list, str3, jMo2657D, l);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        wi7 wi7Var = (wi7) obj;
        wi7Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = wi7.f38818j;
        String str = wi7Var.f38819a;
        Long l = wi7Var.f38827i;
        String str2 = wi7Var.f38825g;
        List list = wi7Var.f38824f;
        String str3 = wi7Var.f38823e;
        String str4 = wi7Var.f38822d;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo161p(g48Var, 1, (a74) kf4VarArr[1].getValue(), wi7Var.f38820b);
        zi1VarMo148c.mo170y(g48Var, 2, wi7Var.f38821c);
        if (zi1VarMo148c.mo151f(g48Var) || str4 != null) {
            zi1VarMo148c.mo134B(g48Var, 3, hl8.f12990a, str4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str3 != null) {
            zi1VarMo148c.mo134B(g48Var, 4, hl8.f12990a, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list, wn2.f38991i)) {
            zi1VarMo148c.mo161p(g48Var, 5, (a74) kf4VarArr[5].getValue(), list);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 6, hl8.f12990a, str2);
        }
        zi1VarMo148c.mo155j(g48Var, 7, wi7Var.f38826h);
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 8, ru4.f31152a, l);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
