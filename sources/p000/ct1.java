package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ct1 extends z14 {

    /* JADX INFO: renamed from: p */
    public final lx0 f5073p;

    public ct1(lx0 lx0Var) {
        this.f5073p = lx0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ct1) && z14.m12812k(this.f5073p, ((ct1) obj).f5073p);
    }

    @Override // p000.z14
    /* JADX INFO: renamed from: h */
    public final int mo582h(int i, int i2, ce4 ce4Var, l36 l36Var, int i3) {
        return this.f5073p.m6999a(i2, i);
    }

    public final int hashCode() {
        return this.f5073p.hashCode();
    }

    public final String toString() {
        return "VerticalCrossAxisAlignment(vertical=" + this.f5073p + ")";
    }
}
