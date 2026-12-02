package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class md0 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final md0 f22029a;
    private static final g48 descriptor;

    static {
        md0 md0Var = new md0();
        f22029a = md0Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.AuthSessionsPage", md0Var, 3);
        ps6Var.m8493l("maxDevices", true);
        ps6Var.m8493l("currentSessionId", false);
        ps6Var.m8493l("sessions", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{v04.f36362a, hl8.f12990a, od0.f25228d[2].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = od0.f25228d;
        boolean z = true;
        int i = 0;
        int iMo2673s = 0;
        String strMo2668n = null;
        List list = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 1);
                i |= 2;
            } else {
                if (iMo3317j != 2) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 2, (a74) kf4VarArr[2].getValue(), list);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new od0(i, iMo2673s, strMo2668n, list);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        od0 od0Var = (od0) obj;
        od0Var.getClass();
        int i = od0Var.f25229a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = od0.f25228d;
        if (zi1VarMo148c.mo151f(g48Var) || i != 3) {
            zi1VarMo148c.mo169x(0, i, g48Var);
        }
        zi1VarMo148c.mo170y(g48Var, 1, od0Var.f25230b);
        zi1VarMo148c.mo161p(g48Var, 2, (a74) kf4VarArr[2].getValue(), od0Var.f25231c);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
