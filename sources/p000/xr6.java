package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xr6 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final xr6 f40807a;
    private static final g48 descriptor;

    static {
        xr6 xr6Var = new xr6();
        f40807a = xr6Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.PlaylistTrackEditsResponse", xr6Var, 5);
        ps6Var.m8493l("playlistId", false);
        ps6Var.m8493l("requestId", false);
        ps6Var.m8493l("version", false);
        ps6Var.m8493l("appliedOperations", false);
        ps6Var.m8493l("tracksCount", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        v04 v04Var = v04.f36362a;
        return new a74[]{hl8Var, hl8Var, ru4.f31152a, v04Var, v04Var};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        int i = 0;
        int iMo2673s = 0;
        int iMo2673s2 = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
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
            } else if (iMo3317j == 3) {
                iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 3);
                i |= 8;
            } else {
                if (iMo3317j != 4) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                iMo2673s2 = yi1VarMo2661c.mo2673s(g48Var, 4);
                i |= 16;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new zr6(i, strMo2668n, strMo2668n2, jMo2657D, iMo2673s, iMo2673s2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        zr6 zr6Var = (zr6) obj;
        zr6Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo170y(g48Var, 0, zr6Var.f43813a);
        zi1VarMo148c.mo170y(g48Var, 1, zr6Var.f43814b);
        zi1VarMo148c.mo155j(g48Var, 2, zr6Var.f43815c);
        zi1VarMo148c.mo169x(3, zr6Var.f43816d, g48Var);
        zi1VarMo148c.mo169x(4, zr6Var.f43817e, g48Var);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
