package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class pd2 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final y73 f27135i;

    public pd2(y73 y73Var) {
        this.f27135i = y73Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new t41(new u41(), this.f27135i);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        t41 t41Var = (t41) nb5Var;
        t41Var.f33334z = this.f27135i;
        t41Var.m10067n1();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pd2) {
            return this.f27135i == ((pd2) obj).f27135i;
        }
        return false;
    }

    public final int hashCode() {
        return this.f27135i.hashCode();
    }
}
