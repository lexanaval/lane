package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class ks8 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final f09 f18546i;

    /* JADX INFO: renamed from: j */
    public final C0434lo f18547j;

    /* JADX INFO: renamed from: k */
    public final tu8 f18548k;

    /* JADX INFO: renamed from: l */
    public final do1 f18549l;

    public ks8(f09 f09Var, C0434lo c0434lo, tu8 tu8Var, do1 do1Var) {
        this.f18546i = f09Var;
        this.f18547j = c0434lo;
        this.f18548k = tu8Var;
        this.f18549l = do1Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new ls8(this.f18546i, this.f18547j, this.f18548k, this.f18549l);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ls8 ls8Var = (ls8) nb5Var;
        ls8Var.f20344y.f8673a = null;
        f09 f09Var = this.f18546i;
        ls8Var.f20344y = f09Var;
        f09Var.f8673a = ls8Var;
        f09Var.f8674b = ls8Var.f23514v ? e09.f6996k : e09.f6995j;
        ls8Var.f20345z = this.f18547j;
        ls8Var.f20339A = this.f18548k;
        ls8Var.f20340B = this.f18549l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ks8)) {
            return false;
        }
        ks8 ks8Var = (ks8) obj;
        return this.f18546i == ks8Var.f18546i && this.f18547j == ks8Var.f18547j && this.f18548k == ks8Var.f18548k && this.f18549l == ks8Var.f18549l;
    }

    public final int hashCode() {
        return this.f18549l.hashCode() + ((this.f18548k.hashCode() + ((this.f18547j.hashCode() + (this.f18546i.hashCode() * 31)) * 31)) * 31);
    }
}
