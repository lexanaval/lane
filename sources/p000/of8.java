package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class of8 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final of8 f25323a;
    private static final g48 descriptor;

    static {
        of8 of8Var = new of8();
        f25323a = of8Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.SpotifyAdditionalData", of8Var, 2);
        ps6Var.m8493l("artists", true);
        ps6Var.m8493l("album", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{qf8.f28715c[0].getValue(), hl8.f12990a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = qf8.f28715c;
        boolean z = true;
        int i = 0;
        List list = null;
        String strMo2668n = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 0, (a74) kf4VarArr[0].getValue(), list);
                i |= 1;
            } else {
                if (iMo3317j != 1) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 1);
                i |= 2;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new qf8(i, strMo2668n, list);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        qf8 qf8Var = (qf8) obj;
        qf8Var.getClass();
        String str = qf8Var.f28717b;
        List list = qf8Var.f28716a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = qf8.f28715c;
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list, wn2.f38991i)) {
            zi1VarMo148c.mo161p(g48Var, 0, (a74) kf4VarArr[0].getValue(), list);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str, "")) {
            zi1VarMo148c.mo170y(g48Var, 1, str);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
