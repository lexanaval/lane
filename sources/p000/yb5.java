package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yb5 implements a74 {

    /* JADX INFO: renamed from: a */
    public static final yb5 f41643a = new yb5();

    /* JADX INFO: renamed from: b */
    public static final kf4 f41644b = o99.m7840K(hj4.f12910j, new xr4(24));

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48VarMo24e = mo24e();
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48VarMo24e);
        boolean z = false;
        int iMo2673s = 0;
        while (true) {
            yb5 yb5Var = f41643a;
            int iMo3317j = yi1VarMo2661c.mo3317j(yb5Var.mo24e());
            if (iMo3317j == -1) {
                yi1VarMo2661c.mo2660a(g48VarMo24e);
                if (z) {
                    return new vy1(iMo2673s);
                }
                throw new ya5("months", mo24e().mo3220a());
            }
            if (iMo3317j != 0) {
                ld0.m6744N(iMo3317j);
                throw null;
            }
            iMo2673s = yi1VarMo2661c.mo2673s(yb5Var.mo24e(), 0);
            z = true;
        }
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        vy1 vy1Var = (vy1) obj;
        vy1Var.getClass();
        g48 g48VarMo24e = mo24e();
        zi1 zi1VarMo148c = eo2Var.mo148c(g48VarMo24e);
        zi1VarMo148c.mo169x(0, vy1Var.f37809d, f41643a.mo24e());
        zi1VarMo148c.mo146a(g48VarMo24e);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return (g48) f41644b.getValue();
    }
}
