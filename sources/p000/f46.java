package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f46 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final f46 f8800a;
    private static final g48 descriptor;

    static {
        f46 f46Var = new f46();
        f8800a = f46Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.PlatformImportTrackPreview", f46Var, 5);
        ps6Var.m8493l("songId", false);
        ps6Var.m8493l("coverUrl", false);
        ps6Var.m8493l("title", false);
        ps6Var.m8493l("artistsDisplayedName", false);
        ps6Var.m8493l("platform", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, fy5.m3837z(hl8Var), fy5.m3837z(hl8Var), fy5.m3837z(hl8Var), fy5.m3837z(hl8Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        String strMo2668n = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                str = (String) yi1VarMo2661c.mo2678x(g48Var, 1, hl8.f12990a, str);
                i |= 2;
            } else if (iMo3317j == 2) {
                str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 2, hl8.f12990a, str2);
                i |= 4;
            } else if (iMo3317j == 3) {
                str3 = (String) yi1VarMo2661c.mo2678x(g48Var, 3, hl8.f12990a, str3);
                i |= 8;
            } else {
                if (iMo3317j != 4) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                str4 = (String) yi1VarMo2661c.mo2678x(g48Var, 4, hl8.f12990a, str4);
                i |= 16;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new h46(i, strMo2668n, str, str2, str3, str4);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        h46 h46Var = (h46) obj;
        h46Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo170y(g48Var, 0, h46Var.f12164a);
        hl8 hl8Var = hl8.f12990a;
        zi1VarMo148c.mo134B(g48Var, 1, hl8Var, h46Var.f12165b);
        zi1VarMo148c.mo134B(g48Var, 2, hl8Var, h46Var.f12166c);
        zi1VarMo148c.mo134B(g48Var, 3, hl8Var, h46Var.f12167d);
        zi1VarMo148c.mo134B(g48Var, 4, hl8Var, h46Var.f12168e);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
