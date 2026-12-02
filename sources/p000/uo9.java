package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uo9 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final uo9 f35970a;
    private static final g48 descriptor;

    static {
        uo9 uo9Var = new uo9();
        f35970a = uo9Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.WinterWish", uo9Var, 5);
        ps6Var.m8493l("id", false);
        ps6Var.m8493l("text", false);
        ps6Var.m8493l("anonymous", false);
        ps6Var.m8493l("createdAt", false);
        ps6Var.m8493l("author", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        a74 a74VarM3837z = fy5.m3837z(xo9.f40714a);
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, ny0.f24549a, ru4.f31152a, a74VarM3837z};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        int i = 0;
        boolean zMo2679y = false;
        String strMo2668n = null;
        String strMo2668n2 = null;
        zo9 zo9Var = null;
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
                strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 1);
                i |= 2;
            } else if (iMo3317j == 2) {
                zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 2);
                i |= 4;
            } else if (iMo3317j == 3) {
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 3);
                i |= 8;
            } else {
                if (iMo3317j != 4) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                zo9Var = (zo9) yi1VarMo2661c.mo2678x(g48Var, 4, xo9.f40714a, zo9Var);
                i |= 16;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new wo9(i, strMo2668n, strMo2668n2, zMo2679y, jMo2657D, zo9Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        wo9 wo9Var = (wo9) obj;
        wo9Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = wo9Var.f39084a;
        zo9 zo9Var = wo9Var.f39088e;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, wo9Var.f39085b);
        zi1VarMo148c.mo159n(g48Var, 2, wo9Var.f39086c);
        zi1VarMo148c.mo155j(g48Var, 3, wo9Var.f39087d);
        if (zi1VarMo148c.mo151f(g48Var) || zo9Var != null) {
            zi1VarMo148c.mo134B(g48Var, 4, xo9.f40714a, zo9Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
