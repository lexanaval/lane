package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hh3 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final hh3 f12800a;
    private static final g48 descriptor;

    static {
        hh3 hh3Var = new hh3();
        f12800a = hh3Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.HomeFeedSection", hh3Var, 7);
        ps6Var.m8493l("id", false);
        ps6Var.m8493l("title", false);
        ps6Var.m8493l("type", true);
        ps6Var.m8493l("content", false);
        ps6Var.m8493l("context", true);
        ps6Var.m8493l("renderType", true);
        ps6Var.m8493l("personalWave", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = jh3.f16235h;
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, hl8Var, kf4VarArr[3].getValue(), fy5.m3837z(sg3.f32239a), hl8Var, fy5.m3837z(oh3.f25388a)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = jh3.f16235h;
        Object obj = null;
        boolean z = true;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        List list = null;
        ug3 ug3Var = null;
        String strMo2668n4 = null;
        qh3 qh3Var = null;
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
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 3, (a74) kf4VarArr[3].getValue(), list);
                    i |= 8;
                    break;
                case 4:
                    ug3Var = (ug3) yi1VarMo2661c.mo2678x(g48Var, 4, sg3.f32239a, ug3Var);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 5);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    qh3Var = (qh3) yi1VarMo2661c.mo2678x(g48Var, 6, oh3.f25388a, qh3Var);
                    i |= 64;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return obj;
            }
            obj = null;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new jh3(i, strMo2668n, strMo2668n2, strMo2668n3, list, ug3Var, strMo2668n4, qh3Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        jh3 jh3Var = (jh3) obj;
        jh3Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = jh3.f16235h;
        String str = jh3Var.f16236a;
        qh3 qh3Var = jh3Var.f16242g;
        String str2 = jh3Var.f16241f;
        ug3 ug3Var = jh3Var.f16240e;
        String str3 = jh3Var.f16238c;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, jh3Var.f16237b);
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str3, "mixed")) {
            zi1VarMo148c.mo170y(g48Var, 2, str3);
        }
        zi1VarMo148c.mo161p(g48Var, 3, (a74) kf4VarArr[3].getValue(), jh3Var.f16239d);
        if (zi1VarMo148c.mo151f(g48Var) || ug3Var != null) {
            zi1VarMo148c.mo134B(g48Var, 4, sg3.f32239a, ug3Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str2, "horizontal_list")) {
            zi1VarMo148c.mo170y(g48Var, 5, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || qh3Var != null) {
            zi1VarMo148c.mo134B(g48Var, 6, oh3.f25388a, qh3Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
