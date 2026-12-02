package p000;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p11 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final p11 f26590a;
    private static final g48 descriptor;

    static {
        p11 p11Var = new p11();
        f26590a = p11Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.BulkInvitationResponse", p11Var, 3);
        ps6Var.m8493l("successful", false);
        ps6Var.m8493l("failed", false);
        ps6Var.m8493l("invitations", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = r11.f29715d;
        return new a74[]{kf4VarArr[0].getValue(), kf4VarArr[1].getValue(), kf4VarArr[2].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = r11.f29715d;
        boolean z = true;
        int i = 0;
        List list = null;
        Map map = null;
        List list2 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 0, (a74) kf4VarArr[0].getValue(), list);
                i |= 1;
            } else if (iMo3317j == 1) {
                map = (Map) yi1VarMo2661c.mo2672r(g48Var, 1, (a74) kf4VarArr[1].getValue(), map);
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
        return new r11(i, list, map, list2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        r11 r11Var = (r11) obj;
        r11Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = r11.f29715d;
        a74 a74Var = (a74) kf4VarArr[0].getValue();
        List list = r11Var.f29716a;
        List list2 = r11Var.f29718c;
        zi1VarMo148c.mo161p(g48Var, 0, a74Var, list);
        zi1VarMo148c.mo161p(g48Var, 1, (a74) kf4VarArr[1].getValue(), r11Var.f29717b);
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list2, wn2.f38991i)) {
            zi1VarMo148c.mo161p(g48Var, 2, (a74) kf4VarArr[2].getValue(), list2);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
