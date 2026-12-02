package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vc8 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final vc8 f36865a;
    private static final g48 descriptor;

    static {
        vc8 vc8Var = new vc8();
        f36865a = vc8Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.SmartSearchEntity.ArtistItem", vc8Var, 1);
        ps6Var.m8493l("artist", false);
        ps6Var.m8494m(new uc8());
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{m60.f20930b};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        fb4 fb4Var = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else {
                if (iMo3317j != 0) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                fb4Var = (fb4) yi1VarMo2661c.mo2672r(g48Var, 0, m60.f20930b, fb4Var);
                i = 1;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new xc8(i, fb4Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        xc8 xc8Var = (xc8) obj;
        xc8Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo161p(g48Var, 0, m60.f20930b, xc8Var.f40116a);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
