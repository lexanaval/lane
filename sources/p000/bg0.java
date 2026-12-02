package p000;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bg0 {

    /* JADX INFO: renamed from: a */
    public final ab1 f2592a;

    /* JADX INFO: renamed from: b */
    public final HashMap f2593b;

    public bg0(ab1 ab1Var, HashMap map) {
        this.f2592a = ab1Var;
        this.f2593b = map;
    }

    /* JADX INFO: renamed from: a */
    public final long m1161a(u37 u37Var, long j, int i, boolean z) {
        long jMo213b = j - this.f2592a.mo213b();
        cg0 cg0Var = (cg0) this.f2593b.get(u37Var);
        long j2 = z ? 1L : cg0Var.f4212a;
        int i2 = i - 1;
        return Math.min(Math.max((long) (Math.pow(3.0d, i2) * j2 * Math.max(1.0d, 9.210340371976184d / Math.log((j2 > 1 ? j2 : 2L) * ((long) i2)))), jMo213b), cg0Var.f4213b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bg0)) {
            return false;
        }
        bg0 bg0Var = (bg0) obj;
        return this.f2592a.equals(bg0Var.f2592a) && this.f2593b.equals(bg0Var.f2593b);
    }

    public final int hashCode() {
        return ((this.f2592a.hashCode() ^ 1000003) * 1000003) ^ this.f2593b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f2592a + ", values=" + this.f2593b + "}";
    }
}
