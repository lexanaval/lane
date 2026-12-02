package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class nz0 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final mx0 f24586i;

    /* JADX INFO: renamed from: j */
    public final boolean f24587j;

    public nz0(mx0 mx0Var, boolean z) {
        this.f24586i = mx0Var;
        this.f24587j = z;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        oz0 oz0Var = new oz0();
        oz0Var.f26499w = this.f24586i;
        oz0Var.f26500x = this.f24587j;
        return oz0Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        oz0 oz0Var = (oz0) nb5Var;
        oz0Var.f26499w = this.f24586i;
        oz0Var.f26500x = this.f24587j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        nz0 nz0Var = obj instanceof nz0 ? (nz0) obj : null;
        return nz0Var != null && this.f24586i.equals(nz0Var.f24586i) && this.f24587j == nz0Var.f24587j;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f24587j) + (this.f24586i.hashCode() * 31);
    }
}
