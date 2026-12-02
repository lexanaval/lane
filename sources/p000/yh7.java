package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yh7 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final yh7 f41887a;
    private static final g48 descriptor;

    static {
        yh7 yh7Var = new yh7();
        f41887a = yh7Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.RecommendationSettings", yh7Var, 6);
        ps6Var.m8493l("useListeningHistory", true);
        ps6Var.m8493l("ignoredPlaylistIds", true);
        ps6Var.m8493l("preferredLanguages", true);
        ps6Var.m8493l("preferredGenres", true);
        ps6Var.m8493l("discoveryLevel", true);
        ps6Var.m8493l("updatedAt", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = ai7.f864g;
        return new a74[]{ny0.f24549a, kf4VarArr[1].getValue(), kf4VarArr[2].getValue(), kf4VarArr[3].getValue(), kf4VarArr[4].getValue(), ru4.f31152a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = ai7.f864g;
        int i = 0;
        boolean zMo2679y = false;
        List list = null;
        List list2 = null;
        List list3 = null;
        xf7 xf7Var = null;
        long jMo2657D = 0;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    break;
                case 0:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 0);
                    i |= 1;
                    break;
                case 1:
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 1, (a74) kf4VarArr[1].getValue(), list);
                    i |= 2;
                    break;
                case 2:
                    list2 = (List) yi1VarMo2661c.mo2672r(g48Var, 2, (a74) kf4VarArr[2].getValue(), list2);
                    i |= 4;
                    break;
                case 3:
                    list3 = (List) yi1VarMo2661c.mo2672r(g48Var, 3, (a74) kf4VarArr[3].getValue(), list3);
                    i |= 8;
                    break;
                case 4:
                    xf7Var = (xf7) yi1VarMo2661c.mo2672r(g48Var, 4, (a74) kf4VarArr[4].getValue(), xf7Var);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 5);
                    i |= 32;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new ai7(i, zMo2679y, list, list2, list3, xf7Var, jMo2657D);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        ai7 ai7Var = (ai7) obj;
        ai7Var.getClass();
        long j = ai7Var.f870f;
        xf7 xf7Var = ai7Var.f869e;
        List list = ai7Var.f868d;
        List list2 = ai7Var.f867c;
        List list3 = ai7Var.f866b;
        boolean z = ai7Var.f865a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = ai7.f864g;
        if (zi1VarMo148c.mo151f(g48Var) || !z) {
            zi1VarMo148c.mo159n(g48Var, 0, z);
        }
        boolean zMo151f = zi1VarMo148c.mo151f(g48Var);
        wn2 wn2Var = wn2.f38991i;
        if (zMo151f || !z14.m12812k(list3, wn2Var)) {
            zi1VarMo148c.mo161p(g48Var, 1, (a74) kf4VarArr[1].getValue(), list3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list2, wn2Var)) {
            zi1VarMo148c.mo161p(g48Var, 2, (a74) kf4VarArr[2].getValue(), list2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list, wn2Var)) {
            zi1VarMo148c.mo161p(g48Var, 3, (a74) kf4VarArr[3].getValue(), list);
        }
        if (zi1VarMo148c.mo151f(g48Var) || xf7Var != xf7.f40251k) {
            zi1VarMo148c.mo161p(g48Var, 4, (a74) kf4VarArr[4].getValue(), xf7Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j != 0) {
            zi1VarMo148c.mo155j(g48Var, 5, j);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
