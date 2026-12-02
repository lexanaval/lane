package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vl5 {

    /* JADX INFO: renamed from: a */
    public final Boolean f37248a;

    /* JADX INFO: renamed from: b */
    public final Boolean f37249b;

    public vl5(Boolean bool, Boolean bool2) {
        this.f37248a = bool;
        this.f37249b = bool2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vl5)) {
            return false;
        }
        vl5 vl5Var = (vl5) obj;
        return z14.m12812k(this.f37248a, vl5Var.f37248a) && z14.m12812k(this.f37249b, vl5Var.f37249b);
    }

    public final int hashCode() {
        Boolean bool = this.f37248a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.f37249b;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        return "NewYearFlags(snowEnabled=" + this.f37248a + ", underTheTreeEnabled=" + this.f37249b + ")";
    }
}
