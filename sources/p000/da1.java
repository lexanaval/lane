package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class da1 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final ee5 f5754i;

    /* JADX INFO: renamed from: j */
    public final nx3 f5755j;

    /* JADX INFO: renamed from: k */
    public final boolean f5756k;

    /* JADX INFO: renamed from: l */
    public final boolean f5757l;

    /* JADX INFO: renamed from: m */
    public final String f5758m;

    /* JADX INFO: renamed from: n */
    public final tr7 f5759n;

    /* JADX INFO: renamed from: o */
    public final w73 f5760o;

    public da1(ee5 ee5Var, nx3 nx3Var, boolean z, boolean z2, String str, tr7 tr7Var, w73 w73Var) {
        this.f5754i = ee5Var;
        this.f5755j = nx3Var;
        this.f5756k = z;
        this.f5757l = z2;
        this.f5758m = str;
        this.f5759n = tr7Var;
        this.f5760o = w73Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new ga1(this.f5754i, this.f5755j, this.f5756k, this.f5757l, this.f5758m, this.f5759n, this.f5760o);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ((ga1) nb5Var).m11220D1(this.f5754i, this.f5755j, this.f5756k, this.f5757l, this.f5758m, this.f5759n, this.f5760o);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || da1.class != obj.getClass()) {
            return false;
        }
        da1 da1Var = (da1) obj;
        return z14.m12812k(this.f5754i, da1Var.f5754i) && z14.m12812k(this.f5755j, da1Var.f5755j) && this.f5756k == da1Var.f5756k && this.f5757l == da1Var.f5757l && z14.m12812k(this.f5758m, da1Var.f5758m) && z14.m12812k(this.f5759n, da1Var.f5759n) && this.f5760o == da1Var.f5760o;
    }

    public final int hashCode() {
        ee5 ee5Var = this.f5754i;
        int iHashCode = (ee5Var != null ? ee5Var.hashCode() : 0) * 31;
        nx3 nx3Var = this.f5755j;
        int iM11683b = wv8.m11683b(wv8.m11683b((iHashCode + (nx3Var != null ? nx3Var.hashCode() : 0)) * 31, 31, this.f5756k), 31, this.f5757l);
        String str = this.f5758m;
        int iHashCode2 = (iM11683b + (str != null ? str.hashCode() : 0)) * 31;
        tr7 tr7Var = this.f5759n;
        return this.f5760o.hashCode() + ((iHashCode2 + (tr7Var != null ? Integer.hashCode(tr7Var.f34579a) : 0)) * 31);
    }
}
