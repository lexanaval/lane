package p000;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tv7 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final tv7 f34745a;
    private static final g48 descriptor;

    static {
        tv7 tv7Var = new tv7();
        f34745a = tv7Var;
        ps6 ps6Var = new ps6("com.skiy.lane.ui.screens.echo.SavedEdition", tv7Var, 5);
        ps6Var.m8493l("namespace", false);
        ps6Var.m8493l("generation", false);
        ps6Var.m8493l("report", false);
        ps6Var.m8493l("cues", false);
        ps6Var.m8493l("files", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = vv7.f37679f;
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, dh2.f6156a, kf4VarArr[3].getValue(), kf4VarArr[4].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = vv7.f37679f;
        boolean z = true;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        fh2 fh2Var = null;
        List list = null;
        Map map = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 1);
                i |= 2;
            } else if (iMo3317j == 2) {
                fh2Var = (fh2) yi1VarMo2661c.mo2672r(g48Var, 2, dh2.f6156a, fh2Var);
                i |= 4;
            } else if (iMo3317j == 3) {
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 3, (a74) kf4VarArr[3].getValue(), list);
                i |= 8;
            } else {
                if (iMo3317j != 4) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                map = (Map) yi1VarMo2661c.mo2672r(g48Var, 4, (a74) kf4VarArr[4].getValue(), map);
                i |= 16;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new vv7(i, strMo2668n, strMo2668n2, fh2Var, list, map);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        vv7 vv7Var = (vv7) obj;
        vv7Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = vv7.f37679f;
        zi1VarMo148c.mo170y(g48Var, 0, vv7Var.f37680a);
        zi1VarMo148c.mo170y(g48Var, 1, vv7Var.f37681b);
        zi1VarMo148c.mo161p(g48Var, 2, dh2.f6156a, vv7Var.f37682c);
        zi1VarMo148c.mo161p(g48Var, 3, (a74) kf4VarArr[3].getValue(), vv7Var.f37683d);
        zi1VarMo148c.mo161p(g48Var, 4, (a74) kf4VarArr[4].getValue(), vv7Var.f37684e);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
