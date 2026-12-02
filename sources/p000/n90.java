package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n90 {

    /* JADX INFO: renamed from: a */
    public final long f23443a;

    /* JADX INFO: renamed from: b */
    public final long f23444b;

    public n90(long j, long j2) {
        this.f23443a = j;
        this.f23444b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n90)) {
            return false;
        }
        n90 n90Var = (n90) obj;
        return this.f23443a == n90Var.f23443a && this.f23444b == n90Var.f23444b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f23444b) + (Long.hashCode(this.f23443a) * 31);
    }

    public final String toString() {
        return ml1.m7223k(this.f23444b, ")", tc5.m10176s(this.f23443a, "AudioCacheUsage(bytes=", ", protectedBytes="));
    }
}
