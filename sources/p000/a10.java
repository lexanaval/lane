package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a10 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final a10 f28a;
    private static final g48 descriptor;

    static {
        a10 a10Var = new a10();
        f28a = a10Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.ArtistCatalogSearchResponse", a10Var, 3);
        ps6Var.m8493l("tracks", false);
        ps6Var.m8493l("albums", false);
        ps6Var.m8493l("playlists", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = c10.f3521d;
        return new a74[]{kf4VarArr[0].getValue(), kf4VarArr[1].getValue(), kf4VarArr[2].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = c10.f3521d;
        boolean z = true;
        int i = 0;
        List list = null;
        List list2 = null;
        List list3 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 0, (a74) kf4VarArr[0].getValue(), list);
                i |= 1;
            } else if (iMo3317j == 1) {
                list2 = (List) yi1VarMo2661c.mo2672r(g48Var, 1, (a74) kf4VarArr[1].getValue(), list2);
                i |= 2;
            } else {
                if (iMo3317j != 2) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                list3 = (List) yi1VarMo2661c.mo2672r(g48Var, 2, (a74) kf4VarArr[2].getValue(), list3);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new c10(i, list, list2, list3);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        c10 c10Var = (c10) obj;
        c10Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = c10.f3521d;
        a74 a74Var = (a74) kf4VarArr[0].getValue();
        List list = c10Var.f3522a;
        List list2 = c10Var.f3524c;
        zi1VarMo148c.mo161p(g48Var, 0, a74Var, list);
        zi1VarMo148c.mo161p(g48Var, 1, (a74) kf4VarArr[1].getValue(), c10Var.f3523b);
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list2, wn2.f38991i)) {
            zi1VarMo148c.mo161p(g48Var, 2, (a74) kf4VarArr[2].getValue(), list2);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
