package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qf2 {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f28699d = 0;

    /* JADX INFO: renamed from: a */
    public final jj2 f28700a;

    /* JADX INFO: renamed from: b */
    public final Map f28701b;

    /* JADX INFO: renamed from: c */
    public final Integer f28702c;

    static {
        rh2 rh2Var = sh2.Companion;
    }

    public qf2(jj2 jj2Var, Map map) {
        jj2Var.getClass();
        map.getClass();
        this.f28700a = jj2Var;
        this.f28701b = map;
        this.f28702c = jj2Var.f16306o.contains(mf2.f22143p) ? 1 : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qf2)) {
            return false;
        }
        qf2 qf2Var = (qf2) obj;
        return z14.m12812k(this.f28700a, qf2Var.f28700a) && z14.m12812k(this.f28701b, qf2Var.f28701b);
    }

    public final int hashCode() {
        return this.f28701b.hashCode() + (this.f28700a.hashCode() * 31);
    }

    public final String toString() {
        return "EchoCompleteContent(data=" + this.f28700a + ", portraits=" + this.f28701b + ")";
    }
}
