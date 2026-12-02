package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a27 implements i27 {

    /* JADX INFO: renamed from: a */
    public final long f82a;

    public a27(long j) {
        this.f82a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a27) && this.f82a == ((a27) obj).f82a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f82a);
    }

    public final String toString() {
        return ml1.m7222j(this.f82a, "LeaseExpired(generation=", ")");
    }
}
