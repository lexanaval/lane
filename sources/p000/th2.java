package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class th2 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final th2 f33944a;
    private static final g48 descriptor;

    static {
        th2 th2Var = new th2();
        f33944a = th2Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.EchoSoundtrackCue", th2Var, 5);
        ps6Var.m8493l("chapterId", false);
        ps6Var.m8493l("trackId", false);
        ps6Var.m8493l("highlightStartMs", true);
        ps6Var.m8493l("durationMs", true);
        ps6Var.m8493l("audioVersion", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{hl8Var, hl8Var, fy5.m3837z(ru4Var), fy5.m3837z(ru4Var), fy5.m3837z(hl8Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        Long l = null;
        Long l2 = null;
        String str = null;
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
                l = (Long) yi1VarMo2661c.mo2678x(g48Var, 2, ru4.f31152a, l);
                i |= 4;
            } else if (iMo3317j == 3) {
                l2 = (Long) yi1VarMo2661c.mo2678x(g48Var, 3, ru4.f31152a, l2);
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
        return new vh2(i, strMo2668n, strMo2668n2, l, l2, str);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        vh2 vh2Var = (vh2) obj;
        vh2Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = vh2Var.f37079a;
        String str2 = vh2Var.f37083e;
        Long l = vh2Var.f37082d;
        Long l2 = vh2Var.f37081c;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, vh2Var.f37080b);
        if (zi1VarMo148c.mo151f(g48Var) || l2 != null) {
            zi1VarMo148c.mo134B(g48Var, 2, ru4.f31152a, l2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 3, ru4.f31152a, l);
        }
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
