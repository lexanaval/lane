package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class rl1 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final y73 f30691i;

    public rl1(y73 y73Var) {
        this.f30691i = y73Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        sl1 sl1Var = new sl1();
        sl1Var.f32508y = this.f30691i;
        return sl1Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        sl1 sl1Var = (sl1) nb5Var;
        y73 y73Var = sl1Var.f32508y;
        y73 y73Var2 = this.f30691i;
        if (y73Var2 != y73Var) {
            sl1Var.f32508y = y73Var2;
            sl1Var.mo8582o1();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rl1) && ((rl1) obj).f30691i == this.f30691i;
    }

    public final int hashCode() {
        return this.f30691i.hashCode();
    }
}
