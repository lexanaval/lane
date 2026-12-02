package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t90 {

    /* JADX INFO: renamed from: a */
    public final t07 f33568a;

    /* JADX INFO: renamed from: b */
    public final long f33569b;

    public t90(long j, t07 t07Var) {
        t07Var.getClass();
        this.f33568a = t07Var;
        this.f33569b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t90)) {
            return false;
        }
        t90 t90Var = (t90) obj;
        return z14.m12812k(this.f33568a, t90Var.f33568a) && this.f33569b == t90Var.f33569b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f33569b) + (this.f33568a.hashCode() * 31);
    }

    public final String toString() {
        return "OpenPremiumBenefits(owner=" + this.f33568a + ", generation=" + this.f33569b + ")";
    }
}
