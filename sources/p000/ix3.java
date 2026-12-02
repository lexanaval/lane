package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ix3 {

    /* JADX INFO: renamed from: a */
    public final int f15337a;

    /* JADX INFO: renamed from: b */
    public final Object f15338b;

    public ix3(int i, Object obj) {
        this.f15337a = i;
        this.f15338b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ix3)) {
            return false;
        }
        ix3 ix3Var = (ix3) obj;
        return this.f15337a == ix3Var.f15337a && z14.m12812k(this.f15338b, ix3Var.f15338b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f15337a) * 31;
        Object obj = this.f15338b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.f15337a + ", value=" + this.f15338b + ')';
    }
}
