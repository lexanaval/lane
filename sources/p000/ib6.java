package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ib6 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final ib6 f14198a;
    private static final g48 descriptor;

    static {
        ib6 ib6Var = new ib6();
        f14198a = ib6Var;
        ps6 ps6Var = new ps6("com.skiy.lane.player.PlaybackWaveRequest", ib6Var, 5);
        ps6Var.m8493l("requestId", false);
        ps6Var.m8493l("source", false);
        ps6Var.m8493l("waveId", true);
        ps6Var.m8493l("cursor", true);
        ps6Var.m8493l("mode", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = kb6.f17565f;
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, kf4VarArr[1].getValue(), fy5.m3837z(hl8Var), hl8Var, kf4VarArr[4].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = kb6.f17565f;
        boolean z = true;
        int i = 0;
        String strMo2668n = null;
        vb6 vb6Var = null;
        String str = null;
        String strMo2668n2 = null;
        ti7 ti7Var = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                vb6Var = (vb6) yi1VarMo2661c.mo2672r(g48Var, 1, (a74) kf4VarArr[1].getValue(), vb6Var);
                i |= 2;
            } else if (iMo3317j == 2) {
                str = (String) yi1VarMo2661c.mo2678x(g48Var, 2, hl8.f12990a, str);
                i |= 4;
            } else if (iMo3317j == 3) {
                strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 3);
                i |= 8;
            } else {
                if (iMo3317j != 4) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                ti7Var = (ti7) yi1VarMo2661c.mo2672r(g48Var, 4, (a74) kf4VarArr[4].getValue(), ti7Var);
                i |= 16;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new kb6(i, strMo2668n, vb6Var, str, strMo2668n2, ti7Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        kb6 kb6Var = (kb6) obj;
        kb6Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = kb6.f17565f;
        String str = kb6Var.f17566a;
        ti7 ti7Var = kb6Var.f17570e;
        String str2 = kb6Var.f17569d;
        String str3 = kb6Var.f17568c;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo161p(g48Var, 1, (a74) kf4VarArr[1].getValue(), kb6Var.f17567b);
        if (zi1VarMo148c.mo151f(g48Var) || str3 != null) {
            zi1VarMo148c.mo134B(g48Var, 2, hl8.f12990a, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str2, "0")) {
            zi1VarMo148c.mo170y(g48Var, 3, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || ti7Var != ti7.f34004k) {
            zi1VarMo148c.mo161p(g48Var, 4, (a74) kf4VarArr[4].getValue(), ti7Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
