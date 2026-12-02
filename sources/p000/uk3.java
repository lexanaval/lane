package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class uk3 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final ee5 f35813i;

    public uk3(ee5 ee5Var) {
        this.f35813i = ee5Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        yk3 yk3Var = new yk3();
        yk3Var.f41987w = this.f35813i;
        return yk3Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        yk3 yk3Var = (yk3) nb5Var;
        ee5 ee5Var = yk3Var.f41987w;
        ee5 ee5Var2 = this.f35813i;
        if (z14.m12812k(ee5Var, ee5Var2)) {
            return;
        }
        yk3Var.m12661p1();
        yk3Var.f41987w = ee5Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uk3) && z14.m12812k(((uk3) obj).f35813i, this.f35813i);
    }

    public final int hashCode() {
        return this.f35813i.hashCode() * 31;
    }
}
