package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class ei4 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final y64 f7749i;

    /* JADX INFO: renamed from: j */
    public final bi4 f7750j;

    /* JADX INFO: renamed from: k */
    public final bv5 f7751k;

    /* JADX INFO: renamed from: l */
    public final boolean f7752l;

    public ei4(y64 y64Var, bi4 bi4Var, bv5 bv5Var, boolean z) {
        this.f7749i = y64Var;
        this.f7750j = bi4Var;
        this.f7751k = bv5Var;
        this.f7752l = z;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new ii4(this.f7749i, this.f7750j, this.f7751k, this.f7752l);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ii4 ii4Var = (ii4) nb5Var;
        ii4Var.f14631w = this.f7749i;
        ii4Var.f14632x = this.f7750j;
        bv5 bv5Var = ii4Var.f14633y;
        bv5 bv5Var2 = this.f7751k;
        if (bv5Var != bv5Var2) {
            ii4Var.f14633y = bv5Var2;
            tt4.m10367B(ii4Var);
        }
        boolean z = ii4Var.f14634z;
        boolean z2 = this.f7752l;
        if (z == z2) {
            return;
        }
        ii4Var.f14634z = z2;
        ii4Var.m5106n1();
        tt4.m10367B(ii4Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ei4)) {
            return false;
        }
        ei4 ei4Var = (ei4) obj;
        return this.f7749i == ei4Var.f7749i && z14.m12812k(this.f7750j, ei4Var.f7750j) && this.f7751k == ei4Var.f7751k && this.f7752l == ei4Var.f7752l;
    }

    public final int hashCode() {
        return ((Boolean.hashCode(this.f7752l) + ((this.f7751k.hashCode() + ((this.f7750j.hashCode() + (this.f7749i.hashCode() * 31)) * 31)) * 31)) * 31) + 1237;
    }
}
