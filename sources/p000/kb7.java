package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kb7 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final kb7 f17571a;
    private static final g48 descriptor;

    static {
        kb7 kb7Var = new kb7();
        f17571a = kb7Var;
        ps6 ps6Var = new ps6("PROXY_REQUEST", kb7Var, 5);
        ps6Var.m8493l("requestId", false);
        ps6Var.m8493l("url", false);
        ps6Var.m8493l("method", true);
        ps6Var.m8493l("headers", true);
        ps6Var.m8493l("body", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = mb7.f21153f;
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, hl8Var, kf4VarArr[3].getValue(), fy5.m3837z(hl8Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = mb7.f21153f;
        boolean z = true;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        Map map = null;
        String str = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 1);
                i |= 2;
            } else if (iMo3317j == 2) {
                strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 2);
                i |= 4;
            } else if (iMo3317j == 3) {
                map = (Map) yi1VarMo2661c.mo2672r(g48Var, 3, (a74) kf4VarArr[3].getValue(), map);
                i |= 8;
            } else {
                if (iMo3317j != 4) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                str = (String) yi1VarMo2661c.mo2678x(g48Var, 4, hl8.f12990a, str);
                i |= 16;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new mb7(i, strMo2668n, strMo2668n2, strMo2668n3, map, str);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        mb7 mb7Var = (mb7) obj;
        mb7Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = mb7.f21153f;
        String str = mb7Var.f21154a;
        String str2 = mb7Var.f21158e;
        Map map = mb7Var.f21157d;
        String str3 = mb7Var.f21156c;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, mb7Var.f21155b);
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str3, "GET")) {
            zi1VarMo148c.mo170y(g48Var, 2, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(map, xn2.f40641i)) {
            zi1VarMo148c.mo161p(g48Var, 3, (a74) kf4VarArr[3].getValue(), map);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 4, hl8.f12990a, str2);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
