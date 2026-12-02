package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class fe4 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final Object f9271i;

    public fe4(Object obj) {
        this.f9271i = obj;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        ge4 ge4Var = new ge4();
        ge4Var.f10965w = this.f9271i;
        return ge4Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ((ge4) nb5Var).f10965w = this.f9271i;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof fe4) && this.f9271i.equals(((fe4) obj).f9271i);
        }
        return true;
    }

    public final int hashCode() {
        return this.f9271i.hashCode();
    }

    public final String toString() {
        return "LayoutIdElement(layoutId=" + this.f9271i + ")";
    }
}
