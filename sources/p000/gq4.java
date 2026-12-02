package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gq4 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final gq4 f11623a;
    private static final g48 descriptor;

    static {
        gq4 gq4Var = new gq4();
        f11623a = gq4Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.ListeningHistoryPage", gq4Var, 3);
        ps6Var.m8493l("items", false);
        ps6Var.m8493l("nextCursor", false);
        ps6Var.m8493l("hasMore", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{iq4.f15022d[0].getValue(), fy5.m3837z(hl8.f12990a), ny0.f24549a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = iq4.f15022d;
        boolean z = true;
        int i = 0;
        boolean zMo2679y = false;
        List list = null;
        String str = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 0, (a74) kf4VarArr[0].getValue(), list);
                i |= 1;
            } else if (iMo3317j == 1) {
                str = (String) yi1VarMo2661c.mo2678x(g48Var, 1, hl8.f12990a, str);
                i |= 2;
            } else {
                if (iMo3317j != 2) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 2);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new iq4(i, str, list, zMo2679y);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        iq4 iq4Var = (iq4) obj;
        iq4Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo161p(g48Var, 0, (a74) iq4.f15022d[0].getValue(), iq4Var.f15023a);
        zi1VarMo148c.mo134B(g48Var, 1, hl8.f12990a, iq4Var.f15024b);
        zi1VarMo148c.mo159n(g48Var, 2, iq4Var.f15025c);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
