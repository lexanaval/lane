package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oo2 {

    /* JADX INFO: renamed from: a */
    public final oq3 f25987a;

    /* JADX INFO: renamed from: b */
    public final boolean f25988b;

    /* JADX INFO: renamed from: c */
    public final cv1 f25989c;

    /* JADX INFO: renamed from: d */
    public final String f25990d;

    public oo2(oq3 oq3Var, boolean z, cv1 cv1Var, String str) {
        this.f25987a = oq3Var;
        this.f25988b = z;
        this.f25989c = cv1Var;
        this.f25990d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oo2)) {
            return false;
        }
        oo2 oo2Var = (oo2) obj;
        return z14.m12812k(this.f25987a, oo2Var.f25987a) && this.f25988b == oo2Var.f25988b && this.f25989c == oo2Var.f25989c && z14.m12812k(this.f25990d, oo2Var.f25990d);
    }

    public final int hashCode() {
        int iHashCode = (this.f25989c.hashCode() + wv8.m11683b(this.f25987a.hashCode() * 31, 31, this.f25988b)) * 31;
        String str = this.f25990d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ExecuteResult(image=" + this.f25987a + ", isSampled=" + this.f25988b + ", dataSource=" + this.f25989c + ", diskCacheKey=" + this.f25990d + ")";
    }
}
