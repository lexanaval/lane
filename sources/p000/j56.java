package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j56 {

    /* JADX INFO: renamed from: a */
    public final c56 f15735a;

    /* JADX INFO: renamed from: b */
    public final t46 f15736b;

    public j56(c56 c56Var, t46 t46Var) {
        this.f15735a = c56Var;
        this.f15736b = t46Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j56)) {
            return false;
        }
        j56 j56Var = (j56) obj;
        return z14.m12812k(this.f15736b, j56Var.f15736b) && z14.m12812k(this.f15735a, j56Var.f15735a);
    }

    public final int hashCode() {
        c56 c56Var = this.f15735a;
        int iHashCode = (c56Var != null ? c56Var.hashCode() : 0) * 31;
        t46 t46Var = this.f15736b;
        return iHashCode + (t46Var != null ? t46Var.hashCode() : 0);
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + this.f15735a + ", paragraphSyle=" + this.f15736b + ")";
    }
}
