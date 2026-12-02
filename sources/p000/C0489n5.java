package p000;

/* JADX INFO: renamed from: n5 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0489n5 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final C0489n5 f23247a;
    private static final g48 descriptor;

    static {
        C0489n5 c0489n5 = new C0489n5();
        f23247a = c0489n5;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.ActivityContext", c0489n5, 2);
        ps6Var.m8493l("source", false);
        ps6Var.m8493l("id", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{C0563p5.f26818c[0].getValue(), fy5.m3837z(hl8.f12990a)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = C0563p5.f26818c;
        boolean z = true;
        int i = 0;
        EnumC0309i9 enumC0309i9 = null;
        String str = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                enumC0309i9 = (EnumC0309i9) yi1VarMo2661c.mo2672r(g48Var, 0, (a74) kf4VarArr[0].getValue(), enumC0309i9);
                i |= 1;
            } else {
                if (iMo3317j != 1) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                str = (String) yi1VarMo2661c.mo2678x(g48Var, 1, hl8.f12990a, str);
                i |= 2;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new C0563p5(i, enumC0309i9, str);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        C0563p5 c0563p5 = (C0563p5) obj;
        c0563p5.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        a74 a74Var = (a74) C0563p5.f26818c[0].getValue();
        EnumC0309i9 enumC0309i9 = c0563p5.f26819a;
        String str = c0563p5.f26820b;
        zi1VarMo148c.mo161p(g48Var, 0, a74Var, enumC0309i9);
        if (zi1VarMo148c.mo151f(g48Var) || str != null) {
            zi1VarMo148c.mo134B(g48Var, 1, hl8.f12990a, str);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
