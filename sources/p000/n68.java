package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n68 implements ql2 {

    /* JADX INFO: renamed from: a */
    public final int f23368a;

    /* JADX INFO: renamed from: b */
    public final int f23369b;

    public n68(int i, int i2) {
        this.f23368a = i;
        this.f23369b = i2;
    }

    @Override // p000.ql2
    /* JADX INFO: renamed from: a */
    public final void mo105a(lm2 lm2Var) {
        int iM7752k = nv4.m7752k(this.f23368a, 0, lm2Var.f20044a.m12329c());
        int iM7752k2 = nv4.m7752k(this.f23369b, 0, lm2Var.f20044a.m12329c());
        if (iM7752k < iM7752k2) {
            lm2Var.m6899f(iM7752k, iM7752k2);
        } else {
            lm2Var.m6899f(iM7752k2, iM7752k);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n68)) {
            return false;
        }
        n68 n68Var = (n68) obj;
        return this.f23368a == n68Var.f23368a && this.f23369b == n68Var.f23369b;
    }

    public final int hashCode() {
        return (this.f23368a * 31) + this.f23369b;
    }

    public final String toString() {
        return tc5.m10169l("SetSelectionCommand(start=", this.f23368a, ", end=", this.f23369b, ")");
    }
}
