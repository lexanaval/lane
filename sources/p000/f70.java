package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f70 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final f70 f8924a;
    private static final g48 descriptor;

    static {
        f70 f70Var = new f70();
        f8924a = f70Var;
        ps6 ps6Var = new ps6("com.skiy.lane.ui.screens.echo.story.ArtworkIndex", f70Var, 2);
        ps6Var.m8493l("winter", false);
        ps6Var.m8493l("images", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{ny0.f24549a, h70.f12292c[1].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = h70.f12292c;
        boolean z = true;
        int i = 0;
        boolean zMo2679y = false;
        List list = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 0);
                i |= 1;
            } else {
                if (iMo3317j != 1) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 1, (a74) kf4VarArr[1].getValue(), list);
                i |= 2;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new h70(i, list, zMo2679y);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        h70 h70Var = (h70) obj;
        h70Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = h70.f12292c;
        zi1VarMo148c.mo159n(g48Var, 0, h70Var.f12293a);
        zi1VarMo148c.mo161p(g48Var, 1, (a74) kf4VarArr[1].getValue(), h70Var.f12294b);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
