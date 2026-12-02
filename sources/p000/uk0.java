package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uk0 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final uk0 f35806a;
    private static final g48 descriptor;

    static {
        uk0 uk0Var = new uk0();
        f35806a = uk0Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.BadgeCamera", uk0Var, 4);
        ps6Var.m8493l("projection", false);
        ps6Var.m8493l("verticalFovDegrees", false);
        ps6Var.m8493l("distance", false);
        ps6Var.m8493l("target", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = wk0.f38854e;
        ra2 ra2Var = ra2.f30197a;
        return new a74[]{hl8.f12990a, ra2Var, ra2Var, kf4VarArr[3].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = wk0.f38854e;
        int i = 0;
        String strMo2668n = null;
        List list = null;
        double dMo2654A = 0.0d;
        double dMo2654A2 = 0.0d;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                dMo2654A = yi1VarMo2661c.mo2654A(g48Var, 1);
                i |= 2;
            } else if (iMo3317j == 2) {
                dMo2654A2 = yi1VarMo2661c.mo2654A(g48Var, 2);
                i |= 4;
            } else {
                if (iMo3317j != 3) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 3, (a74) kf4VarArr[3].getValue(), list);
                i |= 8;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new wk0(i, strMo2668n, dMo2654A, dMo2654A2, list);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        wk0 wk0Var = (wk0) obj;
        wk0Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = wk0.f38854e;
        zi1VarMo148c.mo170y(g48Var, 0, wk0Var.f38855a);
        zi1VarMo148c.mo163r(g48Var, 1, wk0Var.f38856b);
        zi1VarMo148c.mo163r(g48Var, 2, wk0Var.f38857c);
        zi1VarMo148c.mo161p(g48Var, 3, (a74) kf4VarArr[3].getValue(), wk0Var.f38858d);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
