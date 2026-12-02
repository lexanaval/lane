package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zc8 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final zc8 f43160a;
    private static final g48 descriptor;

    static {
        zc8 zc8Var = new zc8();
        f43160a = zc8Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.SmartSearchEntity.TrackItem", zc8Var, 1);
        ps6Var.m8493l("track", false);
        ps6Var.m8494m(new uc8());
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{h39.f12127a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        j39 j39Var = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else {
                if (iMo3317j != 0) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                j39Var = (j39) yi1VarMo2661c.mo2672r(g48Var, 0, h39.f12127a, j39Var);
                i = 1;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new bd8(i, j39Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        bd8 bd8Var = (bd8) obj;
        bd8Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo161p(g48Var, 0, h39.f12127a, bd8Var.f2533a);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
