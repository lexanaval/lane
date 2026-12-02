package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oc8 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final oc8 f25224a;
    private static final g48 descriptor;

    static {
        oc8 oc8Var = new oc8();
        f25224a = oc8Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.SmartHintsResponse", oc8Var, 3);
        ps6Var.m8493l("bestTextMatches", false);
        ps6Var.m8493l("token", true);
        ps6Var.m8493l("entities", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = qc8.f28626d;
        return new a74[]{kf4VarArr[0].getValue(), fy5.m3837z(hl8.f12990a), kf4VarArr[2].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = qc8.f28626d;
        boolean z = true;
        int i = 0;
        List list = null;
        String str = null;
        List list2 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 0, (a74) kf4VarArr[0].getValue(), list);
                i |= 1;
            } else if (iMo3317j == 1) {
                str = (String) yi1VarMo2661c.mo2678x(g48Var, 1, hl8.f12990a, str);
                i |= 2;
            } else {
                if (iMo3317j != 2) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                list2 = (List) yi1VarMo2661c.mo2672r(g48Var, 2, (a74) kf4VarArr[2].getValue(), list2);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new qc8(i, str, list, list2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        qc8 qc8Var = (qc8) obj;
        qc8Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = qc8.f28626d;
        a74 a74Var = (a74) kf4VarArr[0].getValue();
        List list = qc8Var.f28627a;
        String str = qc8Var.f28628b;
        zi1VarMo148c.mo161p(g48Var, 0, a74Var, list);
        if (zi1VarMo148c.mo151f(g48Var) || str != null) {
            zi1VarMo148c.mo134B(g48Var, 1, hl8.f12990a, str);
        }
        zi1VarMo148c.mo161p(g48Var, 2, (a74) kf4VarArr[2].getValue(), qc8Var.f28629c);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
