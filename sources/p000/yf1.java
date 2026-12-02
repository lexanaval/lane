package p000;

import java.util.Collections;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yf1 {

    /* JADX INFO: renamed from: a */
    public String f41791a = null;

    /* JADX INFO: renamed from: b */
    public final HashSet f41792b;

    /* JADX INFO: renamed from: c */
    public final HashSet f41793c;

    /* JADX INFO: renamed from: d */
    public boolean f41794d;

    /* JADX INFO: renamed from: e */
    public final boolean f41795e;

    /* JADX INFO: renamed from: f */
    public qg1 f41796f;

    /* JADX INFO: renamed from: g */
    public final HashSet f41797g;

    public yf1(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.f41792b = hashSet;
        this.f41793c = new HashSet();
        this.f41794d = false;
        this.f41795e = false;
        this.f41797g = new HashSet();
        hashSet.add(qd7.m8700a(cls));
        for (Class cls2 : clsArr) {
            qu4.m8953i(cls2, "Null interface");
            this.f41792b.add(qd7.m8700a(cls2));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12632a(k42 k42Var) {
        if (this.f41792b.contains(k42Var.f17262a)) {
            fr2.m3618q("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.f41793c.add(k42Var);
        }
    }

    /* JADX INFO: renamed from: b */
    public final zf1 m12633b() {
        if (!(this.f41796f != null)) {
            fr2.m3619r("Missing required property: factory.");
            return null;
        }
        return new zf1(this.f41791a, new HashSet(this.f41792b), new HashSet(this.f41793c), this.f41794d ? 1 : 0, this.f41795e ? 1 : 0, this.f41796f, this.f41797g);
    }

    public yf1(qd7 qd7Var, qd7... qd7VarArr) {
        HashSet hashSet = new HashSet();
        this.f41792b = hashSet;
        this.f41793c = new HashSet();
        this.f41794d = false;
        this.f41795e = false;
        this.f41797g = new HashSet();
        hashSet.add(qd7Var);
        for (qd7 qd7Var2 : qd7VarArr) {
            qu4.m8953i(qd7Var2, "Null interface");
        }
        Collections.addAll(this.f41792b, qd7VarArr);
    }
}
