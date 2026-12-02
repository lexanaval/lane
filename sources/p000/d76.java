package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d76 {

    /* JADX INFO: renamed from: a */
    public final Double f5635a;

    /* JADX INFO: renamed from: b */
    public final long f5636b;

    public d76(Double d, long j) {
        this.f5635a = d;
        this.f5636b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d76)) {
            return false;
        }
        d76 d76Var = (d76) obj;
        return z14.m12812k(this.f5635a, d76Var.f5635a) && this.f5636b == d76Var.f5636b;
    }

    public final int hashCode() {
        Double d = this.f5635a;
        return Long.hashCode(this.f5636b) + ((d == null ? 0 : d.hashCode()) * 31);
    }

    public final String toString() {
        return "EffectSeek(fraction=" + this.f5635a + ", previousPositionMs=" + this.f5636b + ")";
    }
}
