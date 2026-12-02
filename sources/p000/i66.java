package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i66 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final i66 f13835a;
    private static final g48 descriptor;

    static {
        i66 i66Var = new i66();
        f13835a = i66Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.PlaybackCheckpointReceipt", i66Var, 5);
        ps6Var.m8493l("sequence", false);
        ps6Var.m8493l("challenge", false);
        ps6Var.m8493l("serverTimeMs", false);
        ps6Var.m8493l("trackDurationMs", false);
        ps6Var.m8493l("confirmedMs", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{v04.f36362a, hl8.f12990a, ru4Var, ru4Var, ru4Var};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        int i = 0;
        int iMo2673s = 0;
        String strMo2668n = null;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        long jMo2657D3 = 0;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 1);
                i |= 2;
            } else if (iMo3317j == 2) {
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 2);
                i |= 4;
            } else if (iMo3317j == 3) {
                jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 3);
                i |= 8;
            } else {
                if (iMo3317j != 4) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                jMo2657D3 = yi1VarMo2661c.mo2657D(g48Var, 4);
                i |= 16;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new k66(i, iMo2673s, strMo2668n, jMo2657D, jMo2657D2, jMo2657D3);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        k66 k66Var = (k66) obj;
        k66Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo169x(0, k66Var.f17365a, g48Var);
        zi1VarMo148c.mo170y(g48Var, 1, k66Var.f17366b);
        zi1VarMo148c.mo155j(g48Var, 2, k66Var.f17367c);
        zi1VarMo148c.mo155j(g48Var, 3, k66Var.f17368d);
        zi1VarMo148c.mo155j(g48Var, 4, k66Var.f17369e);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
