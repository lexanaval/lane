package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ms0 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final ms0 f22692a;
    private static final g48 descriptor;

    static {
        ms0 ms0Var = new ms0();
        f22692a = ms0Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.repository.BadgeRepository.BadgeApiError", ms0Var, 3);
        ps6Var.m8493l("code", true);
        ps6Var.m8493l("message", true);
        ps6Var.m8493l("requestId", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{fy5.m3837z(hl8Var), fy5.m3837z(hl8Var), fy5.m3837z(hl8Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                str = (String) yi1VarMo2661c.mo2678x(g48Var, 0, hl8.f12990a, str);
                i |= 1;
            } else if (iMo3317j == 1) {
                str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 1, hl8.f12990a, str2);
                i |= 2;
            } else {
                if (iMo3317j != 2) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                str3 = (String) yi1VarMo2661c.mo2678x(g48Var, 2, hl8.f12990a, str3);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new os0(i, str, str2, str3);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        os0 os0Var = (os0) obj;
        os0Var.getClass();
        String str = os0Var.f26163c;
        String str2 = os0Var.f26162b;
        String str3 = os0Var.f26161a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        if (zi1VarMo148c.mo151f(g48Var) || str3 != null) {
            zi1VarMo148c.mo134B(g48Var, 0, hl8.f12990a, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 1, hl8.f12990a, str2);
        }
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
