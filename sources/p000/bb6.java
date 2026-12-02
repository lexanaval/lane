package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bb6 {

    /* JADX INFO: renamed from: a */
    public final long f2423a;

    /* JADX INFO: renamed from: b */
    public final Map f2424b;

    public bb6(long j, Map map) {
        this.f2423a = j;
        this.f2424b = map;
    }

    /* JADX INFO: renamed from: a */
    public static bb6 m999a(bb6 bb6Var, Map map) {
        long j = bb6Var.f2423a;
        bb6Var.getClass();
        return new bb6(j, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bb6)) {
            return false;
        }
        bb6 bb6Var = (bb6) obj;
        return this.f2423a == bb6Var.f2423a && this.f2424b.equals(bb6Var.f2424b);
    }

    public final int hashCode() {
        return this.f2424b.hashCode() + (Long.hashCode(this.f2423a) * 31);
    }

    public final String toString() {
        return "State(deliveryRevision=" + this.f2423a + ", entries=" + this.f2424b + ")";
    }
}
