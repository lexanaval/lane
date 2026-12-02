package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class hd2 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final y73 f12565i;

    public hd2(y73 y73Var) {
        this.f12565i = y73Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        gd2 gd2Var = new gd2();
        gd2Var.f10910w = this.f12565i;
        return gd2Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ((gd2) nb5Var).f10910w = this.f12565i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof hd2) {
            return this.f12565i == ((hd2) obj).f12565i;
        }
        return false;
    }

    public final int hashCode() {
        return this.f12565i.hashCode();
    }
}
