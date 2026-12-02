package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jh2 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final jh2 f16234a;
    private static final g48 descriptor;

    static {
        jh2 jh2Var = new jh2();
        f16234a = jh2Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.repository.EchoResponse", jh2Var, 2);
        ps6Var.m8493l("status", false);
        ps6Var.m8493l("report", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{hl8.f12990a, fy5.m3837z(dh2.f6156a)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        String strMo2668n = null;
        fh2 fh2Var = null;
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
                fh2Var = (fh2) yi1VarMo2661c.mo2678x(g48Var, 1, dh2.f6156a, fh2Var);
                i |= 2;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new lh2(i, strMo2668n, fh2Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        lh2 lh2Var = (lh2) obj;
        lh2Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = lh2Var.f19757a;
        fh2 fh2Var = lh2Var.f19758b;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        if (zi1VarMo148c.mo151f(g48Var) || fh2Var != null) {
            zi1VarMo148c.mo134B(g48Var, 1, dh2.f6156a, fh2Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
