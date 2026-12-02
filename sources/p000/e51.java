package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e51 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final e51 f7130a;
    private static final g48 descriptor;

    static {
        e51 e51Var = new e51();
        f7130a = e51Var;
        ps6 ps6Var = new ps6("com.skiy.lane.ui.screens.echo.story.CachedImage", e51Var, 3);
        ps6Var.m8493l("slots", false);
        ps6Var.m8493l("palette", false);
        ps6Var.m8493l("sha256", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{g51.f10505d[0].getValue(), z60.f42956a, hl8.f12990a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = g51.f10505d;
        boolean z = true;
        int i = 0;
        List list = null;
        b70 b70Var = null;
        String strMo2668n = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 0, (a74) kf4VarArr[0].getValue(), list);
                i |= 1;
            } else if (iMo3317j == 1) {
                b70Var = (b70) yi1VarMo2661c.mo2672r(g48Var, 1, z60.f42956a, b70Var);
                i |= 2;
            } else {
                if (iMo3317j != 2) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 2);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new g51(i, list, b70Var, strMo2668n);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        g51 g51Var = (g51) obj;
        g51Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo161p(g48Var, 0, (a74) g51.f10505d[0].getValue(), g51Var.f10506a);
        zi1VarMo148c.mo161p(g48Var, 1, z60.f42956a, g51Var.f10507b);
        zi1VarMo148c.mo170y(g48Var, 2, g51Var.f10508c);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
