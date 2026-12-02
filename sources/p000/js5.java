package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class js5 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final js5 f16737a;
    private static final g48 descriptor;

    static {
        js5 js5Var = new js5();
        f16737a = js5Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.OnboardingArtistDto", js5Var, 5);
        ps6Var.m8493l("id", false);
        ps6Var.m8493l("name", false);
        ps6Var.m8493l("avatarUrl", false);
        ps6Var.m8493l("platformName", true);
        ps6Var.m8493l("totalListens", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, hl8Var, fy5.m3837z(hl8Var), fy5.m3837z(ru4.f31152a)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        Long l = null;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String str = null;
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
                strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 2);
                i |= 4;
            } else if (iMo3317j == 3) {
                str = (String) yi1VarMo2661c.mo2678x(g48Var, 3, hl8.f12990a, str);
                i |= 8;
            } else {
                if (iMo3317j != 4) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                l = (Long) yi1VarMo2661c.mo2678x(g48Var, 4, ru4.f31152a, l);
                i |= 16;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new ls5(i, l, strMo2668n, strMo2668n2, strMo2668n3, str);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        ls5 ls5Var = (ls5) obj;
        ls5Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = ls5Var.f20328a;
        Long l = ls5Var.f20332e;
        String str2 = ls5Var.f20331d;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, ls5Var.f20329b);
        zi1VarMo148c.mo170y(g48Var, 2, ls5Var.f20330c);
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 3, hl8.f12990a, str2);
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
