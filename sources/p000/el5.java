package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class el5 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final el5 f7944a;
    private static final g48 descriptor;

    static {
        el5 el5Var = new el5();
        f7944a = el5Var;
        ps6 ps6Var = new ps6("NEW_FOLLOWER", el5Var, 4);
        ps6Var.m8493l("id", false);
        ps6Var.m8493l("timestamp", false);
        ps6Var.m8493l("read", false);
        ps6Var.m8493l("actorInfo", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{hl8.f12990a, ru4.f31152a, ny0.f24549a, C0344j9.f15909a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        int i = 0;
        boolean zMo2679y = false;
        String strMo2668n = null;
        C0419l9 c0419l9 = null;
        long jMo2657D = 0;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 1);
                i |= 2;
            } else if (iMo3317j == 2) {
                zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 2);
                i |= 4;
            } else {
                if (iMo3317j != 3) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                c0419l9 = (C0419l9) yi1VarMo2661c.mo2672r(g48Var, 3, C0344j9.f15909a, c0419l9);
                i |= 8;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new gl5(i, strMo2668n, jMo2657D, zMo2679y, c0419l9);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        gl5 gl5Var = (gl5) obj;
        gl5Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo170y(g48Var, 0, gl5Var.f11448b);
        zi1VarMo148c.mo155j(g48Var, 1, gl5Var.f11449c);
        zi1VarMo148c.mo159n(g48Var, 2, gl5Var.f11450d);
        zi1VarMo148c.mo161p(g48Var, 3, C0344j9.f15909a, gl5Var.f11451e);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
