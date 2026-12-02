package p000;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gh2 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final gh2 f11102a;
    private static final g48 descriptor;

    static {
        gh2 gh2Var = new gh2();
        f11102a = gh2Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.EchoReportSoundtrackCandidates", gh2Var, 5);
        ps6Var.m8493l("topTracks", false);
        ps6Var.m8493l("albumTracks", false);
        ps6Var.m8493l("artistTracks", false);
        ps6Var.m8493l("monthlyTracks", false);
        ps6Var.m8493l("durationsMs", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = ih2.f14576f;
        return new a74[]{kf4VarArr[0].getValue(), kf4VarArr[1].getValue(), kf4VarArr[2].getValue(), kf4VarArr[3].getValue(), kf4VarArr[4].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = ih2.f14576f;
        boolean z = true;
        int i = 0;
        List list = null;
        List list2 = null;
        List list3 = null;
        Map map = null;
        Map map2 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 0, (a74) kf4VarArr[0].getValue(), list);
                i |= 1;
            } else if (iMo3317j == 1) {
                list2 = (List) yi1VarMo2661c.mo2672r(g48Var, 1, (a74) kf4VarArr[1].getValue(), list2);
                i |= 2;
            } else if (iMo3317j == 2) {
                list3 = (List) yi1VarMo2661c.mo2672r(g48Var, 2, (a74) kf4VarArr[2].getValue(), list3);
                i |= 4;
            } else if (iMo3317j == 3) {
                map = (Map) yi1VarMo2661c.mo2672r(g48Var, 3, (a74) kf4VarArr[3].getValue(), map);
                i |= 8;
            } else {
                if (iMo3317j != 4) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                map2 = (Map) yi1VarMo2661c.mo2672r(g48Var, 4, (a74) kf4VarArr[4].getValue(), map2);
                i |= 16;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new ih2(i, list, list2, list3, map, map2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        ih2 ih2Var = (ih2) obj;
        ih2Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = ih2.f14576f;
        zi1VarMo148c.mo161p(g48Var, 0, (a74) kf4VarArr[0].getValue(), ih2Var.f14577a);
        zi1VarMo148c.mo161p(g48Var, 1, (a74) kf4VarArr[1].getValue(), ih2Var.f14578b);
        zi1VarMo148c.mo161p(g48Var, 2, (a74) kf4VarArr[2].getValue(), ih2Var.f14579c);
        zi1VarMo148c.mo161p(g48Var, 3, (a74) kf4VarArr[3].getValue(), ih2Var.f14580d);
        zi1VarMo148c.mo161p(g48Var, 4, (a74) kf4VarArr[4].getValue(), ih2Var.f14581e);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
