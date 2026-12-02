package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jb4 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final jb4 f15986a;
    private static final g48 descriptor;

    static {
        jb4 jb4Var = new jb4();
        f15986a = jb4Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.LaneCombinedSearchResponse", jb4Var, 2);
        ps6Var.m8493l("results", false);
        ps6Var.m8493l("searchToken", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{lb4.f19500c[0].getValue(), fy5.m3837z(hl8.f12990a)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = lb4.f19500c;
        boolean z = true;
        int i = 0;
        List list = null;
        String str = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 0, (a74) kf4VarArr[0].getValue(), list);
                i |= 1;
            } else {
                if (iMo3317j != 1) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                str = (String) yi1VarMo2661c.mo2678x(g48Var, 1, hl8.f12990a, str);
                i |= 2;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new lb4(i, str, list);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        lb4 lb4Var = (lb4) obj;
        lb4Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        a74 a74Var = (a74) lb4.f19500c[0].getValue();
        List list = lb4Var.f19501a;
        String str = lb4Var.f19502b;
        zi1VarMo148c.mo161p(g48Var, 0, a74Var, list);
        if (zi1VarMo148c.mo151f(g48Var) || str != null) {
            zi1VarMo148c.mo134B(g48Var, 1, hl8.f12990a, str);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
