package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e27 implements i27 {

    /* JADX INFO: renamed from: a */
    public final long f7053a;

    /* JADX INFO: renamed from: b */
    public final long f7054b;

    public e27(long j, long j2) {
        this.f7053a = j;
        this.f7054b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e27)) {
            return false;
        }
        e27 e27Var = (e27) obj;
        return this.f7053a == e27Var.f7053a && this.f7054b == e27Var.f7054b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f7054b) + (Long.hashCode(this.f7053a) * 31);
    }

    public final String toString() {
        return ml1.m7223k(this.f7054b, ")", tc5.m10176s(this.f7053a, "RetryPoll(generation=", ", pollGeneration="));
    }
}
