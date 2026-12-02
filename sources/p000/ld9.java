package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ld9 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final ld9 f19614a;
    private static final g48 descriptor;

    static {
        ld9 ld9Var = new ld9();
        f19614a = ld9Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.UpdateRecommendationSettingsRequest", ld9Var, 5);
        ps6Var.m8493l("useListeningHistory", true);
        ps6Var.m8493l("ignoredPlaylistIds", true);
        ps6Var.m8493l("preferredLanguages", true);
        ps6Var.m8493l("preferredGenres", true);
        ps6Var.m8493l("discoveryLevel", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = nd9.f23701f;
        return new a74[]{fy5.m3837z(ny0.f24549a), fy5.m3837z((a74) kf4VarArr[1].getValue()), fy5.m3837z((a74) kf4VarArr[2].getValue()), fy5.m3837z((a74) kf4VarArr[3].getValue()), fy5.m3837z((a74) kf4VarArr[4].getValue())};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = nd9.f23701f;
        boolean z = true;
        int i = 0;
        Boolean bool = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        xf7 xf7Var = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                bool = (Boolean) yi1VarMo2661c.mo2678x(g48Var, 0, ny0.f24549a, bool);
                i |= 1;
            } else if (iMo3317j == 1) {
                list = (List) yi1VarMo2661c.mo2678x(g48Var, 1, (a74) kf4VarArr[1].getValue(), list);
                i |= 2;
            } else if (iMo3317j == 2) {
                list2 = (List) yi1VarMo2661c.mo2678x(g48Var, 2, (a74) kf4VarArr[2].getValue(), list2);
                i |= 4;
            } else if (iMo3317j == 3) {
                list3 = (List) yi1VarMo2661c.mo2678x(g48Var, 3, (a74) kf4VarArr[3].getValue(), list3);
                i |= 8;
            } else {
                if (iMo3317j != 4) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                xf7Var = (xf7) yi1VarMo2661c.mo2678x(g48Var, 4, (a74) kf4VarArr[4].getValue(), xf7Var);
                i |= 16;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new nd9(i, bool, list, list2, list3, xf7Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        nd9 nd9Var = (nd9) obj;
        nd9Var.getClass();
        xf7 xf7Var = nd9Var.f23706e;
        List list = nd9Var.f23705d;
        List list2 = nd9Var.f23704c;
        List list3 = nd9Var.f23703b;
        Boolean bool = nd9Var.f23702a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = nd9.f23701f;
        if (zi1VarMo148c.mo151f(g48Var) || bool != null) {
            zi1VarMo148c.mo134B(g48Var, 0, ny0.f24549a, bool);
        }
        if (zi1VarMo148c.mo151f(g48Var) || list3 != null) {
            zi1VarMo148c.mo134B(g48Var, 1, (a74) kf4VarArr[1].getValue(), list3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || list2 != null) {
            zi1VarMo148c.mo134B(g48Var, 2, (a74) kf4VarArr[2].getValue(), list2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || list != null) {
            zi1VarMo148c.mo134B(g48Var, 3, (a74) kf4VarArr[3].getValue(), list);
        }
        if (zi1VarMo148c.mo151f(g48Var) || xf7Var != null) {
            zi1VarMo148c.mo134B(g48Var, 4, (a74) kf4VarArr[4].getValue(), xf7Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
