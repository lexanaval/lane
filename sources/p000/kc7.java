package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kc7 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final kc7 f17610a;
    private static final g48 descriptor;

    static {
        kc7 kc7Var = new kc7();
        f17610a = kc7Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.PushCapabilitiesResponse", kc7Var, 7);
        ps6Var.m8493l("registrationVersion", false);
        ps6Var.m8493l("payloadVersion", false);
        ps6Var.m8493l("providers", false);
        ps6Var.m8493l("platforms", false);
        ps6Var.m8493l("deviceScoped", false);
        ps6Var.m8493l("sessionBound", false);
        ps6Var.m8493l("unregisterSupported", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = mc7.f22003h;
        v04 v04Var = v04.f36362a;
        ny0 ny0Var = ny0.f24549a;
        return new a74[]{v04Var, v04Var, kf4VarArr[2].getValue(), kf4VarArr[3].getValue(), ny0Var, ny0Var, ny0Var};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = mc7.f22003h;
        Object obj = null;
        boolean z = true;
        int i = 0;
        int iMo2673s = 0;
        int iMo2673s2 = 0;
        boolean zMo2679y = false;
        boolean zMo2679y2 = false;
        boolean zMo2679y3 = false;
        List list = null;
        List list2 = null;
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
                    iMo2673s2 = yi1VarMo2661c.mo2673s(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 2, (a74) kf4VarArr[2].getValue(), list);
                    i |= 4;
                    break;
                case 3:
                    list2 = (List) yi1VarMo2661c.mo2672r(g48Var, 3, (a74) kf4VarArr[3].getValue(), list2);
                    i |= 8;
                    break;
                case 4:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 4);
                    i |= 16;
                    continue;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    zMo2679y2 = yi1VarMo2661c.mo2679y(g48Var, 5);
                    i |= 32;
                    continue;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    zMo2679y3 = yi1VarMo2661c.mo2679y(g48Var, 6);
                    i |= 64;
                    continue;
                default:
                    bf2.m1137g(iMo3317j);
                    return obj;
            }
            obj = null;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new mc7(i, iMo2673s, iMo2673s2, list, list2, zMo2679y, zMo2679y2, zMo2679y3);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        mc7 mc7Var = (mc7) obj;
        mc7Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = mc7.f22003h;
        zi1VarMo148c.mo169x(0, mc7Var.f22004a, g48Var);
        zi1VarMo148c.mo169x(1, mc7Var.f22005b, g48Var);
        zi1VarMo148c.mo161p(g48Var, 2, (a74) kf4VarArr[2].getValue(), mc7Var.f22006c);
        zi1VarMo148c.mo161p(g48Var, 3, (a74) kf4VarArr[3].getValue(), mc7Var.f22007d);
        zi1VarMo148c.mo159n(g48Var, 4, mc7Var.f22008e);
        zi1VarMo148c.mo159n(g48Var, 5, mc7Var.f22009f);
        zi1VarMo148c.mo159n(g48Var, 6, mc7Var.f22010g);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
