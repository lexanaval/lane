package p000;

import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o94 implements kk9 {

    /* JADX INFO: renamed from: a */
    public final p91 f25021a;

    /* JADX INFO: renamed from: b */
    public final qx7 f25022b;

    /* JADX INFO: renamed from: c */
    public final w73 f25023c;

    public o94(p91 p91Var, qx7 qx7Var, w73 w73Var) {
        this.f25021a = p91Var;
        this.f25022b = qx7Var;
        this.f25023c = w73Var;
    }

    @Override // p000.kk9
    /* JADX INFO: renamed from: c */
    public final gk9 mo4719c(p91 p91Var, yd5 yd5Var) throws ri0 {
        C0877xm c0877xm = new C0877xm(this.f25023c, yd5Var);
        dc1 dc1Var = this.f25022b.f29534e;
        jl9 jl9Var = (jl9) dc1Var.f5827m;
        jl9Var.getClass();
        Object obj = ((HashMap) jl9Var.f16407j).get(n94.f23452i);
        if (obj == null) {
            obj = null;
        }
        if (!z14.m12812k(obj, Boolean.TRUE)) {
            return (gk9) this.f25022b.m9028e(this.f25021a, c0877xm, null);
        }
        String str = p91Var.m8338d() + '-' + f95.m3330B().toString();
        q99 q99Var = new q99(p91Var);
        q99 q99Var2 = mk9.f22386a;
        s58 s58Var = (s58) dc1Var.f5825k;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) s58Var.f31637l;
        dc1 dc1Var2 = (dc1) s58Var.f31635j;
        iv0 iv0Var = (iv0) dc1Var2.f5823i;
        iv0Var.getClass();
        yj4 yj4Var = yj4.f41963i;
        iv0Var.m5302n1(yj4Var, "| (+) Scope - id:'" + str + "' q:'" + q99Var + '\'');
        Set set = (Set) s58Var.f31636k;
        if (!set.contains(q99Var)) {
            iv0 iv0Var2 = (iv0) dc1Var2.f5823i;
            iv0Var2.getClass();
            iv0Var2.m5302n1(yj4Var, "| Scope '" + q99Var + "' not defined. Creating it ...");
            set.add(q99Var);
        }
        if (concurrentHashMap.containsKey(str)) {
            throw new ri0(ml1.m7224l("Scope with id '", str, "' is already created"));
        }
        qx7 qx7Var = new qx7(q99Var, str, q99Var2, (dc1) s58Var.f31635j, 4);
        qx7[] qx7VarArr = {(qx7) s58Var.f31638m};
        if (qx7Var.f29532c) {
            fr2.m3619r("Can't add scope link to a root scope");
            return null;
        }
        qx7Var.f29535f.addAll(0, r00.m9104o0(qx7VarArr));
        concurrentHashMap.put(str, qx7Var);
        qx7 qx7Var2 = this.f25022b;
        if (!qx7Var2.f29532c) {
            qx7[] qx7VarArr2 = {qx7Var2};
            if (qx7Var.f29532c) {
                fr2.m3619r("Can't add scope link to a root scope");
                return null;
            }
            qx7Var.f29535f.addAll(0, r00.m9104o0(qx7VarArr2));
        }
        gk9 gk9Var = (gk9) qx7Var.m9028e(this.f25021a, c0877xm, null);
        nk9 nk9Var = new nk9(dc1Var, str);
        hk9 hk9Var = gk9Var.f11436a;
        if (hk9Var.f12957d) {
            hk9.m4591a(nk9Var);
            return gk9Var;
        }
        synchronized (hk9Var.f12954a) {
            hk9Var.f12956c.add(nk9Var);
        }
        return gk9Var;
    }
}
