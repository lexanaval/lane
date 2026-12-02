package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b16 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final b16 f1954a;
    private static final g48 descriptor;

    static {
        b16 b16Var = new b16();
        f1954a = b16Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.PendingPlaylistInvitation", b16Var, 4);
        ps6Var.m8493l("invitationId", false);
        ps6Var.m8493l("invitee", false);
        ps6Var.m8493l("inviter", false);
        ps6Var.m8493l("createdAt", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        pe9 pe9Var = pe9.f27205a;
        return new a74[]{hl8.f12990a, pe9Var, pe9Var, ru4.f31152a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        int i = 0;
        String strMo2668n = null;
        re9 re9Var = null;
        re9 re9Var2 = null;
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
                re9Var = (re9) yi1VarMo2661c.mo2672r(g48Var, 1, pe9.f27205a, re9Var);
                i |= 2;
            } else if (iMo3317j == 2) {
                re9Var2 = (re9) yi1VarMo2661c.mo2672r(g48Var, 2, pe9.f27205a, re9Var2);
                i |= 4;
            } else {
                if (iMo3317j != 3) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 3);
                i |= 8;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new d16(i, strMo2668n, re9Var, re9Var2, jMo2657D);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        d16 d16Var = (d16) obj;
        d16Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo170y(g48Var, 0, d16Var.f5358a);
        pe9 pe9Var = pe9.f27205a;
        zi1VarMo148c.mo161p(g48Var, 1, pe9Var, d16Var.f5359b);
        zi1VarMo148c.mo161p(g48Var, 2, pe9Var, d16Var.f5360c);
        zi1VarMo148c.mo155j(g48Var, 3, d16Var.f5361d);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
