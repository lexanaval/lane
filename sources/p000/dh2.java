package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dh2 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final dh2 f6156a;
    private static final g48 descriptor;

    static {
        dh2 dh2Var = new dh2();
        f6156a = dh2Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.EchoReport", dh2Var, 3);
        ps6Var.m8493l("snapshot", false);
        ps6Var.m8493l("summary", false);
        ps6Var.m8493l("soundtrackCandidates", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{qh2.f28806a, yj2.f41959a, fy5.m3837z(gh2.f11102a)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        sh2 sh2Var = null;
        ak2 ak2Var = null;
        ih2 ih2Var = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                sh2Var = (sh2) yi1VarMo2661c.mo2672r(g48Var, 0, qh2.f28806a, sh2Var);
                i |= 1;
            } else if (iMo3317j == 1) {
                ak2Var = (ak2) yi1VarMo2661c.mo2672r(g48Var, 1, yj2.f41959a, ak2Var);
                i |= 2;
            } else {
                if (iMo3317j != 2) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                ih2Var = (ih2) yi1VarMo2661c.mo2678x(g48Var, 2, gh2.f11102a, ih2Var);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new fh2(i, sh2Var, ak2Var, ih2Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        fh2 fh2Var = (fh2) obj;
        fh2Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        qh2 qh2Var = qh2.f28806a;
        sh2 sh2Var = fh2Var.f9421a;
        ih2 ih2Var = fh2Var.f9423c;
        zi1VarMo148c.mo161p(g48Var, 0, qh2Var, sh2Var);
        zi1VarMo148c.mo161p(g48Var, 1, yj2.f41959a, fh2Var.f9422b);
        if (zi1VarMo148c.mo151f(g48Var) || ih2Var != null) {
            zi1VarMo148c.mo134B(g48Var, 2, gh2.f11102a, ih2Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
