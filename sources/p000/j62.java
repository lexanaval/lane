package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j62 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final j62 f15759a;
    private static final g48 descriptor;

    static {
        j62 j62Var = new j62();
        f15759a = j62Var;
        ps6 ps6Var = new ps6("com.skiy.lane.diagnostics.DiagnosticConfig", j62Var, 5);
        ps6Var.m8493l("enabled", true);
        ps6Var.m8493l("detailedUntil", true);
        ps6Var.m8493l("maxBatchSize", true);
        ps6Var.m8493l("uploadIntervalSeconds", true);
        ps6Var.m8493l("tlsDetailsVersion", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        a74 a74VarM3837z = fy5.m3837z(ru4.f31152a);
        v04 v04Var = v04.f36362a;
        return new a74[]{ny0.f24549a, a74VarM3837z, v04Var, v04Var, v04Var};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        boolean zMo2679y = false;
        int iMo2673s = 0;
        int iMo2673s2 = 0;
        int iMo2673s3 = 0;
        Long l = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                l = (Long) yi1VarMo2661c.mo2678x(g48Var, 1, ru4.f31152a, l);
                i |= 2;
            } else if (iMo3317j == 2) {
                iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 2);
                i |= 4;
            } else if (iMo3317j == 3) {
                iMo2673s2 = yi1VarMo2661c.mo2673s(g48Var, 3);
                i |= 8;
            } else {
                if (iMo3317j != 4) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                iMo2673s3 = yi1VarMo2661c.mo2673s(g48Var, 4);
                i |= 16;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new l62(i, zMo2679y, l, iMo2673s, iMo2673s2, iMo2673s3);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        l62 l62Var = (l62) obj;
        l62Var.getClass();
        int i = l62Var.f19202e;
        int i2 = l62Var.f19201d;
        int i3 = l62Var.f19200c;
        Long l = l62Var.f19199b;
        boolean z = l62Var.f19198a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        if (zi1VarMo148c.mo151f(g48Var) || z) {
            zi1VarMo148c.mo159n(g48Var, 0, z);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 1, ru4.f31152a, l);
        }
        if (zi1VarMo148c.mo151f(g48Var) || i3 != 50) {
            zi1VarMo148c.mo169x(2, i3, g48Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || i2 != 60) {
            zi1VarMo148c.mo169x(3, i2, g48Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || i != 0) {
            zi1VarMo148c.mo169x(4, i, g48Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
