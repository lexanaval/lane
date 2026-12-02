package p000;

import java.util.List;

/* JADX INFO: renamed from: g5 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0231g5 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final C0231g5 f10502a;
    private static final g48 descriptor;

    static {
        C0231g5 c0231g5 = new C0231g5();
        f10502a = c0231g5;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.ActivityBatchRequest", c0231g5, 1);
        ps6Var.m8493l("events", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{C0305i5.f13772b[0].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = C0305i5.f13772b;
        boolean z = true;
        int i = 0;
        List list = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else {
                if (iMo3317j != 0) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 0, (a74) kf4VarArr[0].getValue(), list);
                i = 1;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new C0305i5(i, list);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        C0305i5 c0305i5 = (C0305i5) obj;
        c0305i5.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo161p(g48Var, 0, (a74) C0305i5.f13772b[0].getValue(), c0305i5.f13773a);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
