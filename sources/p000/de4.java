package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class de4 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final n83 f5944i;

    public de4(n83 n83Var) {
        this.f5944i = n83Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        je4 je4Var = new je4();
        je4Var.f16110w = this.f5944i;
        return je4Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ((je4) nb5Var).f16110w = this.f5944i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof de4) {
            return this.f5944i == ((de4) obj).f5944i;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5944i.hashCode();
    }
}
