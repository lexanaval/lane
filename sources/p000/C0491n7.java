package p000;

import java.util.List;

/* JADX INFO: renamed from: n7 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0491n7 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final C0491n7 f23374a;
    private static final g48 descriptor;

    static {
        C0491n7 c0491n7 = new C0491n7();
        f23374a = c0491n7;
        ps6 ps6Var = new ps6("com.skiy.lane.activity.ActivityOutboxSnapshot", c0491n7, 4);
        ps6Var.m8493l("pending", true);
        ps6Var.m8493l("checkpoint", true);
        ps6Var.m8493l("terminals", true);
        ps6Var.m8493l("additionalCheckpoints", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = C0565p7.f26889e;
        return new a74[]{kf4VarArr[0].getValue(), fy5.m3837z(o56.f24855a), kf4VarArr[2].getValue(), kf4VarArr[3].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = C0565p7.f26889e;
        boolean z = true;
        int i = 0;
        List list = null;
        q56 q56Var = null;
        List list2 = null;
        List list3 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 0, (a74) kf4VarArr[0].getValue(), list);
                i |= 1;
            } else if (iMo3317j == 1) {
                q56Var = (q56) yi1VarMo2661c.mo2678x(g48Var, 1, o56.f24855a, q56Var);
                i |= 2;
            } else if (iMo3317j == 2) {
                list2 = (List) yi1VarMo2661c.mo2672r(g48Var, 2, (a74) kf4VarArr[2].getValue(), list2);
                i |= 4;
            } else {
                if (iMo3317j != 3) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                list3 = (List) yi1VarMo2661c.mo2672r(g48Var, 3, (a74) kf4VarArr[3].getValue(), list3);
                i |= 8;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new C0565p7(i, list, q56Var, list2, list3);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        C0565p7 c0565p7 = (C0565p7) obj;
        c0565p7.getClass();
        List list = c0565p7.f26893d;
        List list2 = c0565p7.f26892c;
        q56 q56Var = c0565p7.f26891b;
        List list3 = c0565p7.f26890a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = C0565p7.f26889e;
        boolean zMo151f = zi1VarMo148c.mo151f(g48Var);
        wn2 wn2Var = wn2.f38991i;
        if (zMo151f || !z14.m12812k(list3, wn2Var)) {
            zi1VarMo148c.mo161p(g48Var, 0, (a74) kf4VarArr[0].getValue(), list3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || q56Var != null) {
            zi1VarMo148c.mo134B(g48Var, 1, o56.f24855a, q56Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list2, wn2Var)) {
            zi1VarMo148c.mo161p(g48Var, 2, (a74) kf4VarArr[2].getValue(), list2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list, wn2Var)) {
            zi1VarMo148c.mo161p(g48Var, 3, (a74) kf4VarArr[3].getValue(), list);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
