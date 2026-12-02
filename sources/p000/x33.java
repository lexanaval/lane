package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x33 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final x33 f39668a;
    private static final g48 descriptor;

    static {
        x33 x33Var = new x33();
        f39668a = x33Var;
        ps6 ps6Var = new ps6("FRIEND_ONLINE_STATUS", x33Var, 4);
        ps6Var.m8493l("laneId", false);
        ps6Var.m8493l("isOnline", true);
        ps6Var.m8493l("lastSeen", true);
        ps6Var.m8493l("presence", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{hl8.f12990a, ny0.f24549a, ru4.f31152a, fy5.m3837z(se9.f32188a)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        int i = 0;
        boolean zMo2679y = false;
        String strMo2668n = null;
        ue9 ue9Var = null;
        long jMo2657D = 0;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 1);
                i |= 2;
            } else if (iMo3317j == 2) {
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 2);
                i |= 4;
            } else {
                if (iMo3317j != 3) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                ue9Var = (ue9) yi1VarMo2661c.mo2678x(g48Var, 3, se9.f32188a, ue9Var);
                i |= 8;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new z33(i, strMo2668n, zMo2679y, jMo2657D, ue9Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        z33 z33Var = (z33) obj;
        z33Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = z33Var.f42786a;
        ue9 ue9Var = z33Var.f42789d;
        long j = z33Var.f42788c;
        boolean z = z33Var.f42787b;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        if (zi1VarMo148c.mo151f(g48Var) || z) {
            zi1VarMo148c.mo159n(g48Var, 1, z);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j != 0) {
            zi1VarMo148c.mo155j(g48Var, 2, j);
        }
        if (zi1VarMo148c.mo151f(g48Var) || ue9Var != null) {
            zi1VarMo148c.mo134B(g48Var, 3, se9.f32188a, ue9Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
