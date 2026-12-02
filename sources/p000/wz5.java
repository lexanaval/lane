package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wz5 extends c06 {

    /* JADX INFO: renamed from: c */
    public final float f39476c;

    /* JADX INFO: renamed from: d */
    public final float f39477d;

    public wz5(float f, float f2) {
        super(3);
        this.f39476c = f;
        this.f39477d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wz5)) {
            return false;
        }
        wz5 wz5Var = (wz5) obj;
        return Float.compare(this.f39476c, wz5Var.f39476c) == 0 && Float.compare(this.f39477d, wz5Var.f39477d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f39477d) + (Float.hashCode(this.f39476c) * 31);
    }

    public final String toString() {
        return "RelativeMoveTo(dx=" + this.f39476c + ", dy=" + this.f39477d + ")";
    }
}
