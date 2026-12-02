package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c15 {

    /* JADX INFO: renamed from: a */
    public final long f3532a;

    /* JADX INFO: renamed from: b */
    public final mo1 f3533b;

    public c15(long j, mo1 mo1Var) {
        this.f3532a = j;
        this.f3533b = mo1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c15) {
            c15 c15Var = (c15) obj;
            return nq5.m7691c(this.f3532a, c15Var.f3532a) && this.f3533b == c15Var.f3533b;
        }
        return false;
    }

    public final int hashCode() {
        return this.f3533b.hashCode() + (Long.hashCode(this.f3532a) * 31);
    }

    public final String toString() {
        return "PointNRound(o=" + ((Object) nq5.m7697i(this.f3532a)) + ", r=" + this.f3533b + ')';
    }
}
