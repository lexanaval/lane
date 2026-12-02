package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j51 {

    /* JADX INFO: renamed from: a */
    public final n56 f15713a;

    /* JADX INFO: renamed from: b */
    public final long f15714b;

    public j51(n56 n56Var, long j) {
        this.f15713a = n56Var;
        this.f15714b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j51)) {
            return false;
        }
        j51 j51Var = (j51) obj;
        return this.f15713a.equals(j51Var.f15713a) && this.f15714b == j51Var.f15714b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f15714b) + (this.f15713a.hashCode() * 31);
    }

    public final String toString() {
        return "CachedPlaybackStream(stream=" + this.f15713a + ", ttlSeconds=" + this.f15714b + ")";
    }
}
