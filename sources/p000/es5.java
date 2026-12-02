package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class es5 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final y73 f8334i;

    public es5(y73 y73Var) {
        this.f8334i = y73Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        fs5 fs5Var = new fs5();
        fs5Var.f9918w = this.f8334i;
        fs5Var.f9919x = -9223372034707292160L;
        return fs5Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        fs5 fs5Var = (fs5) nb5Var;
        fs5Var.f9918w = this.f8334i;
        fs5Var.f9919x = -9223372034707292160L;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof es5) {
            return this.f8334i == ((es5) obj).f8334i;
        }
        return false;
    }

    public final int hashCode() {
        return this.f8334i.hashCode();
    }
}
