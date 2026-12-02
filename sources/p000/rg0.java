package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rg0 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final rg0 f30427a;
    private static final g48 descriptor;

    static {
        rg0 rg0Var = new rg0();
        f30427a = rg0Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.AvatarBadgePreview", rg0Var, 4);
        ps6Var.m8493l("slot", false);
        ps6Var.m8493l("instanceId", false);
        ps6Var.m8493l("previewImageUrl", false);
        ps6Var.m8493l("rotationDegrees", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{v04.f36362a, hl8Var, hl8Var, zw2.f44007a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        int i = 0;
        int iMo2673s = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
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
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 1);
                i |= 2;
            } else if (iMo3317j == 2) {
                strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 2);
                i |= 4;
            } else {
                if (iMo3317j != 3) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                fMo2665i = yi1VarMo2661c.mo2665i(g48Var, 3);
                i |= 8;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new tg0(i, iMo2673s, strMo2668n, strMo2668n2, fMo2665i);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        tg0 tg0Var = (tg0) obj;
        tg0Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        int i = tg0Var.f33913a;
        float f = tg0Var.f33916d;
        zi1VarMo148c.mo169x(0, i, g48Var);
        zi1VarMo148c.mo170y(g48Var, 1, tg0Var.f33914b);
        zi1VarMo148c.mo170y(g48Var, 2, tg0Var.f33915c);
        if (zi1VarMo148c.mo151f(g48Var) || Float.compare(f, 0.0f) != 0) {
            zi1VarMo148c.mo139G(g48Var, 3, f);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
