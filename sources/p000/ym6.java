package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ym6 {

    /* JADX INFO: renamed from: a */
    public final Object f42065a;

    /* JADX INFO: renamed from: b */
    public final long f42066b;

    public ym6(long j, Object obj) {
        this.f42065a = obj;
        this.f42066b = j;
    }

    /* JADX INFO: renamed from: a */
    public static ym6 m12674a(ym6 ym6Var, Object obj) {
        long j = ym6Var.f42066b;
        ym6Var.getClass();
        return new ym6(j, obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ym6)) {
            return false;
        }
        ym6 ym6Var = (ym6) obj;
        return z14.m12812k(this.f42065a, ym6Var.f42065a) && this.f42066b == ym6Var.f42066b;
    }

    public final int hashCode() {
        Object obj = this.f42065a;
        return Long.hashCode(this.f42066b) + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "CacheEntry(value=" + this.f42065a + ", fetchedAtSeconds=" + this.f42066b + ")";
    }
}
