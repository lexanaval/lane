package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class n89 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final xh4 f23436i;

    public n89(xh4 xh4Var) {
        this.f23436i = xh4Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        o89 o89Var = new o89();
        o89Var.f25001w = this.f23436i;
        return o89Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ((o89) nb5Var).f25001w = this.f23436i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n89) && z14.m12812k(this.f23436i, ((n89) obj).f23436i);
    }

    public final int hashCode() {
        return this.f23436i.hashCode();
    }

    public final String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.f23436i + ")";
    }
}
