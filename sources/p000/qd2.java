package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class qd2 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final y73 f28644i;

    public qd2(y73 y73Var) {
        this.f28644i = y73Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        rd2 rd2Var = new rd2();
        rd2Var.f30309w = this.f28644i;
        return rd2Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ((rd2) nb5Var).f30309w = this.f28644i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qd2) {
            return this.f28644i == ((qd2) obj).f28644i;
        }
        return false;
    }

    public final int hashCode() {
        return this.f28644i.hashCode();
    }
}
