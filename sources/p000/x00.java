package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x00 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final x00 f39492a;
    private static final g48 descriptor;

    static {
        x00 x00Var = new x00();
        f39492a = x00Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.ArtistCandleStateResponse", x00Var, 2);
        ps6Var.m8493l("candle", true);
        ps6Var.m8493l("totalCandles", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{fy5.m3837z(u00.f34923a), ru4.f31152a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        long jMo2657D = 0;
        boolean z = true;
        int i = 0;
        w00 w00Var = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                w00Var = (w00) yi1VarMo2661c.mo2678x(g48Var, 0, u00.f34923a, w00Var);
                i |= 1;
            } else {
                if (iMo3317j != 1) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 1);
                i |= 2;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new z00(i, w00Var, jMo2657D);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        z00 z00Var = (z00) obj;
        z00Var.getClass();
        w00 w00Var = z00Var.f42558a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        if (zi1VarMo148c.mo151f(g48Var) || w00Var != null) {
            zi1VarMo148c.mo134B(g48Var, 0, u00.f34923a, w00Var);
        }
        zi1VarMo148c.mo155j(g48Var, 1, z00Var.f42559b);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
