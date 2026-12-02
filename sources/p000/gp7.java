package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gp7 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final gp7 f11607a;
    private static final g48 descriptor;

    static {
        gp7 gp7Var = new gp7();
        f11607a = gp7Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.repository.ResourcePreloadManifestWire", gp7Var, 3);
        ps6Var.m8493l("schemaVersion", false);
        ps6Var.m8493l("version", false);
        ps6Var.m8493l("resources", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{v04.f36362a, hl8.f12990a, ip7.f15002d[2].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = ip7.f15002d;
        boolean z = true;
        int i = 0;
        int iMo2673s = 0;
        String strMo2668n = null;
        List list = null;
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
            } else {
                if (iMo3317j != 2) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 2, (a74) kf4VarArr[2].getValue(), list);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new ip7(i, iMo2673s, strMo2668n, list);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        ip7 ip7Var = (ip7) obj;
        ip7Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = ip7.f15002d;
        zi1VarMo148c.mo169x(0, ip7Var.f15003a, g48Var);
        zi1VarMo148c.mo170y(g48Var, 1, ip7Var.f15004b);
        zi1VarMo148c.mo161p(g48Var, 2, (a74) kf4VarArr[2].getValue(), ip7Var.f15005c);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
