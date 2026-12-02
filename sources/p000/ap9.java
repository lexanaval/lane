package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ap9 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final ap9 f1451a;
    private static final g48 descriptor;

    static {
        ap9 ap9Var = new ap9();
        f1451a = ap9Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.WinterWishFeed", ap9Var, 4);
        ps6Var.m8493l("totalWishes", false);
        ps6Var.m8493l("wishes", false);
        ps6Var.m8493l("nextCursor", true);
        ps6Var.m8493l("myWish", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{ru4.f31152a, cp9.f4922e[1].getValue(), fy5.m3837z(hl8.f12990a), fy5.m3837z(uo9.f35970a)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = cp9.f4922e;
        int i = 0;
        long jMo2657D = 0;
        List list = null;
        String str = null;
        wo9 wo9Var = null;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 1, (a74) kf4VarArr[1].getValue(), list);
                i |= 2;
            } else if (iMo3317j == 2) {
                str = (String) yi1VarMo2661c.mo2678x(g48Var, 2, hl8.f12990a, str);
                i |= 4;
            } else {
                if (iMo3317j != 3) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                wo9Var = (wo9) yi1VarMo2661c.mo2678x(g48Var, 3, uo9.f35970a, wo9Var);
                i |= 8;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new cp9(i, jMo2657D, list, str, wo9Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        cp9 cp9Var = (cp9) obj;
        cp9Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = cp9.f4922e;
        long j = cp9Var.f4923a;
        wo9 wo9Var = cp9Var.f4926d;
        String str = cp9Var.f4925c;
        zi1VarMo148c.mo155j(g48Var, 0, j);
        zi1VarMo148c.mo161p(g48Var, 1, (a74) kf4VarArr[1].getValue(), cp9Var.f4924b);
        if (zi1VarMo148c.mo151f(g48Var) || str != null) {
            zi1VarMo148c.mo134B(g48Var, 2, hl8.f12990a, str);
        }
        if (zi1VarMo148c.mo151f(g48Var) || wo9Var != null) {
            zi1VarMo148c.mo134B(g48Var, 3, uo9.f35970a, wo9Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
