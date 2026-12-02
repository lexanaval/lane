package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kf1 {

    /* JADX INFO: renamed from: a */
    public final float f17747a;

    /* JADX INFO: renamed from: b */
    public final float f17748b;

    public kf1(float f, float f2) {
        this.f17747a = f;
        this.f17748b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kf1)) {
            return false;
        }
        kf1 kf1Var = (kf1) obj;
        return Float.compare(this.f17747a, kf1Var.f17747a) == 0 && Float.compare(this.f17748b, kf1Var.f17748b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f17748b) + (Float.hashCode(this.f17747a) * 31);
    }

    public final String toString() {
        return "ReadingStop(start=" + this.f17747a + ", reading=" + this.f17748b + ")";
    }
}
