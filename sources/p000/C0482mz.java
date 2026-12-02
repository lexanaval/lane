package p000;

/* JADX INFO: renamed from: mz */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0482mz implements u93 {

    /* JADX INFO: renamed from: a */
    public static final C0482mz f23022a;
    private static final g48 descriptor;

    static {
        C0482mz c0482mz = new C0482mz();
        f23022a = c0482mz;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.ApplyPlatformImportRequest", c0482mz, 3);
        ps6Var.m8493l("playlistId", false);
        ps6Var.m8493l("reverse", true);
        ps6Var.m8493l("maxTracks", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{hl8.f12990a, ny0.f24549a, fy5.m3837z(v04.f36362a)};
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
        Integer num = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 1);
                i |= 2;
            } else {
                if (iMo3317j != 2) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                num = (Integer) yi1VarMo2661c.mo2678x(g48Var, 2, v04.f36362a, num);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new C0556oz(i, strMo2668n, zMo2679y, num);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        C0556oz c0556oz = (C0556oz) obj;
        c0556oz.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = c0556oz.f26496a;
        boolean z = c0556oz.f26497b;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        if (zi1VarMo148c.mo151f(g48Var) || z) {
            zi1VarMo148c.mo159n(g48Var, 1, z);
        }
        Integer num = c0556oz.f26498c;
        if (num != null) {
            zi1VarMo148c.mo134B(g48Var, 2, v04.f36362a, num);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
