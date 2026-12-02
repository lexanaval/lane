package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class ky7 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final uy7 f18838i;

    /* JADX INFO: renamed from: j */
    public final bv5 f18839j;

    /* JADX INFO: renamed from: k */
    public final boolean f18840k;

    /* JADX INFO: renamed from: l */
    public final qw2 f18841l;

    /* JADX INFO: renamed from: m */
    public final ee5 f18842m;

    /* JADX INFO: renamed from: n */
    public final k01 f18843n;

    /* JADX INFO: renamed from: o */
    public final boolean f18844o;

    /* JADX INFO: renamed from: p */
    public final C0098cl f18845p;

    public ky7(C0098cl c0098cl, k01 k01Var, qw2 qw2Var, ee5 ee5Var, bv5 bv5Var, uy7 uy7Var, boolean z, boolean z2) {
        this.f18838i = uy7Var;
        this.f18839j = bv5Var;
        this.f18840k = z;
        this.f18841l = qw2Var;
        this.f18842m = ee5Var;
        this.f18843n = k01Var;
        this.f18844o = z2;
        this.f18845p = c0098cl;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        ly7 ly7Var = new ly7();
        ly7Var.f20582y = this.f18838i;
        ly7Var.f20583z = this.f18839j;
        ly7Var.f20571A = this.f18840k;
        ly7Var.f20572B = this.f18841l;
        ly7Var.f20573C = this.f18842m;
        ly7Var.f20574D = this.f18843n;
        ly7Var.f20575E = this.f18844o;
        ly7Var.f20576F = this.f18845p;
        return ly7Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ee5 ee5Var = this.f18842m;
        ((ly7) nb5Var).m7025s1(this.f18845p, this.f18843n, this.f18841l, ee5Var, this.f18839j, this.f18838i, this.f18844o, this.f18840k);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ky7.class != obj.getClass()) {
            return false;
        }
        ky7 ky7Var = (ky7) obj;
        return this.f18838i.equals(ky7Var.f18838i) && this.f18839j == ky7Var.f18839j && this.f18840k == ky7Var.f18840k && z14.m12812k(this.f18841l, ky7Var.f18841l) && z14.m12812k(this.f18842m, ky7Var.f18842m) && z14.m12812k(this.f18843n, ky7Var.f18843n) && this.f18844o == ky7Var.f18844o && z14.m12812k(this.f18845p, ky7Var.f18845p);
    }

    public final int hashCode() {
        int iHashCode = (((Boolean.hashCode(this.f18840k) + ((this.f18839j.hashCode() + (this.f18838i.hashCode() * 31)) * 31)) * 31) + 1237) * 31;
        qw2 qw2Var = this.f18841l;
        int iHashCode2 = (iHashCode + (qw2Var != null ? qw2Var.hashCode() : 0)) * 31;
        ee5 ee5Var = this.f18842m;
        int iHashCode3 = (iHashCode2 + (ee5Var != null ? ee5Var.hashCode() : 0)) * 31;
        k01 k01Var = this.f18843n;
        int iM11683b = wv8.m11683b((iHashCode3 + (k01Var != null ? k01Var.hashCode() : 0)) * 31, 31, this.f18844o);
        C0098cl c0098cl = this.f18845p;
        return iM11683b + (c0098cl != null ? c0098cl.hashCode() : 0);
    }
}
