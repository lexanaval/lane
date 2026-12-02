package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mr0 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final mr0 f22657a;
    private static final g48 descriptor;

    static {
        mr0 mr0Var = new mr0();
        f22657a = mr0Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.BadgeOwnersPage", mr0Var, 3);
        ps6Var.m8493l("items", false);
        ps6Var.m8493l("totalCount", false);
        ps6Var.m8493l("nextCursor", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{or0.f26094d[0].getValue(), v04.f36362a, fy5.m3837z(hl8.f12990a)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = or0.f26094d;
        boolean z = true;
        int i = 0;
        int iMo2673s = 0;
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
                iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 1);
                i |= 2;
            } else {
                if (iMo3317j != 2) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                str = (String) yi1VarMo2661c.mo2678x(g48Var, 2, hl8.f12990a, str);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new or0(i, iMo2673s, str, list);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        or0 or0Var = (or0) obj;
        or0Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        a74 a74Var = (a74) or0.f26094d[0].getValue();
        List list = or0Var.f26095a;
        String str = or0Var.f26097c;
        zi1VarMo148c.mo161p(g48Var, 0, a74Var, list);
        zi1VarMo148c.mo169x(1, or0Var.f26096b, g48Var);
        if (zi1VarMo148c.mo151f(g48Var) || str != null) {
            zi1VarMo148c.mo134B(g48Var, 2, hl8.f12990a, str);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
