package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class ay0 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final y73 f1826i;

    public ay0(y73 y73Var) {
        this.f1826i = y73Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new by0(this.f1826i);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        by0 by0Var = (by0) nb5Var;
        y73 y73Var = this.f1826i;
        by0Var.f3426w = y73Var;
        yb4.m12569C(by0Var, y73Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ay0) {
            return this.f1826i == ((ay0) obj).f1826i;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1826i.hashCode();
    }
}
