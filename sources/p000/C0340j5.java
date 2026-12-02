package p000;

import java.util.List;

/* JADX INFO: renamed from: j5 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0340j5 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final C0340j5 f15703a;
    private static final g48 descriptor;

    static {
        C0340j5 c0340j5 = new C0340j5();
        f15703a = c0340j5;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.ActivityBatchResponse", c0340j5, 4);
        ps6Var.m8493l("acceptedEventIds", false);
        ps6Var.m8493l("duplicateEventIds", false);
        ps6Var.m8493l("rejectedEvents", false);
        ps6Var.m8493l("serverTime", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = C0415l5.f19138e;
        return new a74[]{kf4VarArr[0].getValue(), kf4VarArr[1].getValue(), kf4VarArr[2].getValue(), ru4.f31152a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = C0415l5.f19138e;
        int i = 0;
        List list = null;
        List list2 = null;
        List list3 = null;
        long jMo2657D = 0;
        boolean z = true;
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
            } else {
                if (iMo3317j != 3) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 3);
                i |= 8;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new C0415l5(i, list, list2, list3, jMo2657D);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        C0415l5 c0415l5 = (C0415l5) obj;
        c0415l5.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = C0415l5.f19138e;
        zi1VarMo148c.mo161p(g48Var, 0, (a74) kf4VarArr[0].getValue(), c0415l5.f19139a);
        zi1VarMo148c.mo161p(g48Var, 1, (a74) kf4VarArr[1].getValue(), c0415l5.f19140b);
        zi1VarMo148c.mo161p(g48Var, 2, (a74) kf4VarArr[2].getValue(), c0415l5.f19141c);
        zi1VarMo148c.mo155j(g48Var, 3, c0415l5.f19142d);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
