package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vp9 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final ik3 f37427i;

    public vp9(ik3 ik3Var) {
        this.f37427i = ik3Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        v98 v98Var = new v98();
        v98Var.f36800w = this.f37427i;
        return v98Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ((v98) nb5Var).f36800w = this.f37427i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        vp9 vp9Var = obj instanceof vp9 ? (vp9) obj : null;
        if (vp9Var == null) {
            return false;
        }
        return z14.m12812k(this.f37427i, vp9Var.f37427i);
    }

    public final int hashCode() {
        return this.f37427i.hashCode();
    }
}
