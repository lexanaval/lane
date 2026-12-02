package p000;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ho3 {

    /* JADX INFO: renamed from: a */
    public final ab9 f13108a = new ab9();

    /* JADX INFO: renamed from: b */
    public rn3 f13109b = rn3.f30808b;

    /* JADX INFO: renamed from: c */
    public final cf3 f13110c = new cf3((byte) 0);

    /* JADX INFO: renamed from: d */
    public Object f13111d = sn2.f32580a;

    /* JADX INFO: renamed from: e */
    public co8 f13112e = ka5.m6133c();

    /* JADX INFO: renamed from: f */
    public final xj1 f13113f = new xj1();

    /* JADX INFO: renamed from: a */
    public final void m4635a(n99 n99Var) {
        xj1 xj1Var = this.f13113f;
        if (n99Var != null) {
            xj1Var.m12205e(sn7.f32605a, n99Var);
            return;
        }
        i90 i90Var = sn7.f32605a;
        i90Var.getClass();
        xj1Var.m12203c().remove(i90Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m4636b(hp3 hp3Var) {
        ((Map) this.f13113f.m12201a(vm3.f37278a, new zh3((byte) 6))).put(gp3.f11596a, hp3Var);
    }

    /* JADX INFO: renamed from: c */
    public final void m4637c(rn3 rn3Var) {
        rn3Var.getClass();
        this.f13109b = rn3Var;
    }

    /* JADX INFO: renamed from: d */
    public final void m4638d(ho3 ho3Var) {
        ho3Var.getClass();
        this.f13109b = ho3Var.f13109b;
        this.f13111d = ho3Var.f13111d;
        xj1 xj1Var = ho3Var.f13113f;
        m4635a((n99) xj1Var.m12204d(sn7.f32605a));
        ab9 ab9Var = ho3Var.f13108a;
        eb9 eb9Var = ab9Var.f478d;
        ab9 ab9Var2 = this.f13108a;
        ab9Var2.f478d = eb9Var;
        ab9Var2.f475a = ab9Var.f475a;
        ab9Var2.m222e(ab9Var.f477c);
        List list = ab9Var.f482h;
        list.getClass();
        ab9Var2.f482h = list;
        ab9Var2.f479e = ab9Var.f479e;
        ab9Var2.f480f = ab9Var.f480f;
        cf3 cf3Var = new cf3((byte) 1);
        k15.m5950g(cf3Var, ab9Var.f483i);
        ab9Var2.f483i = cf3Var;
        ab9Var2.f484j = new rg2(cf3Var, (byte) 24);
        String str = ab9Var.f481g;
        str.getClass();
        ab9Var2.f481g = str;
        ab9Var2.f476b = ab9Var.f476b;
        List list2 = ab9Var2.f482h;
        list2.getClass();
        ab9Var2.f482h = list2;
        k15.m5950g(this.f13110c, ho3Var.f13110c);
        for (i90 i90Var : xb1.m12040T0(xj1Var.m12203c().keySet())) {
            i90Var.getClass();
            this.f13113f.m12205e(i90Var, xj1Var.m12202b(i90Var));
        }
    }
}
