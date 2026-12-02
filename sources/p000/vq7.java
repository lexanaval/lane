package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vq7 extends s34 {

    /* JADX INFO: renamed from: m */
    public final t34 f37465m;

    public vq7(t34 t34Var) {
        this.f37465m = t34Var;
    }

    @Override // p000.s34
    /* JADX INFO: renamed from: m */
    public final boolean mo995m() {
        return false;
    }

    @Override // p000.s34
    /* JADX INFO: renamed from: n */
    public final void mo996n(Throwable th) {
        Object objM882W = m9571l().m882W();
        boolean z = objM882W instanceof of1;
        t34 t34Var = this.f37465m;
        if (z) {
            t34Var.mo913k(yy4.m12758l(((of1) objM882W).f25289a));
        } else {
            t34Var.mo913k(AbstractC0021ak.m330H(objM882W));
        }
    }
}
