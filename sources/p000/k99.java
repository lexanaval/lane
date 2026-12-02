package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k99 implements se2 {

    /* JADX INFO: renamed from: a */
    public final int f17516a;

    /* JADX INFO: renamed from: b */
    public final int f17517b;

    /* JADX INFO: renamed from: c */
    public final ze2 f17518c;

    public k99(int i, int i2, ze2 ze2Var) {
        this.f17516a = i;
        this.f17517b = i2;
        this.f17518c = ze2Var;
    }

    @Override // p000.InterfaceC0181et
    /* JADX INFO: renamed from: a */
    public final li9 mo704a(l99 l99Var) {
        return new op3(this.f17516a, this.f17517b, this.f17518c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k99) {
            k99 k99Var = (k99) obj;
            if (k99Var.f17516a == this.f17516a && k99Var.f17517b == this.f17517b && z14.m12812k(k99Var.f17518c, this.f17518c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f17518c.hashCode() + (this.f17516a * 31)) * 31) + this.f17517b;
    }

    @Override // p000.se2, p000.InterfaceC0181et
    /* JADX INFO: renamed from: a */
    public final ni9 mo704a(l99 l99Var) {
        return new op3(this.f17516a, this.f17517b, this.f17518c);
    }
}
