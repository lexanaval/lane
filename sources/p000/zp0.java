package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zp0 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final zp0 f43702a;
    private static final g48 descriptor;

    static {
        zp0 zp0Var = new zp0();
        f43702a = zp0Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.BadgeInteraction", zp0Var, 3);
        ps6Var.m8493l("orbit", false);
        ps6Var.m8493l("zoom", false);
        ps6Var.m8493l("autoRotateDegreesPerSecond", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        ny0 ny0Var = ny0.f24549a;
        return new a74[]{ny0Var, ny0Var, ra2.f30197a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        int i = 0;
        boolean zMo2679y = false;
        boolean zMo2679y2 = false;
        double dMo2654A = 0.0d;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                zMo2679y2 = yi1VarMo2661c.mo2679y(g48Var, 1);
                i |= 2;
            } else {
                if (iMo3317j != 2) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                dMo2654A = yi1VarMo2661c.mo2654A(g48Var, 2);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new bq0(i, zMo2679y, zMo2679y2, dMo2654A);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        bq0 bq0Var = (bq0) obj;
        bq0Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo159n(g48Var, 0, bq0Var.f3114a);
        zi1VarMo148c.mo159n(g48Var, 1, bq0Var.f3115b);
        zi1VarMo148c.mo163r(g48Var, 2, bq0Var.f3116c);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
