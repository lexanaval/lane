package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l66 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final l66 f19215a;
    private static final g48 descriptor;

    static {
        l66 l66Var = new l66();
        f19215a = l66Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.PlaybackCheckpointRecoveryReceipt", l66Var, 2);
        ps6Var.m8493l("playbackToken", false);
        ps6Var.m8493l("playbackCheckpoints", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{hl8.f12990a, ny0.f24549a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        boolean zMo2679y = false;
        String strMo2668n = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                i |= 1;
            } else {
                if (iMo3317j != 1) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 1);
                i |= 2;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new n66(i, strMo2668n, zMo2679y);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        n66 n66Var = (n66) obj;
        n66Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = n66Var.f23364a;
        boolean z = n66Var.f23365b;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        if (zi1VarMo148c.mo151f(g48Var) || z) {
            zi1VarMo148c.mo159n(g48Var, 1, z);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
