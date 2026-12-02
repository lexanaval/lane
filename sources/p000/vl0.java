package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vl0 {

    /* JADX INFO: renamed from: a */
    public final byte f37233a;

    /* JADX INFO: renamed from: b */
    public final float f37234b;

    /* JADX INFO: renamed from: c */
    public final float f37235c;

    /* JADX INFO: renamed from: d */
    public final float f37236d;

    /* JADX INFO: renamed from: e */
    public final float f37237e;

    /* JADX WARN: Multi-variable type inference failed */
    public vl0(float f, float f2, float f3, float f4, int i) {
        this.f37233a = i;
        this.f37234b = f;
        this.f37235c = f2;
        this.f37236d = f3;
        this.f37237e = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vl0)) {
            return false;
        }
        vl0 vl0Var = (vl0) obj;
        return this.f37233a == vl0Var.f37233a && Float.compare(this.f37234b, vl0Var.f37234b) == 0 && Float.compare(this.f37235c, vl0Var.f37235c) == 0 && Float.compare(this.f37236d, vl0Var.f37236d) == 0 && Float.compare(this.f37237e, vl0Var.f37237e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f37237e) + ml1.m7213a(this.f37236d, ml1.m7213a(this.f37235c, ml1.m7213a(this.f37234b, Integer.hashCode(this.f37233a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BadgeCatalogCoverPlacement(slot=");
        sb.append((int) this.f37233a);
        sb.append(", width=");
        sb.append(this.f37234b);
        sb.append(", x=");
        ml1.m7234v(sb, this.f37235c, ", y=", this.f37236d, ", rotation=");
        sb.append(this.f37237e);
        sb.append(")");
        return sb.toString();
    }
}
