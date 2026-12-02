package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b66 {

    /* JADX INFO: renamed from: a */
    public final a66 f2176a;

    /* JADX INFO: renamed from: b */
    public final long f2177b;

    public b66(a66 a66Var, long j) {
        this.f2176a = a66Var;
        this.f2177b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b66)) {
            return false;
        }
        b66 b66Var = (b66) obj;
        return this.f2176a == b66Var.f2176a && this.f2177b == b66Var.f2177b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2177b) + (this.f2176a.hashCode() * 31);
    }

    public final String toString() {
        return "Observation(action=" + this.f2176a + ", position=" + this.f2177b + ")";
    }
}
