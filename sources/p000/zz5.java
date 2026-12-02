package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zz5 extends c06 {

    /* JADX INFO: renamed from: c */
    public final float f44137c;

    /* JADX INFO: renamed from: d */
    public final float f44138d;

    public zz5(float f, float f2) {
        super(1);
        this.f44137c = f;
        this.f44138d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zz5)) {
            return false;
        }
        zz5 zz5Var = (zz5) obj;
        return Float.compare(this.f44137c, zz5Var.f44137c) == 0 && Float.compare(this.f44138d, zz5Var.f44138d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f44138d) + (Float.hashCode(this.f44137c) * 31);
    }

    public final String toString() {
        return "RelativeReflectiveQuadTo(dx=" + this.f44137c + ", dy=" + this.f44138d + ")";
    }
}
