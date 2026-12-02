package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rw2 {

    /* JADX INFO: renamed from: a */
    public final float f31237a;

    /* JADX INFO: renamed from: b */
    public final float f31238b;

    /* JADX INFO: renamed from: c */
    public final long f31239c;

    public rw2(long j, float f, float f2) {
        this.f31237a = f;
        this.f31238b = f2;
        this.f31239c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rw2)) {
            return false;
        }
        rw2 rw2Var = (rw2) obj;
        return Float.compare(this.f31237a, rw2Var.f31237a) == 0 && Float.compare(this.f31238b, rw2Var.f31238b) == 0 && this.f31239c == rw2Var.f31239c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f31239c) + ml1.m7213a(this.f31238b, Float.hashCode(this.f31237a) * 31, 31);
    }

    public final String toString() {
        return ml1.m7223k(this.f31239c, ")", ml1.m7227o("FlingInfo(initialVelocity=", this.f31237a, ", distance=", this.f31238b, ", duration="));
    }
}
