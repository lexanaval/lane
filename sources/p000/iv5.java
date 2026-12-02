package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class iv5 extends cr4 {

    /* JADX INFO: renamed from: b */
    public final uj7 f15269b;

    public iv5(uj7 uj7Var) {
        this.f15269b = uj7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof iv5) {
            return this.f15269b.equals(((iv5) obj).f15269b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f15269b.hashCode();
    }

    @Override // p000.cr4
    /* JADX INFO: renamed from: n */
    public final uj7 mo2090n() {
        return this.f15269b;
    }
}
