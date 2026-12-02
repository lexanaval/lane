package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w44 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final w44 f38113a;
    private static final g48 descriptor;

    static {
        w44 w44Var = new w44();
        f38113a = w44Var;
        ps6 ps6Var = new ps6("com.skiy.lane.diagnostics.JsonDiagnosticStorage.Snapshot", w44Var, 2);
        ps6Var.m8493l("schemaVersion", true);
        ps6Var.m8493l("events", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{v04.f36362a, y44.f41289c[1].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = y44.f41289c;
        boolean z = true;
        int i = 0;
        int iMo2673s = 0;
        List list = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 0);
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
        return new y44(i, iMo2673s, list);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        y44 y44Var = (y44) obj;
        y44Var.getClass();
        int i = y44Var.f41290a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = y44.f41289c;
        if (zi1VarMo148c.mo151f(g48Var) || i != 2) {
            zi1VarMo148c.mo169x(0, i, g48Var);
        }
        zi1VarMo148c.mo161p(g48Var, 1, (a74) kf4VarArr[1].getValue(), y44Var.f41291b);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
