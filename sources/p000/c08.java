package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c08 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final c08 f3517a;
    private static final g48 descriptor;

    static {
        c08 c08Var = new c08();
        f3517a = c08Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.repository.SearchHistorySnapshot", c08Var, 2);
        ps6Var.m8493l("items", true);
        ps6Var.m8493l("pending", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = e08.f6991c;
        return new a74[]{kf4VarArr[0].getValue(), kf4VarArr[1].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = e08.f6991c;
        boolean z = true;
        int i = 0;
        List list = null;
        List list2 = null;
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
                list2 = (List) yi1VarMo2661c.mo2672r(g48Var, 1, (a74) kf4VarArr[1].getValue(), list2);
                i |= 2;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new e08(i, list, list2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        e08 e08Var = (e08) obj;
        e08Var.getClass();
        List list = e08Var.f6993b;
        List list2 = e08Var.f6992a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = e08.f6991c;
        boolean zMo151f = zi1VarMo148c.mo151f(g48Var);
        wn2 wn2Var = wn2.f38991i;
        if (zMo151f || !z14.m12812k(list2, wn2Var)) {
            zi1VarMo148c.mo161p(g48Var, 0, (a74) kf4VarArr[0].getValue(), list2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list, wn2Var)) {
            zi1VarMo148c.mo161p(g48Var, 1, (a74) kf4VarArr[1].getValue(), list);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
