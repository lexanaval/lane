package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bz1 implements a74 {

    /* JADX INFO: renamed from: a */
    public static final bz1 f3460a = new bz1();

    /* JADX INFO: renamed from: b */
    public static final kf4 f3461b = o99.m7840K(hj4.f12910j, new mj1(28));

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48VarMo24e = mo24e();
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48VarMo24e);
        boolean z = false;
        int iMo2673s = 0;
        while (true) {
            bz1 bz1Var = f3460a;
            int iMo3317j = yi1VarMo2661c.mo3317j(bz1Var.mo24e());
            if (iMo3317j == -1) {
                yi1VarMo2661c.mo2660a(g48VarMo24e);
                if (z) {
                    return new ty1(iMo2673s);
                }
                throw new ya5("days", mo24e().mo3220a());
            }
            if (iMo3317j != 0) {
                ld0.m6744N(iMo3317j);
                throw null;
            }
            iMo2673s = yi1VarMo2661c.mo2673s(bz1Var.mo24e(), 0);
            z = true;
        }
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        ty1 ty1Var = (ty1) obj;
        ty1Var.getClass();
        g48 g48VarMo24e = mo24e();
        zi1 zi1VarMo148c = eo2Var.mo148c(g48VarMo24e);
        zi1VarMo148c.mo169x(0, ty1Var.f34848d, f3460a.mo24e());
        zi1VarMo148c.mo146a(g48VarMo24e);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return (g48) f3461b.getValue();
    }
}
