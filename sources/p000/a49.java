package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a49 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final a49 f155a;
    private static final g48 descriptor;

    static {
        a49 a49Var = new a49();
        f155a = a49Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.TrackListenRequest", a49Var, 2);
        ps6Var.m8493l("token", false);
        ps6Var.m8493l("checkpoint", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{hl8.f12990a, fy5.m3837z(w56.f38248a)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        String strMo2668n = null;
        y56 y56Var = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                i |= 1;
            } else {
                if (iMo3317j != 1) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                y56Var = (y56) yi1VarMo2661c.mo2678x(g48Var, 1, w56.f38248a, y56Var);
                i |= 2;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new c49(i, strMo2668n, y56Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        c49 c49Var = (c49) obj;
        c49Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo170y(g48Var, 0, c49Var.f3705a);
        y56 y56Var = c49Var.f3706b;
        if (y56Var != null) {
            zi1VarMo148c.mo134B(g48Var, 1, w56.f38248a, y56Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
