package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u00 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final u00 f34923a;
    private static final g48 descriptor;

    static {
        u00 u00Var = new u00();
        f34923a = u00Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.ArtistCandle", u00Var, 4);
        ps6Var.m8493l("id", false);
        ps6Var.m8493l("text", false);
        ps6Var.m8493l("timestamp", false);
        ps6Var.m8493l("author", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        a74 a74VarM3837z = fy5.m3837z(pe9.f27205a);
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, ru4.f31152a, a74VarM3837z};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        re9 re9Var = null;
        long jMo2657D = 0;
        boolean z = true;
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
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 2);
                i |= 4;
            } else {
                if (iMo3317j != 3) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                re9Var = (re9) yi1VarMo2661c.mo2678x(g48Var, 3, pe9.f27205a, re9Var);
                i |= 8;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new w00(i, strMo2668n, strMo2668n2, jMo2657D, re9Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        w00 w00Var = (w00) obj;
        w00Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo170y(g48Var, 0, w00Var.f37886a);
        zi1VarMo148c.mo170y(g48Var, 1, w00Var.f37887b);
        zi1VarMo148c.mo155j(g48Var, 2, w00Var.f37888c);
        zi1VarMo148c.mo134B(g48Var, 3, pe9.f27205a, w00Var.f37889d);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
