package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class zq5 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final y73 f43764i;

    /* JADX INFO: renamed from: j */
    public final boolean f43765j;

    public zq5(y73 y73Var, boolean z) {
        this.f43764i = y73Var;
        this.f43765j = z;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        ar5 ar5Var = new ar5();
        ar5Var.f1535w = this.f43764i;
        ar5Var.f1536x = this.f43765j;
        return ar5Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ar5 ar5Var = (ar5) nb5Var;
        y73 y73Var = ar5Var.f1535w;
        y73 y73Var2 = this.f43764i;
        boolean z = this.f43765j;
        if (y73Var != y73Var2 || ar5Var.f1536x != z) {
            C0823w5.m11355R(ar5Var).m10225X(false);
        }
        ar5Var.f1535w = y73Var2;
        ar5Var.f1536x = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        zq5 zq5Var = obj instanceof zq5 ? (zq5) obj : null;
        return zq5Var != null && this.f43764i == zq5Var.f43764i && this.f43765j == zq5Var.f43765j;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f43765j) + (this.f43764i.hashCode() * 31);
    }

    public final String toString() {
        return "OffsetPxModifier(offset=" + this.f43764i + ", rtlAware=" + this.f43765j + ")";
    }
}
