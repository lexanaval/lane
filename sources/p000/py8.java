package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class py8 implements a74 {

    /* JADX INFO: renamed from: a */
    public static final py8 f28137a = new py8();

    /* JADX INFO: renamed from: b */
    public static final kf4 f28138b = o99.m7840K(hj4.f12910j, new sk8(20));

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48VarMo24e = mo24e();
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48VarMo24e);
        long jMo2657D = 0;
        boolean z = false;
        while (true) {
            py8 py8Var = f28137a;
            int iMo3317j = yi1VarMo2661c.mo3317j(py8Var.mo24e());
            if (iMo3317j == -1) {
                yi1VarMo2661c.mo2660a(g48VarMo24e);
                if (z) {
                    return new xy1(jMo2657D);
                }
                throw new ya5("nanoseconds", mo24e().mo3220a());
            }
            if (iMo3317j != 0) {
                ld0.m6744N(iMo3317j);
                throw null;
            }
            jMo2657D = yi1VarMo2661c.mo2657D(py8Var.mo24e(), 0);
            z = true;
        }
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        xy1 xy1Var = (xy1) obj;
        xy1Var.getClass();
        g48 g48VarMo24e = mo24e();
        zi1 zi1VarMo148c = eo2Var.mo148c(g48VarMo24e);
        zi1VarMo148c.mo155j(f28137a.mo24e(), 0, xy1Var.f41052d);
        zi1VarMo148c.mo146a(g48VarMo24e);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return (g48) f28138b.getValue();
    }
}
