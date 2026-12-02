package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class za0 {

    /* JADX INFO: renamed from: a */
    public final t07 f43062a;

    /* JADX INFO: renamed from: b */
    public final long f43063b;

    public za0(long j, t07 t07Var) {
        this.f43062a = t07Var;
        this.f43063b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof za0)) {
            return false;
        }
        za0 za0Var = (za0) obj;
        return z14.m12812k(this.f43062a, za0Var.f43062a) && this.f43063b == za0Var.f43063b;
    }

    public final int hashCode() {
        t07 t07Var = this.f43062a;
        return Long.hashCode(this.f43063b) + ((t07Var == null ? 0 : t07Var.hashCode()) * 31);
    }

    public final String toString() {
        return "Selection(owner=" + this.f43062a + ", generation=" + this.f43063b + ")";
    }
}
