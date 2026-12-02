package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sh5 {

    /* JADX INFO: renamed from: a */
    public final long f32298a;

    /* JADX INFO: renamed from: b */
    public final long f32299b;

    public sh5(long j, long j2) {
        this.f32298a = j;
        this.f32299b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sh5)) {
            return false;
        }
        sh5 sh5Var = (sh5) obj;
        return this.f32298a == sh5Var.f32298a && this.f32299b == sh5Var.f32299b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f32299b) + (Long.hashCode(this.f32298a) * 31);
    }

    public final String toString() {
        return ml1.m7223k(this.f32299b, ")", tc5.m10176s(this.f32298a, "EchoPosition(generation=", ", elapsedMs="));
    }
}
