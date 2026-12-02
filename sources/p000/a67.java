package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a67 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final a67 f262a;
    private static final g48 descriptor;

    static {
        a67 a67Var = new a67();
        f262a = a67Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.ProfileAppearanceUpdateRequest", a67Var, 4);
        ps6Var.m8493l("frame", false);
        ps6Var.m8493l("slots", false);
        ps6Var.m8493l("expectedRevision", false);
        ps6Var.m8493l("requestId", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{ah0.f772a, c67.f3769e[1].getValue(), ru4.f31152a, hl8.f12990a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = c67.f3769e;
        int i = 0;
        ch0 ch0Var = null;
        List list = null;
        String strMo2668n = null;
        long jMo2657D = 0;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                ch0Var = (ch0) yi1VarMo2661c.mo2672r(g48Var, 0, ah0.f772a, ch0Var);
                i |= 1;
            } else if (iMo3317j == 1) {
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 1, (a74) kf4VarArr[1].getValue(), list);
                i |= 2;
            } else if (iMo3317j == 2) {
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 2);
                i |= 4;
            } else {
                if (iMo3317j != 3) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 3);
                i |= 8;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new c67(i, ch0Var, list, jMo2657D, strMo2668n);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        c67 c67Var = (c67) obj;
        c67Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = c67.f3769e;
        zi1VarMo148c.mo161p(g48Var, 0, ah0.f772a, c67Var.f3770a);
        zi1VarMo148c.mo161p(g48Var, 1, (a74) kf4VarArr[1].getValue(), c67Var.f3771b);
        zi1VarMo148c.mo155j(g48Var, 2, c67Var.f3772c);
        zi1VarMo148c.mo170y(g48Var, 3, c67Var.f3773d);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
