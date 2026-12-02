package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gf2 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final gf2 f11005a;
    private static final g48 descriptor;

    static {
        gf2 gf2Var = new gf2();
        f11005a = gf2Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.EchoArtistData", gf2Var, 5);
        ps6Var.m8493l("id", false);
        ps6Var.m8493l("displayName", false);
        ps6Var.m8493l("portrait", true);
        ps6Var.m8493l("plays", true);
        ps6Var.m8493l("listeningSeconds", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        a74 a74VarM3837z = fy5.m3837z(lg2.f19713a);
        ru4 ru4Var = ru4.f31152a;
        a74 a74VarM3837z2 = fy5.m3837z(ru4Var);
        a74 a74VarM3837z3 = fy5.m3837z(ru4Var);
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, a74VarM3837z, a74VarM3837z2, a74VarM3837z3};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        ng2 ng2Var = null;
        Long l = null;
        Long l2 = null;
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
                ng2Var = (ng2) yi1VarMo2661c.mo2678x(g48Var, 2, lg2.f19713a, ng2Var);
                i |= 4;
            } else if (iMo3317j == 3) {
                l = (Long) yi1VarMo2661c.mo2678x(g48Var, 3, ru4.f31152a, l);
                i |= 8;
            } else {
                if (iMo3317j != 4) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                l2 = (Long) yi1VarMo2661c.mo2678x(g48Var, 4, ru4.f31152a, l2);
                i |= 16;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new if2(i, strMo2668n, strMo2668n2, ng2Var, l, l2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        if2 if2Var = (if2) obj;
        if2Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = if2Var.f14471a;
        Long l = if2Var.f14475e;
        Long l2 = if2Var.f14474d;
        ng2 ng2Var = if2Var.f14473c;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, if2Var.f14472b);
        if (zi1VarMo148c.mo151f(g48Var) || ng2Var != null) {
            zi1VarMo148c.mo134B(g48Var, 2, lg2.f19713a, ng2Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l2 != null) {
            zi1VarMo148c.mo134B(g48Var, 3, ru4.f31152a, l2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 4, ru4.f31152a, l);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
