package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bt1 extends z14 {

    /* JADX INFO: renamed from: p */
    public final kx0 f3224p;

    public bt1(kx0 kx0Var) {
        this.f3224p = kx0Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof bt1) && z14.m12812k(this.f3224p, ((bt1) obj).f3224p);
        }
        return true;
    }

    @Override // p000.z14
    /* JADX INFO: renamed from: h */
    public final int mo582h(int i, int i2, ce4 ce4Var, l36 l36Var, int i3) {
        return this.f3224p.mo5325a(i2, i, ce4Var);
    }

    public final int hashCode() {
        return Float.hashCode(this.f3224p.f18681a);
    }

    public final String toString() {
        return "HorizontalCrossAxisAlignment(horizontal=" + this.f3224p + ")";
    }
}
