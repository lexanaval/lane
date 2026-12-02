package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jl5 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final jl5 f16399a;
    private static final g48 descriptor;

    static {
        jl5 jl5Var = new jl5();
        f16399a = jl5Var;
        ps6 ps6Var = new ps6("NEW_NOTIFICATION", jl5Var, 1);
        ps6Var.m8493l("notification", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{ll5.f20013b[0].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = ll5.f20013b;
        boolean z = true;
        int i = 0;
        AbstractC0704sy abstractC0704sy = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else {
                if (iMo3317j != 0) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                abstractC0704sy = (AbstractC0704sy) yi1VarMo2661c.mo2672r(g48Var, 0, (a74) kf4VarArr[0].getValue(), abstractC0704sy);
                i = 1;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new ll5(i, abstractC0704sy);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        ll5 ll5Var = (ll5) obj;
        ll5Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo161p(g48Var, 0, (a74) ll5.f20013b[0].getValue(), ll5Var.f20014a);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
