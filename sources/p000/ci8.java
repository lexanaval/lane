package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ci8 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final ci8 f4373a;
    private static final g48 descriptor;

    static {
        ci8 ci8Var = new ci8();
        f4373a = ci8Var;
        ps6 ps6Var = new ps6("com.skiy.lane.diagnostics.StoredDiagnostic", ci8Var, 4);
        ps6Var.m8493l("event", false);
        ps6Var.m8493l("selected", false);
        ps6Var.m8493l("batchId", true);
        ps6Var.m8493l("appVersion", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{q62.f28423a, ny0.f24549a, fy5.m3837z(hl8Var), fy5.m3837z(hl8Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        boolean zMo2679y = false;
        s62 s62Var = null;
        String str = null;
        String str2 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                s62Var = (s62) yi1VarMo2661c.mo2672r(g48Var, 0, q62.f28423a, s62Var);
                i |= 1;
            } else if (iMo3317j == 1) {
                zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 1);
                i |= 2;
            } else if (iMo3317j == 2) {
                str = (String) yi1VarMo2661c.mo2678x(g48Var, 2, hl8.f12990a, str);
                i |= 4;
            } else {
                if (iMo3317j != 3) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 3, hl8.f12990a, str2);
                i |= 8;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new ei8(i, s62Var, zMo2679y, str, str2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        ei8 ei8Var = (ei8) obj;
        ei8Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        q62 q62Var = q62.f28423a;
        s62 s62Var = ei8Var.f7785a;
        String str = ei8Var.f7788d;
        String str2 = ei8Var.f7787c;
        zi1VarMo148c.mo161p(g48Var, 0, q62Var, s62Var);
        zi1VarMo148c.mo159n(g48Var, 1, ei8Var.f7786b);
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 2, hl8.f12990a, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str != null) {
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
