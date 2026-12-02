package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d49 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final d49 f5518a;
    private static final g48 descriptor;

    static {
        d49 d49Var = new d49();
        f5518a = d49Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.TrackLyrics", d49Var, 5);
        ps6Var.m8493l("_id", false);
        ps6Var.m8493l("lines", false);
        ps6Var.m8493l("syncType", false);
        ps6Var.m8493l("provider", false);
        ps6Var.m8493l("language", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = f49.f8812f;
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, fy5.m3837z((a74) kf4VarArr[1].getValue()), hl8Var, hl8Var, fy5.m3837z(hl8Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = f49.f8812f;
        boolean z = true;
        int i = 0;
        String strMo2668n = null;
        List list = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String str = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                list = (List) yi1VarMo2661c.mo2678x(g48Var, 1, (a74) kf4VarArr[1].getValue(), list);
                i |= 2;
            } else if (iMo3317j == 2) {
                strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 2);
                i |= 4;
            } else if (iMo3317j == 3) {
                strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 3);
                i |= 8;
            } else {
                if (iMo3317j != 4) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                str = (String) yi1VarMo2661c.mo2678x(g48Var, 4, hl8.f12990a, str);
                i |= 16;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new f49(i, strMo2668n, list, strMo2668n2, strMo2668n3, str);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        f49 f49Var = (f49) obj;
        f49Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = f49.f8812f;
        String str = f49Var.f8813a;
        String str2 = f49Var.f8817e;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo134B(g48Var, 1, (a74) kf4VarArr[1].getValue(), f49Var.f8814b);
        zi1VarMo148c.mo170y(g48Var, 2, f49Var.f8815c);
        zi1VarMo148c.mo170y(g48Var, 3, f49Var.f8816d);
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 4, hl8.f12990a, str2);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
