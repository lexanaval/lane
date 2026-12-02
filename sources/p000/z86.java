package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z86 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final z86 f43015a;
    private static final g48 descriptor;

    static {
        z86 z86Var = new z86();
        f43015a = z86Var;
        ps6 ps6Var = new ps6("com.skiy.lane.player.PlaybackQueueContinuation.Artist", z86Var, 4);
        ps6Var.m8493l("releaseIds", false);
        ps6Var.m8493l("releaseIndex", true);
        ps6Var.m8493l("nextPage", true);
        ps6Var.m8493l("pageSize", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        v04 v04Var = v04.f36362a;
        return new a74[]{b96.f2337e[0].getValue(), v04Var, v04Var, v04Var};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = b96.f2337e;
        boolean z = true;
        int i = 0;
        int iMo2673s = 0;
        int iMo2673s2 = 0;
        int iMo2673s3 = 0;
        List list = null;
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
            } else if (iMo3317j == 2) {
                iMo2673s2 = yi1VarMo2661c.mo2673s(g48Var, 2);
                i |= 4;
            } else {
                if (iMo3317j != 3) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                iMo2673s3 = yi1VarMo2661c.mo2673s(g48Var, 3);
                i |= 8;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new b96(i, list, iMo2673s, iMo2673s2, iMo2673s3);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        b96 b96Var = (b96) obj;
        b96Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        a74 a74Var = (a74) b96.f2337e[0].getValue();
        List list = b96Var.f2338a;
        int i = b96Var.f2341d;
        int i2 = b96Var.f2340c;
        int i3 = b96Var.f2339b;
        zi1VarMo148c.mo161p(g48Var, 0, a74Var, list);
        if (zi1VarMo148c.mo151f(g48Var) || i3 != 0) {
            zi1VarMo148c.mo169x(1, i3, g48Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || i2 != 1) {
            zi1VarMo148c.mo169x(2, i2, g48Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || i != 50) {
            zi1VarMo148c.mo169x(3, i, g48Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
