package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ic4 {

    /* JADX INFO: renamed from: a */
    public final jc4 f14282a;

    /* JADX INFO: renamed from: b */
    public final boolean f14283b;

    /* JADX INFO: renamed from: c */
    public final hc4 f14284c;

    /* JADX INFO: renamed from: d */
    public final long f14285d;

    public ic4(jc4 jc4Var, boolean z, hc4 hc4Var, long j) {
        this.f14282a = jc4Var;
        this.f14283b = z;
        this.f14284c = hc4Var;
        this.f14285d = j;
    }

    /* JADX INFO: renamed from: a */
    public static ic4 m4966a(ic4 ic4Var, jc4 jc4Var, hc4 hc4Var, long j, int i) {
        if ((i & 1) != 0) {
            jc4Var = ic4Var.f14282a;
        }
        jc4 jc4Var2 = jc4Var;
        boolean z = (i & 2) != 0 ? ic4Var.f14283b : true;
        if ((i & 4) != 0) {
            hc4Var = ic4Var.f14284c;
        }
        hc4 hc4Var2 = hc4Var;
        if ((i & 8) != 0) {
            j = ic4Var.f14285d;
        }
        return new ic4(jc4Var2, z, hc4Var2, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ic4)) {
            return false;
        }
        ic4 ic4Var = (ic4) obj;
        return z14.m12812k(this.f14282a, ic4Var.f14282a) && this.f14283b == ic4Var.f14283b && z14.m12812k(this.f14284c, ic4Var.f14284c) && this.f14285d == ic4Var.f14285d;
    }

    public final int hashCode() {
        jc4 jc4Var = this.f14282a;
        int iM11683b = wv8.m11683b((jc4Var == null ? 0 : jc4Var.hashCode()) * 31, 31, this.f14283b);
        hc4 hc4Var = this.f14284c;
        return Long.hashCode(this.f14285d) + ((iM11683b + (hc4Var != null ? hc4Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "LaneLinkDelivery(pending=" + this.f14282a + ", received=" + this.f14283b + ", lastSystemLink=" + this.f14284c + ", lastSystemTime=" + this.f14285d + ")";
    }
}
