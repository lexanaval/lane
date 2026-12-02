package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lx0 {

    /* JADX INFO: renamed from: a */
    public final float f20512a;

    public lx0(float f) {
        this.f20512a = f;
    }

    /* JADX INFO: renamed from: a */
    public final int m6999a(int i, int i2) {
        return Math.round((1.0f + this.f20512a) * ((i2 - i) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lx0) && Float.compare(this.f20512a, ((lx0) obj).f20512a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f20512a);
    }

    public final String toString() {
        return ov6.m8184l(this.f20512a, "Vertical(bias=", ")");
    }
}
