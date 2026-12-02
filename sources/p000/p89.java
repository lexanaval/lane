package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class p89 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final vz8 f26953i;

    /* JADX INFO: renamed from: j */
    public final ee5 f26954j;

    /* JADX INFO: renamed from: k */
    public final sr7 f26955k;

    /* JADX INFO: renamed from: l */
    public final boolean f26956l;

    /* JADX INFO: renamed from: m */
    public final tr7 f26957m;

    /* JADX INFO: renamed from: n */
    public final w73 f26958n;

    public p89(vz8 vz8Var, ee5 ee5Var, sr7 sr7Var, boolean z, tr7 tr7Var, w73 w73Var) {
        this.f26953i = vz8Var;
        this.f26954j = ee5Var;
        this.f26955k = sr7Var;
        this.f26956l = z;
        this.f26957m = tr7Var;
        this.f26958n = w73Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        q89 q89Var = new q89(this.f26954j, this.f26955k, false, this.f26956l, null, this.f26957m, this.f26958n);
        q89Var.f28527U = this.f26953i;
        return q89Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        q89 q89Var = (q89) nb5Var;
        vz8 vz8Var = q89Var.f28527U;
        vz8 vz8Var2 = this.f26953i;
        if (vz8Var != vz8Var2) {
            q89Var.f28527U = vz8Var2;
            tt4.m10367B(q89Var);
        }
        q89Var.m11220D1(this.f26954j, this.f26955k, false, this.f26956l, null, this.f26957m, this.f26958n);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p89.class != obj.getClass()) {
            return false;
        }
        p89 p89Var = (p89) obj;
        return this.f26953i == p89Var.f26953i && z14.m12812k(this.f26954j, p89Var.f26954j) && z14.m12812k(this.f26955k, p89Var.f26955k) && this.f26956l == p89Var.f26956l && this.f26957m.equals(p89Var.f26957m) && this.f26958n == p89Var.f26958n;
    }

    public final int hashCode() {
        int iHashCode = this.f26953i.hashCode() * 31;
        ee5 ee5Var = this.f26954j;
        int iHashCode2 = (iHashCode + (ee5Var != null ? ee5Var.hashCode() : 0)) * 31;
        sr7 sr7Var = this.f26955k;
        return this.f26958n.hashCode() + tc5.m10160c(this.f26957m.f34579a, wv8.m11683b((((iHashCode2 + (sr7Var != null ? sr7Var.hashCode() : 0)) * 31) + 1237) * 31, 31, this.f26956l), 31);
    }
}
