package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ab4 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final ab4 f460a;
    private static final g48 descriptor;

    static {
        ab4 ab4Var = new ab4();
        f460a = ab4Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.LaneArtistCustoms", ab4Var, 3);
        ps6Var.m8493l("videoHeaders", true);
        ps6Var.m8493l("badges", true);
        ps6Var.m8493l("ripInfo", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = cb4.f4029d;
        return new a74[]{kf4VarArr[0].getValue(), kf4VarArr[1].getValue(), fy5.m3837z(gb4.f10813a)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = cb4.f4029d;
        boolean z = true;
        int i = 0;
        List list = null;
        List list2 = null;
        ib4 ib4Var = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 0, (a74) kf4VarArr[0].getValue(), list);
                i |= 1;
            } else if (iMo3317j == 1) {
                list2 = (List) yi1VarMo2661c.mo2672r(g48Var, 1, (a74) kf4VarArr[1].getValue(), list2);
                i |= 2;
            } else {
                if (iMo3317j != 2) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                ib4Var = (ib4) yi1VarMo2661c.mo2678x(g48Var, 2, gb4.f10813a, ib4Var);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new cb4(i, list, list2, ib4Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        cb4 cb4Var = (cb4) obj;
        cb4Var.getClass();
        ib4 ib4Var = cb4Var.f4032c;
        List list = cb4Var.f4031b;
        List list2 = cb4Var.f4030a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = cb4.f4029d;
        boolean zMo151f = zi1VarMo148c.mo151f(g48Var);
        wn2 wn2Var = wn2.f38991i;
        if (zMo151f || !z14.m12812k(list2, wn2Var)) {
            zi1VarMo148c.mo161p(g48Var, 0, (a74) kf4VarArr[0].getValue(), list2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list, wn2Var)) {
            zi1VarMo148c.mo161p(g48Var, 1, (a74) kf4VarArr[1].getValue(), list);
        }
        if (zi1VarMo148c.mo151f(g48Var) || ib4Var != null) {
            zi1VarMo148c.mo134B(g48Var, 2, gb4.f10813a, ib4Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
