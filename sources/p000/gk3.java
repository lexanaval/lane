package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gk3 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final kx0 f11322i;

    public gk3(kx0 kx0Var) {
        this.f11322i = kx0Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        hk3 hk3Var = new hk3();
        hk3Var.f12950w = this.f11322i;
        return hk3Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ((hk3) nb5Var).f12950w = this.f11322i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        gk3 gk3Var = obj instanceof gk3 ? (gk3) obj : null;
        if (gk3Var == null) {
            return false;
        }
        return this.f11322i.equals(gk3Var.f11322i);
    }

    public final int hashCode() {
        return Float.hashCode(this.f11322i.f18681a);
    }
}
