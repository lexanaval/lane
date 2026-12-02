package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w56 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final w56 f38248a;
    private static final g48 descriptor;

    static {
        w56 w56Var = new w56();
        f38248a = w56Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.PlaybackCheckpoint", w56Var, 4);
        ps6Var.m8493l("sequence", false);
        ps6Var.m8493l("action", false);
        ps6Var.m8493l("positionMs", false);
        ps6Var.m8493l("challenge", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{v04.f36362a, y56.f41347e[1].getValue(), ru4.f31152a, fy5.m3837z(hl8.f12990a)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = y56.f41347e;
        int i = 0;
        int iMo2673s = 0;
        a66 a66Var = null;
        String str = null;
        long jMo2657D = 0;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                a66Var = (a66) yi1VarMo2661c.mo2672r(g48Var, 1, (a74) kf4VarArr[1].getValue(), a66Var);
                i |= 2;
            } else if (iMo3317j == 2) {
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 2);
                i |= 4;
            } else {
                if (iMo3317j != 3) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                str = (String) yi1VarMo2661c.mo2678x(g48Var, 3, hl8.f12990a, str);
                i |= 8;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new y56(i, iMo2673s, a66Var, jMo2657D, str);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        y56 y56Var = (y56) obj;
        y56Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = y56.f41347e;
        zi1VarMo148c.mo169x(0, y56Var.f41348a, g48Var);
        zi1VarMo148c.mo161p(g48Var, 1, (a74) kf4VarArr[1].getValue(), y56Var.f41349b);
        zi1VarMo148c.mo155j(g48Var, 2, y56Var.f41350c);
        String str = y56Var.f41351d;
        if (str != null) {
            zi1VarMo148c.mo134B(g48Var, 3, hl8.f12990a, str);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
