package p000;

/* JADX INFO: renamed from: na */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0494na implements u93 {

    /* JADX INFO: renamed from: a */
    public static final C0494na f23465a;
    private static final g48 descriptor;

    static {
        C0494na c0494na = new C0494na();
        f23465a = c0494na;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.AlbumArtist", c0494na, 4);
        ps6Var.m8493l("id", false);
        ps6Var.m8493l("name", false);
        ps6Var.m8493l("avatarUrl", false);
        ps6Var.m8493l("platform", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, hl8Var, hl8Var};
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
        String strMo2668n3 = null;
        String strMo2668n4 = null;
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
            } else {
                if (iMo3317j != 3) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 3);
                i |= 8;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new C0568pa(i, strMo2668n, strMo2668n2, strMo2668n3, strMo2668n4);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        C0568pa c0568pa = (C0568pa) obj;
        c0568pa.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo170y(g48Var, 0, c0568pa.f26978a);
        zi1VarMo148c.mo170y(g48Var, 1, c0568pa.f26979b);
        zi1VarMo148c.mo170y(g48Var, 2, c0568pa.f26980c);
        zi1VarMo148c.mo170y(g48Var, 3, c0568pa.f26981d);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
