package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class nf3 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final lx8 f23749i;

    /* JADX INFO: renamed from: j */
    public final byte f23750j;

    /* JADX INFO: renamed from: k */
    public final int f23751k;

    /* JADX WARN: Multi-variable type inference failed */
    public nf3(lx8 lx8Var, int i, int i2) {
        this.f23749i = lx8Var;
        this.f23750j = i;
        this.f23751k = i2;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        pf3 pf3Var = new pf3();
        pf3Var.f27223w = this.f23749i;
        pf3Var.f27224x = this.f23750j;
        pf3Var.f27225y = this.f23751k;
        pf3Var.f27219A = -1;
        pf3Var.f27220B = -1;
        return pf3Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        pf3 pf3Var = (pf3) nb5Var;
        lx8 lx8Var = pf3Var.f27223w;
        lx8 lx8Var2 = this.f23749i;
        boolean zM12812k = z14.m12812k(lx8Var, lx8Var2);
        byte b = this.f23750j;
        int i = this.f23751k;
        if (zM12812k && pf3Var.f27224x == b && pf3Var.f27225y == i) {
            return;
        }
        pf3Var.f27223w = lx8Var2;
        pf3Var.f27224x = b;
        pf3Var.f27225y = i;
        pf3Var.f27221C = tt4.m10371F(lx8Var2, C0823w5.m11355R(pf3Var).f33822H);
        pf3Var.f27226z = true;
        yb4.m12594x(pf3Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nf3)) {
            return false;
        }
        nf3 nf3Var = (nf3) obj;
        return z14.m12812k(this.f23749i, nf3Var.f23749i) && this.f23750j == nf3Var.f23750j && this.f23751k == nf3Var.f23751k;
    }

    public final int hashCode() {
        return (((this.f23749i.hashCode() * 31) + this.f23750j) * 31) + this.f23751k;
    }
}
