package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oh3 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final oh3 f25388a;
    private static final g48 descriptor;

    static {
        oh3 oh3Var = new oh3();
        f25388a = oh3Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.HomePersonalWave", oh3Var, 9);
        ps6Var.m8493l("id", false);
        ps6Var.m8493l("period", false);
        ps6Var.m8493l("timezone", false);
        ps6Var.m8493l("greeting", false);
        ps6Var.m8493l("periodStartedAt", false);
        ps6Var.m8493l("refreshAt", false);
        ps6Var.m8493l("source", false);
        ps6Var.m8493l("mode", false);
        ps6Var.m8493l("artworks", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = qh3.f28807j;
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{hl8Var, hl8Var, hl8Var, hl8Var, ru4Var, ru4Var, xi7.f40385a, kf4VarArr[7].getValue(), kf4VarArr[8].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = qh3.f28807j;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        ti7 ti7Var = null;
        boolean z = true;
        List list = null;
        zi7 zi7Var = null;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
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
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 5);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    zi7Var = (zi7) yi1VarMo2661c.mo2672r(g48Var, 6, xi7.f40385a, zi7Var);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    ti7Var = (ti7) yi1VarMo2661c.mo2672r(g48Var, 7, (a74) kf4VarArr[7].getValue(), ti7Var);
                    i |= 128;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 8, (a74) kf4VarArr[8].getValue(), list);
                    i |= 256;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new qh3(i, strMo2668n, strMo2668n2, strMo2668n3, strMo2668n4, jMo2657D, jMo2657D2, zi7Var, ti7Var, list);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        qh3 qh3Var = (qh3) obj;
        qh3Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = qh3.f28807j;
        String str = qh3Var.f28808a;
        List list = qh3Var.f28816i;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, qh3Var.f28809b);
        zi1VarMo148c.mo170y(g48Var, 2, qh3Var.f28810c);
        zi1VarMo148c.mo170y(g48Var, 3, qh3Var.f28811d);
        zi1VarMo148c.mo155j(g48Var, 4, qh3Var.f28812e);
        zi1VarMo148c.mo155j(g48Var, 5, qh3Var.f28813f);
        zi1VarMo148c.mo161p(g48Var, 6, xi7.f40385a, qh3Var.f28814g);
        zi1VarMo148c.mo161p(g48Var, 7, (a74) kf4VarArr[7].getValue(), qh3Var.f28815h);
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list, wn2.f38991i)) {
            zi1VarMo148c.mo161p(g48Var, 8, (a74) kf4VarArr[8].getValue(), list);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
