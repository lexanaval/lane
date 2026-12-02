package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l91 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final op0 f19412i;

    public l91(op0 op0Var) {
        this.f19412i = op0Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        k91 k91Var = new k91();
        k91Var.f17449w = this.f19412i;
        return k91Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        k91 k91Var = (k91) nb5Var;
        k91Var.f17449w = this.f19412i;
        tt4.m10367B(k91Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l91) {
            return this.f19412i == ((l91) obj).f19412i;
        }
        return false;
    }

    public final int hashCode() {
        return this.f19412i.hashCode();
    }
}
