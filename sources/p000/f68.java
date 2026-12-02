package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f68 implements ql2 {

    /* JADX INFO: renamed from: a */
    public final int f8909a;

    /* JADX INFO: renamed from: b */
    public final int f8910b;

    public f68(int i, int i2) {
        this.f8909a = i;
        this.f8910b = i2;
    }

    @Override // p000.ql2
    /* JADX INFO: renamed from: a */
    public final void mo105a(lm2 lm2Var) {
        boolean z = lm2Var.f20047d != -1;
        C0888xx c0888xx = lm2Var.f20044a;
        if (z) {
            lm2Var.f20047d = -1;
            lm2Var.f20048e = -1;
        }
        int iM7752k = nv4.m7752k(this.f8909a, 0, c0888xx.m12329c());
        int iM7752k2 = nv4.m7752k(this.f8910b, 0, c0888xx.m12329c());
        if (iM7752k != iM7752k2) {
            if (iM7752k < iM7752k2) {
                lm2Var.m6898e(iM7752k, iM7752k2);
            } else {
                lm2Var.m6898e(iM7752k2, iM7752k);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f68)) {
            return false;
        }
        f68 f68Var = (f68) obj;
        return this.f8909a == f68Var.f8909a && this.f8910b == f68Var.f8910b;
    }

    public final int hashCode() {
        return (this.f8909a * 31) + this.f8910b;
    }

    public final String toString() {
        return tc5.m10169l("SetComposingRegionCommand(start=", this.f8909a, ", end=", this.f8910b, ")");
    }
}
