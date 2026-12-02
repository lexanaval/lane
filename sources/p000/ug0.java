package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ug0 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final ug0 f35628a;
    private static final g48 descriptor;

    static {
        ug0 ug0Var = new ug0();
        f35628a = ug0Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.AvatarBadgeSlot", ug0Var, 5);
        ps6Var.m8493l("slot", false);
        ps6Var.m8493l("kind", false);
        ps6Var.m8493l("badge", true);
        ps6Var.m8493l("rotationDegrees", true);
        ps6Var.m8493l("previewImageUrl", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{v04.f36362a, wg0.f38649f[1].getValue(), fy5.m3837z(wp0.f39090a), zw2.f44007a, fy5.m3837z(hl8.f12990a)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = wg0.f38649f;
        int i = 0;
        int iMo2673s = 0;
        qg0 qg0Var = null;
        yp0 yp0Var = null;
        String str = null;
        float fMo2665i = 0.0f;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                qg0Var = (qg0) yi1VarMo2661c.mo2672r(g48Var, 1, (a74) kf4VarArr[1].getValue(), qg0Var);
                i |= 2;
            } else if (iMo3317j == 2) {
                yp0Var = (yp0) yi1VarMo2661c.mo2678x(g48Var, 2, wp0.f39090a, yp0Var);
                i |= 4;
            } else if (iMo3317j == 3) {
                fMo2665i = yi1VarMo2661c.mo2665i(g48Var, 3);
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
        return new wg0(i, iMo2673s, qg0Var, yp0Var, fMo2665i, str);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        wg0 wg0Var = (wg0) obj;
        wg0Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = wg0.f38649f;
        int i = wg0Var.f38650a;
        String str = wg0Var.f38654e;
        float f = wg0Var.f38653d;
        yp0 yp0Var = wg0Var.f38652c;
        zi1VarMo148c.mo169x(0, i, g48Var);
        zi1VarMo148c.mo161p(g48Var, 1, (a74) kf4VarArr[1].getValue(), wg0Var.f38651b);
        if (zi1VarMo148c.mo151f(g48Var) || yp0Var != null) {
            zi1VarMo148c.mo134B(g48Var, 2, wp0.f39090a, yp0Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || Float.compare(f, 0.0f) != 0) {
            zi1VarMo148c.mo139G(g48Var, 3, f);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str != null) {
            zi1VarMo148c.mo134B(g48Var, 4, hl8.f12990a, str);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
