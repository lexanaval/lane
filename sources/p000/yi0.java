package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yi0 {

    /* JADX INFO: renamed from: a */
    public final int f41897a;

    /* JADX INFO: renamed from: b */
    public final double f41898b;

    public yi0(int i, double d) {
        this.f41897a = i;
        this.f41898b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yi0)) {
            return false;
        }
        yi0 yi0Var = (yi0) obj;
        return this.f41897a == yi0Var.f41897a && Double.compare(this.f41898b, yi0Var.f41898b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f41898b) + (Integer.hashCode(this.f41897a) * 31);
    }

    public final String toString() {
        return "BadgeAnimationClip(index=" + this.f41897a + ", durationSeconds=" + this.f41898b + ")";
    }
}
