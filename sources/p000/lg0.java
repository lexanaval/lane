package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lg0 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final lg0 f19711a;
    private static final g48 descriptor;

    static {
        lg0 lg0Var = new lg0();
        f19711a = lg0Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.AvatarAppearance", lg0Var, 5);
        ps6Var.m8493l("laneId", false);
        ps6Var.m8493l("revision", false);
        ps6Var.m8493l("updatedAt", true);
        ps6Var.m8493l("frame", true);
        ps6Var.m8493l("slots", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = ng0.f23772g;
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{hl8.f12990a, ru4Var, ru4Var, ah0.f772a, kf4VarArr[4].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = ng0.f23772g;
        int i = 0;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        List list = null;
        String strMo2668n = null;
        ch0 ch0Var = null;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 1);
                i |= 2;
            } else if (iMo3317j == 2) {
                jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 2);
                i |= 4;
            } else if (iMo3317j == 3) {
                ch0Var = (ch0) yi1VarMo2661c.mo2672r(g48Var, 3, ah0.f772a, ch0Var);
                i |= 8;
            } else {
                if (iMo3317j != 4) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 4, (a74) kf4VarArr[4].getValue(), list);
                i |= 16;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new ng0(i, strMo2668n, jMo2657D, jMo2657D2, ch0Var, list);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0042  */
    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        ng0 ng0Var = (ng0) obj;
        ng0Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = ng0.f23772g;
        String str = ng0Var.f23773a;
        List list = ng0Var.f23777e;
        ch0 ch0Var = ng0Var.f23776d;
        long j = ng0Var.f23775c;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo155j(g48Var, 1, ng0Var.f23774b);
        if (zi1VarMo148c.mo151f(g48Var) || j != 0) {
            zi1VarMo148c.mo155j(g48Var, 2, j);
        }
        if (zi1VarMo148c.mo151f(g48Var)) {
            zi1VarMo148c.mo161p(g48Var, 3, ah0.f772a, ch0Var);
        } else {
            if (!z14.m12812k(ch0Var, new ch0((eh0) null, (List) (0 == true ? 1 : 0), 7))) {
                zi1VarMo148c.mo161p(g48Var, 3, ah0.f772a, ch0Var);
            }
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list, wn2.f38991i)) {
            zi1VarMo148c.mo161p(g48Var, 4, (a74) kf4VarArr[4].getValue(), list);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
