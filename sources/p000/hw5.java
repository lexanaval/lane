package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class hw5 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final iw5 f13414i;

    public hw5(iw5 iw5Var) {
        this.f13414i = iw5Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        jw5 jw5Var = new jw5();
        jw5Var.f16855w = this.f13414i;
        return jw5Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ((jw5) nb5Var).f16855w = this.f13414i;
    }

    public final boolean equals(Object obj) {
        hw5 hw5Var = obj instanceof hw5 ? (hw5) obj : null;
        if (hw5Var == null) {
            return false;
        }
        return z14.m12812k(this.f13414i, hw5Var.f13414i);
    }

    public final int hashCode() {
        return this.f13414i.hashCode();
    }
}
