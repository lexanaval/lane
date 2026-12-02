package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class lx3 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final ee5 f20521i;

    /* JADX INFO: renamed from: j */
    public final nx3 f20522j;

    public lx3(ee5 ee5Var, nx3 nx3Var) {
        this.f20521i = ee5Var;
        this.f20522j = nx3Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        j32 j32VarMo3919a = this.f20522j.mo3919a(this.f20521i);
        mx3 mx3Var = new mx3();
        mx3Var.f22939y = j32VarMo3919a;
        mx3Var.m5993n1(j32VarMo3919a);
        return mx3Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        mx3 mx3Var = (mx3) nb5Var;
        j32 j32VarMo3919a = this.f20522j.mo3919a(this.f20521i);
        mx3Var.m5994o1(mx3Var.f22939y);
        mx3Var.f22939y = j32VarMo3919a;
        mx3Var.m5993n1(j32VarMo3919a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lx3)) {
            return false;
        }
        lx3 lx3Var = (lx3) obj;
        return z14.m12812k(this.f20521i, lx3Var.f20521i) && z14.m12812k(this.f20522j, lx3Var.f20522j);
    }

    public final int hashCode() {
        return this.f20522j.hashCode() + (this.f20521i.hashCode() * 31);
    }
}
