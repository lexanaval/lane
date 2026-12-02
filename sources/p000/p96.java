package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p96 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final p96 f26970a;
    private static final g48 descriptor;

    static {
        p96 p96Var = new p96();
        f26970a = p96Var;
        ps6 ps6Var = new ps6("com.skiy.lane.player.PlaybackQueueSource.Playlist", p96Var, 3);
        ps6Var.m8493l("id", false);
        ps6Var.m8493l("sort", true);
        ps6Var.m8493l("platform", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = r96.f30178d;
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, kf4VarArr[1].getValue(), fy5.m3837z(hl8Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = r96.f30178d;
        boolean z = true;
        int i = 0;
        String strMo2668n = null;
        es6 es6Var = null;
        String str = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                es6Var = (es6) yi1VarMo2661c.mo2672r(g48Var, 1, (a74) kf4VarArr[1].getValue(), es6Var);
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
        return new r96(i, strMo2668n, es6Var, str);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        r96 r96Var = (r96) obj;
        r96Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = r96.f30178d;
        String str = r96Var.f30179a;
        String str2 = r96Var.f30181c;
        es6 es6Var = r96Var.f30180b;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        if (zi1VarMo148c.mo151f(g48Var) || es6Var != es6.f8336k) {
            zi1VarMo148c.mo161p(g48Var, 1, (a74) kf4VarArr[1].getValue(), es6Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 2, hl8.f12990a, str2);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
