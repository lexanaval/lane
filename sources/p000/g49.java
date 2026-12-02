package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g49 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final g49 f10501a;
    private static final g48 descriptor;

    static {
        g49 g49Var = new g49();
        f10501a = g49Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.TrackLyricsLine", g49Var, 4);
        ps6Var.m8493l("startTimeMs", false);
        ps6Var.m8493l("words", false);
        ps6Var.m8493l("endTimeMs", true);
        ps6Var.m8493l("wordTimings", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = i49.f13767e;
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, fy5.m3837z(hl8Var), fy5.m3837z((a74) kf4VarArr[3].getValue())};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = i49.f13767e;
        boolean z = true;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String str = null;
        List list = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 1);
                i |= 2;
            } else if (iMo3317j == 2) {
                str = (String) yi1VarMo2661c.mo2678x(g48Var, 2, hl8.f12990a, str);
                i |= 4;
            } else {
                if (iMo3317j != 3) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                list = (List) yi1VarMo2661c.mo2678x(g48Var, 3, (a74) kf4VarArr[3].getValue(), list);
                i |= 8;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new i49(i, strMo2668n, strMo2668n2, str, list);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        i49 i49Var = (i49) obj;
        i49Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = i49.f13767e;
        String str = i49Var.f13768a;
        List list = i49Var.f13771d;
        String str2 = i49Var.f13770c;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, i49Var.f13769b);
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 2, hl8.f12990a, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || list != null) {
            zi1VarMo148c.mo134B(g48Var, 3, (a74) kf4VarArr[3].getValue(), list);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
