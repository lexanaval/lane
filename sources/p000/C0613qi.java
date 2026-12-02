package p000;

/* JADX INFO: renamed from: qi */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0613qi {

    /* JADX INFO: renamed from: a */
    public final C0651ri f28841a;

    /* JADX INFO: renamed from: b */
    public final double f28842b;

    public C0613qi(C0651ri c0651ri, double d) {
        this.f28841a = c0651ri;
        this.f28842b = d;
    }

    /* JADX INFO: renamed from: a */
    public static C0613qi m8718a(C0613qi c0613qi, C0651ri c0651ri, double d, int i) {
        if ((i & 1) != 0) {
            c0651ri = c0613qi.f28841a;
        }
        if ((i & 2) != 0) {
            d = c0613qi.f28842b;
        }
        return new C0613qi(c0651ri, d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0613qi)) {
            return false;
        }
        C0613qi c0613qi = (C0613qi) obj;
        return this.f28841a.equals(c0613qi.f28841a) && Double.compare(this.f28842b, c0613qi.f28842b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f28842b) + (this.f28841a.hashCode() * 31);
    }

    public final String toString() {
        return "AndroidBadgeViewportFrame(displaySize=" + this.f28841a + ", fullscreenProgress=" + this.f28842b + ")";
    }
}
