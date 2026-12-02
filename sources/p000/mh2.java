package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mh2 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final mh2 f22232a;
    private static final g48 descriptor;

    static {
        mh2 mh2Var = new mh2();
        f22232a = mh2Var;
        ps6 ps6Var = new ps6("com.skiy.lane.ui.navigation.EchoRoute", mh2Var, 3);
        ps6Var.m8493l("sessionKeyHash", false);
        ps6Var.m8493l("summary", true);
        ps6Var.m8493l("fromStart", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        ny0 ny0Var = ny0.f24549a;
        return new a74[]{hl8.f12990a, ny0Var, ny0Var};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        boolean zMo2679y = false;
        boolean zMo2679y2 = false;
        String strMo2668n = null;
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
                zMo2679y2 = yi1VarMo2661c.mo2679y(g48Var, 2);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new oh2(i, strMo2668n, zMo2679y, zMo2679y2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        oh2 oh2Var = (oh2) obj;
        oh2Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = oh2Var.f25385a;
        boolean z = oh2Var.f25387c;
        boolean z2 = oh2Var.f25386b;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        if (zi1VarMo148c.mo151f(g48Var) || z2) {
            zi1VarMo148c.mo159n(g48Var, 1, z2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z) {
            zi1VarMo148c.mo159n(g48Var, 2, z);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
