package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sx6 {

    /* JADX INFO: renamed from: a */
    public final t07 f33064a;

    /* JADX INFO: renamed from: b */
    public final long f33065b;

    public sx6(long j, t07 t07Var) {
        this.f33064a = t07Var;
        this.f33065b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sx6)) {
            return false;
        }
        sx6 sx6Var = (sx6) obj;
        return this.f33064a.equals(sx6Var.f33064a) && this.f33065b == sx6Var.f33065b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f33065b) + (this.f33064a.hashCode() * 31);
    }

    public final String toString() {
        return "Target(owner=" + this.f33064a + ", generation=" + this.f33065b + ")";
    }
}
