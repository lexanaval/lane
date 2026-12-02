package p000;

import java.util.List;

/* JADX INFO: renamed from: q7 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0602q7 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final C0602q7 f28448a;
    private static final g48 descriptor;

    static {
        C0602q7 c0602q7 = new C0602q7();
        f28448a = c0602q7;
        ps6 ps6Var = new ps6("com.skiy.lane.activity.ActivityPlaybackJournal", c0602q7, 3);
        ps6Var.m8493l("checkpoint", true);
        ps6Var.m8493l("terminals", true);
        ps6Var.m8493l("additionalCheckpoints", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = C0677s7.f31711d;
        return new a74[]{fy5.m3837z(o56.f24855a), kf4VarArr[1].getValue(), kf4VarArr[2].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = C0677s7.f31711d;
        boolean z = true;
        int i = 0;
        q56 q56Var = null;
        List list = null;
        List list2 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                q56Var = (q56) yi1VarMo2661c.mo2678x(g48Var, 0, o56.f24855a, q56Var);
                i |= 1;
            } else if (iMo3317j == 1) {
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 1, (a74) kf4VarArr[1].getValue(), list);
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
        return new C0677s7(i, q56Var, list, list2);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        C0677s7 c0677s7 = (C0677s7) obj;
        c0677s7.getClass();
        List list = c0677s7.f31714c;
        List list2 = c0677s7.f31713b;
        q56 q56Var = c0677s7.f31712a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = C0677s7.f31711d;
        if (zi1VarMo148c.mo151f(g48Var) || q56Var != null) {
            zi1VarMo148c.mo134B(g48Var, 0, o56.f24855a, q56Var);
        }
        boolean zMo151f = zi1VarMo148c.mo151f(g48Var);
        wn2 wn2Var = wn2.f38991i;
        if (zMo151f || !z14.m12812k(list2, wn2Var)) {
            zi1VarMo148c.mo161p(g48Var, 1, (a74) kf4VarArr[1].getValue(), list2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list, wn2Var)) {
            zi1VarMo148c.mo161p(g48Var, 2, (a74) kf4VarArr[2].getValue(), list);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
