package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vg2 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final vg2 f37016a;
    private static final g48 descriptor;

    static {
        vg2 vg2Var = new vg2();
        f37016a = vg2Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.EchoMonthSummary", vg2Var, 3);
        ps6Var.m8493l("month", false);
        ps6Var.m8493l("plays", true);
        ps6Var.m8493l("estimatedListeningSeconds", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{v04.f36362a, fy5.m3837z(ru4Var), fy5.m3837z(ru4Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        int iMo2673s = 0;
        Long l = null;
        Long l2 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                l = (Long) yi1VarMo2661c.mo2678x(g48Var, 1, ru4.f31152a, l);
                i |= 2;
            } else {
                if (iMo3317j != 2) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                l2 = (Long) yi1VarMo2661c.mo2678x(g48Var, 2, ru4.f31152a, l2);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new xg2(i, iMo2673s, l, l2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        xg2 xg2Var = (xg2) obj;
        xg2Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        int i = xg2Var.f40270a;
        Long l = xg2Var.f40272c;
        Long l2 = xg2Var.f40271b;
        zi1VarMo148c.mo169x(0, i, g48Var);
        if (zi1VarMo148c.mo151f(g48Var) || l2 != null) {
            zi1VarMo148c.mo134B(g48Var, 1, ru4.f31152a, l2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 2, ru4.f31152a, l);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
