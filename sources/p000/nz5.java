package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nz5 extends c06 {

    /* JADX INFO: renamed from: c */
    public final float f24604c;

    /* JADX INFO: renamed from: d */
    public final float f24605d;

    public nz5(float f, float f2) {
        super(3);
        this.f24604c = f;
        this.f24605d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nz5)) {
            return false;
        }
        nz5 nz5Var = (nz5) obj;
        return Float.compare(this.f24604c, nz5Var.f24604c) == 0 && Float.compare(this.f24605d, nz5Var.f24605d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f24605d) + (Float.hashCode(this.f24604c) * 31);
    }

    public final String toString() {
        return "LineTo(x=" + this.f24604c + ", y=" + this.f24605d + ")";
    }
}
