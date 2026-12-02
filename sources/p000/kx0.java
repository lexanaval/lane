package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kx0 implements InterfaceC0610qf {

    /* JADX INFO: renamed from: a */
    public final float f18681a;

    public kx0(float f) {
        this.f18681a = f;
    }

    @Override // p000.InterfaceC0610qf
    /* JADX INFO: renamed from: a */
    public final int mo5325a(int i, int i2, ce4 ce4Var) {
        float f = (i2 - i) / 2.0f;
        ce4 ce4Var2 = ce4.f4130i;
        float f2 = this.f18681a;
        if (ce4Var != ce4Var2) {
            f2 *= -1.0f;
        }
        return Math.round((1.0f + f2) * f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kx0) && Float.compare(this.f18681a, ((kx0) obj).f18681a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f18681a);
    }

    public final String toString() {
        return ov6.m8184l(this.f18681a, "Horizontal(bias=", ")");
    }
}
