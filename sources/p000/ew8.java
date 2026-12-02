package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ew8 {

    /* JADX INFO: renamed from: c */
    public static final ew8 f8505c = new ew8(1.0f, 0.0f);

    /* JADX INFO: renamed from: a */
    public final float f8506a;

    /* JADX INFO: renamed from: b */
    public final float f8507b;

    public ew8(float f, float f2) {
        this.f8506a = f;
        this.f8507b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ew8)) {
            return false;
        }
        ew8 ew8Var = (ew8) obj;
        return this.f8506a == ew8Var.f8506a && this.f8507b == ew8Var.f8507b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8507b) + (Float.hashCode(this.f8506a) * 31);
    }

    public final String toString() {
        return "TextGeometricTransform(scaleX=" + this.f8506a + ", skewX=" + this.f8507b + ")";
    }
}
