package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rz5 extends c06 {

    /* JADX INFO: renamed from: c */
    public final float f31350c;

    /* JADX INFO: renamed from: d */
    public final float f31351d;

    public rz5(float f, float f2) {
        super(1);
        this.f31350c = f;
        this.f31351d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rz5)) {
            return false;
        }
        rz5 rz5Var = (rz5) obj;
        return Float.compare(this.f31350c, rz5Var.f31350c) == 0 && Float.compare(this.f31351d, rz5Var.f31351d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f31351d) + (Float.hashCode(this.f31350c) * 31);
    }

    public final String toString() {
        return "ReflectiveQuadTo(x=" + this.f31350c + ", y=" + this.f31351d + ")";
    }
}
