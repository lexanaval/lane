package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vz5 extends c06 {

    /* JADX INFO: renamed from: c */
    public final float f37848c;

    /* JADX INFO: renamed from: d */
    public final float f37849d;

    public vz5(float f, float f2) {
        super(3);
        this.f37848c = f;
        this.f37849d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vz5)) {
            return false;
        }
        vz5 vz5Var = (vz5) obj;
        return Float.compare(this.f37848c, vz5Var.f37848c) == 0 && Float.compare(this.f37849d, vz5Var.f37849d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f37849d) + (Float.hashCode(this.f37848c) * 31);
    }

    public final String toString() {
        return "RelativeLineTo(dx=" + this.f37848c + ", dy=" + this.f37849d + ")";
    }
}
