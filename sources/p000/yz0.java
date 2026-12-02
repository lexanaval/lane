package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class yz0 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final C0955zq f42538i;

    public yz0(C0955zq c0955zq) {
        this.f42538i = c0955zq;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new a01(this.f42538i);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        a01 a01Var = (a01) nb5Var;
        C0955zq c0955zq = this.f42538i;
        a01Var.f3w = c0955zq;
        if (a01Var.f23514v) {
            c0955zq.mo37c(a01Var.f4x);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof yz0) {
            return this.f42538i == ((yz0) obj).f42538i;
        }
        return false;
    }

    public final int hashCode() {
        return this.f42538i.hashCode();
    }
}
