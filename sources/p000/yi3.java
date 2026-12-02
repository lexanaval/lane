package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yi3 {

    /* JADX INFO: renamed from: a */
    public final jh3 f41909a;

    /* JADX INFO: renamed from: b */
    public final String f41910b;

    static {
        ih3 ih3Var = jh3.Companion;
    }

    public yi3(jh3 jh3Var, String str) {
        jh3Var.getClass();
        str.getClass();
        this.f41909a = jh3Var;
        this.f41910b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yi3)) {
            return false;
        }
        yi3 yi3Var = (yi3) obj;
        return z14.m12812k(this.f41909a, yi3Var.f41909a) && z14.m12812k(this.f41910b, yi3Var.f41910b);
    }

    public final int hashCode() {
        return this.f41910b.hashCode() + (this.f41909a.hashCode() * 31);
    }

    public final String toString() {
        return "HomeSectionDelivery(section=" + this.f41909a + ", requestId=" + this.f41910b + ")";
    }
}
