package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zu1 {

    /* JADX INFO: renamed from: a */
    public long f43939a;

    /* JADX INFO: renamed from: b */
    public float f43940b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zu1)) {
            return false;
        }
        zu1 zu1Var = (zu1) obj;
        return this.f43939a == zu1Var.f43939a && Float.compare(this.f43940b, zu1Var.f43940b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f43940b) + (Long.hashCode(this.f43939a) * 31);
    }

    public final String toString() {
        return "DataPointAtTime(time=" + this.f43939a + ", dataPoint=" + this.f43940b + ")";
    }
}
