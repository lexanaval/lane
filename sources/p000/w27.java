package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w27 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final w27 f38053a;
    private static final g48 descriptor;

    static {
        w27 w27Var = new w27();
        f38053a = w27Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.PresenceUpdateResponse", w27Var, 5);
        ps6Var.m8493l("status", false);
        ps6Var.m8493l("accepted", false);
        ps6Var.m8493l("sequence", true);
        ps6Var.m8493l("serverTime", false);
        ps6Var.m8493l("onlineUntil", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{hl8.f12990a, ny0.f24549a, fy5.m3837z(ru4Var), ru4Var, ru4Var};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        int i = 0;
        boolean zMo2679y = false;
        String strMo2668n = null;
        Long l = null;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 1);
                i |= 2;
            } else if (iMo3317j == 2) {
                l = (Long) yi1VarMo2661c.mo2678x(g48Var, 2, ru4.f31152a, l);
                i |= 4;
            } else if (iMo3317j == 3) {
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 3);
                i |= 8;
            } else {
                if (iMo3317j != 4) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 4);
                i |= 16;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new y27(i, strMo2668n, zMo2679y, l, jMo2657D, jMo2657D2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        y27 y27Var = (y27) obj;
        y27Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = y27Var.f41218a;
        Long l = y27Var.f41220c;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo159n(g48Var, 1, y27Var.f41219b);
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 2, ru4.f31152a, l);
        }
        zi1VarMo148c.mo155j(g48Var, 3, y27Var.f41221d);
        zi1VarMo148c.mo155j(g48Var, 4, y27Var.f41222e);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
