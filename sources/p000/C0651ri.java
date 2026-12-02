package p000;

/* JADX INFO: renamed from: ri */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0651ri {

    /* JADX INFO: renamed from: a */
    public final int f30514a;

    /* JADX INFO: renamed from: b */
    public final int f30515b;

    public C0651ri(int i, int i2) {
        this.f30514a = i;
        this.f30515b = i2;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m9284a() {
        return this.f30514a > 0 && this.f30515b > 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0651ri)) {
            return false;
        }
        C0651ri c0651ri = (C0651ri) obj;
        return this.f30514a == c0651ri.f30514a && this.f30515b == c0651ri.f30515b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f30515b) + (Integer.hashCode(this.f30514a) * 31);
    }

    public final String toString() {
        return tc5.m10169l("AndroidBadgeViewportSize(width=", this.f30514a, ", height=", this.f30515b, ")");
    }
}
