package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rx5 {

    /* JADX INFO: renamed from: a */
    public final int f31281a;

    /* JADX INFO: renamed from: b */
    public final int f31282b;

    /* JADX INFO: renamed from: c */
    public final float[] f31283c;

    public rx5(int i, int i2) {
        this.f31281a = i;
        this.f31282b = i2;
        float[] fArr = new float[3];
        mr9.m7306n((i >> 16) & 255, (i >> 8) & 255, i & 255, fArr);
        this.f31283c = fArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rx5)) {
            return false;
        }
        rx5 rx5Var = (rx5) obj;
        return this.f31281a == rx5Var.f31281a && this.f31282b == rx5Var.f31282b;
    }

    public final int hashCode() {
        return (this.f31281a * 31) + this.f31282b;
    }

    public final String toString() {
        return tc5.m10169l("Swatch(rgb=", this.f31281a, ", population=", this.f31282b, ")");
    }
}
