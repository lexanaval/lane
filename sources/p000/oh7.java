package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oh7 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final oh7 f25397a;
    private static final g48 descriptor;

    static {
        oh7 oh7Var = new oh7();
        f25397a = oh7Var;
        ps6 ps6Var = new ps6("recommendation_impression", oh7Var, 5);
        ps6Var.m8493l("eventId", false);
        ps6Var.m8493l("sessionId", false);
        ps6Var.m8493l("occurredAt", false);
        ps6Var.m8493l("trackingToken", false);
        ps6Var.m8493l("visibleMs", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{hl8Var, hl8Var, ru4Var, hl8Var, ru4Var};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        boolean z = true;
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
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 2);
                i |= 4;
            } else if (iMo3317j == 3) {
                strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 3);
                i |= 8;
            } else {
                if (iMo3317j != 4) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 4);
                i |= 16;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new qh7(i, jMo2657D, jMo2657D2, strMo2668n, strMo2668n2, strMo2668n3);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        qh7 qh7Var = (qh7) obj;
        qh7Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo170y(g48Var, 0, qh7Var.f28831a);
        zi1VarMo148c.mo170y(g48Var, 1, qh7Var.f28832b);
        zi1VarMo148c.mo155j(g48Var, 2, qh7Var.f28833c);
        zi1VarMo148c.mo170y(g48Var, 3, qh7Var.f28834d);
        zi1VarMo148c.mo155j(g48Var, 4, qh7Var.f28835e);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
