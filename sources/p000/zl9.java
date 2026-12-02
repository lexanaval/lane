package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zl9 {

    /* JADX INFO: renamed from: a */
    public final float f43574a;

    /* JADX INFO: renamed from: b */
    public final float f43575b;

    public zl9(float f, float f2) {
        this.f43574a = f;
        this.f43575b = f2;
    }

    /* JADX INFO: renamed from: a */
    public final float[] m13048a() {
        float f = this.f43574a;
        float f2 = this.f43575b;
        return new float[]{f / f2, 1.0f, ((1.0f - f) - f2) / f2};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zl9)) {
            return false;
        }
        zl9 zl9Var = (zl9) obj;
        return Float.compare(this.f43574a, zl9Var.f43574a) == 0 && Float.compare(this.f43575b, zl9Var.f43575b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f43575b) + (Float.hashCode(this.f43574a) * 31);
    }

    public final String toString() {
        return "WhitePoint(x=" + this.f43574a + ", y=" + this.f43575b + ")";
    }
}
