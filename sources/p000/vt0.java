package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vt0 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f37535i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ zt0 f37536j;

    public /* synthetic */ vt0(zt0 zt0Var, byte b) {
        this.f37535i = b;
        this.f37536j = zt0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m11105a(t07 t07Var, nn1 nn1Var) {
        ut0 ut0Var;
        zt0 zt0Var;
        xf5 xf5Var;
        if (nn1Var instanceof ut0) {
            ut0Var = (ut0) nn1Var;
            int i = ut0Var.f36110p;
            if ((i & Integer.MIN_VALUE) != 0) {
                ut0Var.f36110p = i - Integer.MIN_VALUE;
            } else {
                ut0Var = new ut0(this, nn1Var);
            }
        } else {
            ut0Var = new ut0(this, nn1Var);
        }
        Object obj = ut0Var.f36108n;
        int i2 = ut0Var.f36110p;
        if (i2 == 0) {
            yy4.m12769w(obj);
            zt0Var = this.f37536j;
            xf5 xf5Var2 = zt0Var.f43880f;
            ut0Var.f36106l = xf5Var2;
            ut0Var.f36107m = zt0Var;
            ut0Var.f36110p = 1;
            Object objMo11012f = xf5Var2.mo11012f(ut0Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
            xf5Var = xf5Var2;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zt0Var = ut0Var.f36107m;
            xf5Var = ut0Var.f36106l;
            yy4.m12769w(obj);
        }
        try {
            xk7 xk7Var = zt0.f43874x;
            zt0Var.m13138q();
            return dc9.f5870a;
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        switch (this.f37535i) {
            case 0:
                return m11105a((t07) obj, nn1Var);
            default:
                List list = (List) obj;
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((r48) it.next()) instanceof qk0) {
                            return this.f37536j.m13132h(nn1Var);
                        }
                    }
                }
                return dc9.f5870a;
        }
    }
}
