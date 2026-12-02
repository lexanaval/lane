package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qg4 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final k99 f28786i;

    /* JADX INFO: renamed from: j */
    public final ev2 f28787j;

    /* JADX INFO: renamed from: k */
    public final k99 f28788k;

    public qg4(k99 k99Var, ev2 ev2Var, k99 k99Var2) {
        this.f28786i = k99Var;
        this.f28787j = ev2Var;
        this.f28788k = k99Var2;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        rg4 rg4Var = new rg4();
        rg4Var.f30450w = this.f28786i;
        rg4Var.f30451x = this.f28787j;
        rg4Var.f30452y = this.f28788k;
        return rg4Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        rg4 rg4Var = (rg4) nb5Var;
        rg4Var.f30450w = this.f28786i;
        rg4Var.f30451x = this.f28787j;
        rg4Var.f30452y = this.f28788k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qg4)) {
            return false;
        }
        qg4 qg4Var = (qg4) obj;
        return z14.m12812k(this.f28786i, qg4Var.f28786i) && z14.m12812k(this.f28787j, qg4Var.f28787j) && z14.m12812k(this.f28788k, qg4Var.f28788k);
    }

    public final int hashCode() {
        k99 k99Var = this.f28786i;
        int iHashCode = (k99Var == null ? 0 : k99Var.hashCode()) * 31;
        ev2 ev2Var = this.f28787j;
        int iHashCode2 = (iHashCode + (ev2Var == null ? 0 : ev2Var.hashCode())) * 31;
        k99 k99Var2 = this.f28788k;
        return iHashCode2 + (k99Var2 != null ? k99Var2.hashCode() : 0);
    }

    public final String toString() {
        return "LazyLayoutAnimateItemElement(fadeInSpec=" + this.f28786i + ", placementSpec=" + this.f28787j + ", fadeOutSpec=" + this.f28788k + ")";
    }
}
