package p000;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class aj2 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final aj2 f880a;
    private static final g48 descriptor;

    static {
        aj2 aj2Var = new aj2();
        f880a = aj2Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.EchoSoundtrackResponse", aj2Var, 2);
        ps6Var.m8493l("chapters", false);
        ps6Var.m8493l("streams", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = cj2.f4385c;
        return new a74[]{kf4VarArr[0].getValue(), kf4VarArr[1].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = cj2.f4385c;
        boolean z = true;
        int i = 0;
        List list = null;
        Map map = null;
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
                map = (Map) yi1VarMo2661c.mo2672r(g48Var, 1, (a74) kf4VarArr[1].getValue(), map);
                i |= 2;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new cj2(i, list, map);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        cj2 cj2Var = (cj2) obj;
        cj2Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = cj2.f4385c;
        zi1VarMo148c.mo161p(g48Var, 0, (a74) kf4VarArr[0].getValue(), cj2Var.f4386a);
        zi1VarMo148c.mo161p(g48Var, 1, (a74) kf4VarArr[1].getValue(), cj2Var.f4387b);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
