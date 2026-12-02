package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j49 {

    /* JADX INFO: renamed from: a */
    public final f49 f15701a;

    /* JADX INFO: renamed from: b */
    public final long f15702b;

    public j49(f49 f49Var, long j) {
        this.f15701a = f49Var;
        this.f15702b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j49)) {
            return false;
        }
        j49 j49Var = (j49) obj;
        return z14.m12812k(this.f15701a, j49Var.f15701a) && this.f15702b == j49Var.f15702b;
    }

    public final int hashCode() {
        f49 f49Var = this.f15701a;
        return Long.hashCode(this.f15702b) + ((f49Var == null ? 0 : f49Var.hashCode()) * 31);
    }

    public final String toString() {
        return "Entry(lyrics=" + this.f15701a + ", fetchedAtSeconds=" + this.f15702b + ")";
    }
}
