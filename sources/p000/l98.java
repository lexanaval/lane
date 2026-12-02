package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class l98 extends tb5 {

    /* JADX INFO: renamed from: i */
    public g98 f19428i;

    /* JADX INFO: renamed from: j */
    public k98 f19429j;

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        g98 g98Var = this.f19428i;
        k98 k98Var = this.f19429j;
        g98Var.getClass();
        k98Var.getClass();
        n98 n98Var = new n98();
        n98Var.f23461w = g98Var;
        n98Var.f23462x = k98Var;
        return n98Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        n98 n98Var = (n98) nb5Var;
        n98Var.getClass();
        g98 g98Var = this.f19428i;
        g98Var.getClass();
        n98Var.f23461w = g98Var;
        k98 k98Var = this.f19429j;
        k98Var.getClass();
        n98Var.f23462x = k98Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l98)) {
            return false;
        }
        l98 l98Var = (l98) obj;
        return z14.m12812k(this.f19428i, l98Var.f19428i) && z14.m12812k(this.f19429j, l98Var.f19429j);
    }

    public final int hashCode() {
        return this.f19429j.hashCode() + (this.f19428i.hashCode() * 31);
    }

    public final String toString() {
        return "ShimmerElement(area=" + this.f19428i + ", effect=" + this.f19429j + ')';
    }
}
