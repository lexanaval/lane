package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jr0 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final jr0 f16701a;
    private static final g48 descriptor;

    static {
        jr0 jr0Var = new jr0();
        f16701a = jr0Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.BadgeOwner", jr0Var, 5);
        ps6Var.m8493l("laneId", false);
        ps6Var.m8493l("displayedName", false);
        ps6Var.m8493l("userName", false);
        ps6Var.m8493l("serial", false);
        ps6Var.m8493l("avatarUrl", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, hl8Var, v04.f36362a, fy5.m3837z(hl8Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        int iMo2673s = 0;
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
                iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 3);
                i |= 8;
            } else {
                if (iMo3317j != 4) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                str = (String) yi1VarMo2661c.mo2678x(g48Var, 4, hl8.f12990a, str);
                i |= 16;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new lr0(i, iMo2673s, strMo2668n, strMo2668n2, strMo2668n3, str);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        lr0 lr0Var = (lr0) obj;
        lr0Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = lr0Var.f20255a;
        String str2 = lr0Var.f20259e;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, lr0Var.f20256b);
        zi1VarMo148c.mo170y(g48Var, 2, lr0Var.f20257c);
        zi1VarMo148c.mo169x(3, lr0Var.f20258d, g48Var);
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 4, hl8.f12990a, str2);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
