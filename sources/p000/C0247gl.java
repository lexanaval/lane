package p000;

/* JADX INFO: renamed from: gl */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0247gl {

    /* JADX INFO: renamed from: a */
    public final float f11437a;

    /* JADX INFO: renamed from: b */
    public final float f11438b;

    public C0247gl(float f, float f2) {
        this.f11437a = f;
        this.f11438b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0247gl)) {
            return false;
        }
        C0247gl c0247gl = (C0247gl) obj;
        return Float.compare(this.f11437a, c0247gl.f11437a) == 0 && Float.compare(this.f11438b, c0247gl.f11438b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11438b) + (Float.hashCode(this.f11437a) * 31);
    }

    public final String toString() {
        return "FlingResult(distanceCoefficient=" + this.f11437a + ", velocityCoefficient=" + this.f11438b + ")";
    }
}
