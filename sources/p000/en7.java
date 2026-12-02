package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class en7 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final en7 f8037a;
    private static final g48 descriptor;

    static {
        en7 en7Var = new en7();
        f8037a = en7Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.ReportCommentRequest", en7Var, 2);
        ps6Var.m8493l("reason", false);
        ps6Var.m8493l("details", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{gn7.f11529c[0].getValue(), fy5.m3837z(hl8.f12990a)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = gn7.f11529c;
        boolean z = true;
        int i = 0;
        yd1 yd1Var = null;
        String str = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                yd1Var = (yd1) yi1VarMo2661c.mo2672r(g48Var, 0, (a74) kf4VarArr[0].getValue(), yd1Var);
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
        return new gn7(i, yd1Var, str);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        gn7 gn7Var = (gn7) obj;
        gn7Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        a74 a74Var = (a74) gn7.f11529c[0].getValue();
        yd1 yd1Var = gn7Var.f11530a;
        String str = gn7Var.f11531b;
        zi1VarMo148c.mo161p(g48Var, 0, a74Var, yd1Var);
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
