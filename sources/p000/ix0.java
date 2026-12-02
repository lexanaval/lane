package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ix0 implements InterfaceC0610qf {

    /* JADX INFO: renamed from: a */
    public final float f15327a;

    public ix0(float f) {
        this.f15327a = f;
    }

    @Override // p000.InterfaceC0610qf
    /* JADX INFO: renamed from: a */
    public final int mo5325a(int i, int i2, ce4 ce4Var) {
        return Math.round((1.0f + this.f15327a) * ((i2 - i) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ix0) && Float.compare(this.f15327a, ((ix0) obj).f15327a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f15327a);
    }

    public final String toString() {
        return ov6.m8184l(this.f15327a, "Horizontal(bias=", ")");
    }
}
