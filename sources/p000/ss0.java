package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ss0 {

    /* JADX INFO: renamed from: a */
    public final Object f32785a;

    /* JADX INFO: renamed from: b */
    public final long f32786b;

    public ss0(long j, Object obj) {
        this.f32785a = obj;
        this.f32786b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ss0)) {
            return false;
        }
        ss0 ss0Var = (ss0) obj;
        return z14.m12812k(this.f32785a, ss0Var.f32785a) && this.f32786b == ss0Var.f32786b;
    }

    public final int hashCode() {
        Object obj = this.f32785a;
        return Long.hashCode(this.f32786b) + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "MetadataEntry(value=" + this.f32785a + ", receivedAtMs=" + this.f32786b + ")";
    }
}
