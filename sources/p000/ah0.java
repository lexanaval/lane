package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ah0 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final ah0 f772a;
    private static final g48 descriptor;

    static {
        ah0 ah0Var = new ah0();
        f772a = ah0Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.AvatarFrame", ah0Var, 3);
        ps6Var.m8493l("kind", true);
        ps6Var.m8493l("colors", true);
        ps6Var.m8493l("angleDegrees", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = ch0.f4272d;
        return new a74[]{kf4VarArr[0].getValue(), kf4VarArr[1].getValue(), zw2.f44007a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = ch0.f4272d;
        float fMo2665i = 0.0f;
        boolean z = true;
        int i = 0;
        eh0 eh0Var = null;
        List list = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                eh0Var = (eh0) yi1VarMo2661c.mo2672r(g48Var, 0, (a74) kf4VarArr[0].getValue(), eh0Var);
                i |= 1;
            } else if (iMo3317j == 1) {
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 1, (a74) kf4VarArr[1].getValue(), list);
                i |= 2;
            } else {
                if (iMo3317j != 2) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                fMo2665i = yi1VarMo2661c.mo2665i(g48Var, 2);
                i |= 4;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new ch0(i, eh0Var, list, fMo2665i);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        ch0 ch0Var = (ch0) obj;
        ch0Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = ch0.f4272d;
        zi1VarMo148c.mo161p(g48Var, 0, (a74) kf4VarArr[0].getValue(), ch0Var.f4273a);
        zi1VarMo148c.mo161p(g48Var, 1, (a74) kf4VarArr[1].getValue(), ch0Var.f4274b);
        zi1VarMo148c.mo139G(g48Var, 2, ch0Var.f4275c);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
