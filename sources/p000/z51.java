package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z51 {

    /* JADX INFO: renamed from: a */
    public final b0a f42917a;

    /* JADX INFO: renamed from: b */
    public final long f42918b;

    public /* synthetic */ z51(long j, int i) {
        this((b0a) null, (i & 2) != 0 ? 0L : j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z51)) {
            return false;
        }
        z51 z51Var = (z51) obj;
        return z14.m12812k(this.f42917a, z51Var.f42917a) && this.f42918b == z51Var.f42918b;
    }

    public final int hashCode() {
        b0a b0aVar = this.f42917a;
        return Long.hashCode(this.f42918b) + ((b0aVar == null ? 0 : b0aVar.hashCode()) * 31);
    }

    public final String toString() {
        return "Lifecycle(run=" + this.f42917a + ", revision=" + this.f42918b + ")";
    }

    public z51(b0a b0aVar, long j) {
        this.f42917a = b0aVar;
        this.f42918b = j;
    }
}
