package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ur6 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final ur6 f36053a;
    private static final g48 descriptor;

    static {
        ur6 ur6Var = new ur6();
        f36053a = ur6Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.PlaylistTrackEditsRequest", ur6Var, 3);
        ps6Var.m8493l("requestId", false);
        ps6Var.m8493l("expectedVersion", false);
        ps6Var.m8493l("operations", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{hl8.f12990a, ru4.f31152a, wr6.f39168d[2].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = wr6.f39168d;
        int i = 0;
        String strMo2668n = null;
        List list = null;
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
            } else {
                if (iMo3317j != 2) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 2, (a74) kf4VarArr[2].getValue(), list);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new wr6(i, strMo2668n, jMo2657D, list);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        wr6 wr6Var = (wr6) obj;
        wr6Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = wr6.f39168d;
        zi1VarMo148c.mo170y(g48Var, 0, wr6Var.f39169a);
        zi1VarMo148c.mo155j(g48Var, 1, wr6Var.f39170b);
        zi1VarMo148c.mo161p(g48Var, 2, (a74) kf4VarArr[2].getValue(), wr6Var.f39171c);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
