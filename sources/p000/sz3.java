package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class sz3 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final fm9 f33114i;

    public sz3(fm9 fm9Var) {
        this.f33114i = fm9Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new uz3(this.f33114i);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        uz3 uz3Var = (uz3) nb5Var;
        fm9 fm9Var = uz3Var.f36309y;
        fm9 fm9Var2 = this.f33114i;
        if (z14.m12812k(fm9Var2, fm9Var)) {
            return;
        }
        uz3Var.f36309y = fm9Var2;
        uz3Var.mo8582o1();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof sz3) {
            return z14.m12812k(((sz3) obj).f33114i, this.f33114i);
        }
        return false;
    }

    public final int hashCode() {
        return this.f33114i.hashCode();
    }
}
