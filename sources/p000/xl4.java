package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xl4 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final xl4 f40554a;
    private static final g48 descriptor;

    static {
        xl4 xl4Var = new xl4();
        f40554a = xl4Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.LibraryOverviewResponse", xl4Var, 2);
        ps6Var.m8493l("items", false);
        ps6Var.m8493l("likedTracksCount", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{zl4.f43536c[0].getValue(), ru4.f31152a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = zl4.f43536c;
        long jMo2657D = 0;
        boolean z = true;
        int i = 0;
        List list = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 0, (a74) kf4VarArr[0].getValue(), list);
                i |= 1;
            } else {
                if (iMo3317j != 1) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 1);
                i |= 2;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new zl4(i, jMo2657D, list);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        zl4 zl4Var = (zl4) obj;
        zl4Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo161p(g48Var, 0, (a74) zl4.f43536c[0].getValue(), zl4Var.f43537a);
        zi1VarMo148c.mo155j(g48Var, 1, zl4Var.f43538b);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
