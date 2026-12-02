package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gb4 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final gb4 f10813a;
    private static final g48 descriptor;

    static {
        gb4 gb4Var = new gb4();
        f10813a = gb4Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.LaneArtistRIPInfo", gb4Var, 5);
        ps6Var.m8493l("startDate", false);
        ps6Var.m8493l("endDate", false);
        ps6Var.m8493l("additionalText", true);
        ps6Var.m8493l("imageUrl", true);
        ps6Var.m8493l("realName", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        a74 a74VarM3837z = fy5.m3837z(hl8Var);
        a74 a74VarM3837z2 = fy5.m3837z(hl8Var);
        a74 a74VarM3837z3 = fy5.m3837z(hl8Var);
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{ru4Var, ru4Var, a74VarM3837z, a74VarM3837z2, a74VarM3837z3};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        int i = 0;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 1);
                i |= 2;
            } else if (iMo3317j == 2) {
                str = (String) yi1VarMo2661c.mo2678x(g48Var, 2, hl8.f12990a, str);
                i |= 4;
            } else if (iMo3317j == 3) {
                str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 3, hl8.f12990a, str2);
                i |= 8;
            } else {
                if (iMo3317j != 4) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                str3 = (String) yi1VarMo2661c.mo2678x(g48Var, 4, hl8.f12990a, str3);
                i |= 16;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new ib4(i, jMo2657D, jMo2657D2, str, str2, str3);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        ib4 ib4Var = (ib4) obj;
        ib4Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        long j = ib4Var.f14187a;
        String str = ib4Var.f14191e;
        String str2 = ib4Var.f14190d;
        String str3 = ib4Var.f14189c;
        zi1VarMo148c.mo155j(g48Var, 0, j);
        zi1VarMo148c.mo155j(g48Var, 1, ib4Var.f14188b);
        if (zi1VarMo148c.mo151f(g48Var) || str3 != null) {
            zi1VarMo148c.mo134B(g48Var, 2, hl8.f12990a, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 3, hl8.f12990a, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str != null) {
            zi1VarMo148c.mo134B(g48Var, 4, hl8.f12990a, str);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
