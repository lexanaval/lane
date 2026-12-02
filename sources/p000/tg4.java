package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class tg4 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final xg4 f33919i;

    /* JADX INFO: renamed from: j */
    public final rg2 f33920j;

    /* JADX INFO: renamed from: k */
    public final bv5 f33921k;

    public tg4(xg4 xg4Var, rg2 rg2Var, bv5 bv5Var) {
        this.f33919i = xg4Var;
        this.f33920j = rg2Var;
        this.f33921k = bv5Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        wg4 wg4Var = new wg4();
        wg4Var.f38662w = this.f33919i;
        wg4Var.f38663x = this.f33920j;
        wg4Var.f38664y = this.f33921k;
        return wg4Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        wg4 wg4Var = (wg4) nb5Var;
        wg4Var.f38662w = this.f33919i;
        wg4Var.f38663x = this.f33920j;
        wg4Var.f38664y = this.f33921k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tg4)) {
            return false;
        }
        tg4 tg4Var = (tg4) obj;
        return z14.m12812k(this.f33919i, tg4Var.f33919i) && z14.m12812k(this.f33920j, tg4Var.f33920j) && this.f33921k == tg4Var.f33921k;
    }

    public final int hashCode() {
        return this.f33921k.hashCode() + ((((this.f33920j.hashCode() + (this.f33919i.hashCode() * 31)) * 31) + 1237) * 31);
    }
}
