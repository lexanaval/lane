package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k39 {

    /* JADX INFO: renamed from: a */
    public final t07 f17238a;

    /* JADX INFO: renamed from: b */
    public final long f17239b;

    public k39(long j, t07 t07Var) {
        this.f17238a = t07Var;
        this.f17239b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k39)) {
            return false;
        }
        k39 k39Var = (k39) obj;
        return z14.m12812k(this.f17238a, k39Var.f17238a) && this.f17239b == k39Var.f17239b;
    }

    public final int hashCode() {
        t07 t07Var = this.f17238a;
        return Long.hashCode(this.f17239b) + ((t07Var == null ? 0 : t07Var.hashCode()) * 31);
    }

    public final String toString() {
        return "Session(identity=" + this.f17238a + ", revision=" + this.f17239b + ")";
    }
}
