package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class my7 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final uy7 f23006i;

    /* JADX INFO: renamed from: j */
    public final bv5 f23007j;

    /* JADX INFO: renamed from: k */
    public final boolean f23008k;

    /* JADX INFO: renamed from: l */
    public final boolean f23009l;

    /* JADX INFO: renamed from: m */
    public final ee5 f23010m;

    public my7(uy7 uy7Var, bv5 bv5Var, boolean z, boolean z2, ee5 ee5Var) {
        this.f23006i = uy7Var;
        this.f23007j = bv5Var;
        this.f23008k = z;
        this.f23009l = z2;
        this.f23010m = ee5Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new ty7(null, null, null, this.f23010m, this.f23007j, this.f23006i, this.f23008k, this.f23009l);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ((ty7) nb5Var).m10584I1(null, null, null, this.f23010m, this.f23007j, this.f23006i, this.f23008k, this.f23009l);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof my7)) {
            return false;
        }
        my7 my7Var = (my7) obj;
        return z14.m12812k(this.f23006i, my7Var.f23006i) && this.f23007j == my7Var.f23007j && this.f23008k == my7Var.f23008k && this.f23009l == my7Var.f23009l && z14.m12812k(this.f23010m, my7Var.f23010m);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(wv8.m11683b((this.f23007j.hashCode() + (this.f23006i.hashCode() * 31)) * 961, 31, this.f23008k), 961, this.f23009l);
        ee5 ee5Var = this.f23010m;
        return (iM11683b + (ee5Var != null ? ee5Var.hashCode() : 0)) * 31;
    }
}
