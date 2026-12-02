package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w43 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final w43 f38112a;
    private static final g48 descriptor;

    static {
        w43 w43Var = new w43();
        f38112a = w43Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.FriendsPresencePage", w43Var, 6);
        ps6Var.m8493l("items", true);
        ps6Var.m8493l("totalItems", true);
        ps6Var.m8493l("page", true);
        ps6Var.m8493l("pageSize", true);
        ps6Var.m8493l("totalPages", true);
        ps6Var.m8493l("serverTime", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        ru4 ru4Var = ru4.f31152a;
        v04 v04Var = v04.f36362a;
        return new a74[]{y43.f41282g[0].getValue(), ru4Var, v04Var, v04Var, v04Var, ru4Var};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = y43.f41282g;
        int i = 0;
        int iMo2673s = 0;
        int iMo2673s2 = 0;
        int iMo2673s3 = 0;
        List list = null;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    break;
                case 0:
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 0, (a74) kf4VarArr[0].getValue(), list);
                    i |= 1;
                    break;
                case 1:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    iMo2673s2 = yi1VarMo2661c.mo2673s(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    iMo2673s3 = yi1VarMo2661c.mo2673s(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 5);
                    i |= 32;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new y43(i, list, jMo2657D, iMo2673s, iMo2673s2, iMo2673s3, jMo2657D2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        y43 y43Var = (y43) obj;
        y43Var.getClass();
        long j = y43Var.f41288f;
        int i = y43Var.f41287e;
        int i2 = y43Var.f41286d;
        int i3 = y43Var.f41285c;
        long j2 = y43Var.f41284b;
        List list = y43Var.f41283a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = y43.f41282g;
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list, wn2.f38991i)) {
            zi1VarMo148c.mo161p(g48Var, 0, (a74) kf4VarArr[0].getValue(), list);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j2 != 0) {
            zi1VarMo148c.mo155j(g48Var, 1, j2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || i3 != 1) {
            zi1VarMo148c.mo169x(2, i3, g48Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || i2 != 50) {
            zi1VarMo148c.mo169x(3, i2, g48Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || i != 0) {
            zi1VarMo148c.mo169x(4, i, g48Var);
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
