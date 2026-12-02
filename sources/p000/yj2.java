package p000;

import java.util.List;
import java.util.Map;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yj2 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final yj2 f41959a;
    private static final g48 descriptor;

    static {
        yj2 yj2Var = new yj2();
        f41959a = yj2Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.EchoSummary", yj2Var, 9);
        ps6Var.m8493l("estimatedListeningSeconds", true);
        ps6Var.m8493l("durationCoveredPlays", false);
        ps6Var.m8493l("peakMonth", true);
        ps6Var.m8493l("months", false);
        ps6Var.m8493l("artistEstimatedListeningSeconds", false);
        ps6Var.m8493l("albumEstimatedListeningSeconds", false);
        ps6Var.m8493l("periodStart", false);
        ps6Var.m8493l("periodEndExclusive", false);
        ps6Var.m8493l("timezone", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = ak2.f958j;
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{fy5.m3837z(ru4Var), ru4Var, fy5.m3837z(v04.f36362a), kf4VarArr[3].getValue(), kf4VarArr[4].getValue(), kf4VarArr[5].getValue(), ru4Var, ru4Var, hl8.f12990a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = ak2.f958j;
        Object obj = null;
        int i = 0;
        Long l = null;
        Integer num = null;
        List list = null;
        Map map = null;
        String strMo2668n = null;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        long jMo2657D3 = 0;
        boolean z = true;
        Map map2 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    continue;
                case 0:
                    l = (Long) yi1VarMo2661c.mo2678x(g48Var, 0, ru4.f31152a, l);
                    i |= 1;
                    break;
                case 1:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    num = (Integer) yi1VarMo2661c.mo2678x(g48Var, 2, v04.f36362a, num);
                    i |= 4;
                    break;
                case 3:
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 3, (a74) kf4VarArr[3].getValue(), list);
                    i |= 8;
                    break;
                case 4:
                    map = (Map) yi1VarMo2661c.mo2672r(g48Var, 4, (a74) kf4VarArr[4].getValue(), map);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    map2 = (Map) yi1VarMo2661c.mo2672r(g48Var, 5, (a74) kf4VarArr[5].getValue(), map2);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 6);
                    i |= 64;
                    continue;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    jMo2657D3 = yi1VarMo2661c.mo2657D(g48Var, 7);
                    i |= 128;
                    continue;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 8);
                    i |= 256;
                    continue;
                default:
                    bf2.m1137g(iMo3317j);
                    return obj;
            }
            obj = null;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new ak2(i, l, jMo2657D, num, list, map, map2, jMo2657D2, jMo2657D3, strMo2668n);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        ak2 ak2Var = (ak2) obj;
        ak2Var.getClass();
        Long l = ak2Var.f959a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = ak2.f958j;
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 0, ru4.f31152a, l);
        }
        long j = ak2Var.f960b;
        Integer num = ak2Var.f961c;
        zi1VarMo148c.mo155j(g48Var, 1, j);
        if (zi1VarMo148c.mo151f(g48Var) || num != null) {
            zi1VarMo148c.mo134B(g48Var, 2, v04.f36362a, num);
        }
        zi1VarMo148c.mo161p(g48Var, 3, (a74) kf4VarArr[3].getValue(), ak2Var.f962d);
        zi1VarMo148c.mo161p(g48Var, 4, (a74) kf4VarArr[4].getValue(), ak2Var.f963e);
        zi1VarMo148c.mo161p(g48Var, 5, (a74) kf4VarArr[5].getValue(), ak2Var.f964f);
        zi1VarMo148c.mo155j(g48Var, 6, ak2Var.f965g);
        zi1VarMo148c.mo155j(g48Var, 7, ak2Var.f966h);
        zi1VarMo148c.mo170y(g48Var, 8, ak2Var.f967i);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
