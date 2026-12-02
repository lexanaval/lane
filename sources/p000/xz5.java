package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xz5 extends c06 {

    /* JADX INFO: renamed from: c */
    public final float f41082c;

    /* JADX INFO: renamed from: d */
    public final float f41083d;

    /* JADX INFO: renamed from: e */
    public final float f41084e;

    /* JADX INFO: renamed from: f */
    public final float f41085f;

    public xz5(float f, float f2, float f3, float f4) {
        super(1);
        this.f41082c = f;
        this.f41083d = f2;
        this.f41084e = f3;
        this.f41085f = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xz5)) {
            return false;
        }
        xz5 xz5Var = (xz5) obj;
        return Float.compare(this.f41082c, xz5Var.f41082c) == 0 && Float.compare(this.f41083d, xz5Var.f41083d) == 0 && Float.compare(this.f41084e, xz5Var.f41084e) == 0 && Float.compare(this.f41085f, xz5Var.f41085f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f41085f) + ml1.m7213a(this.f41084e, ml1.m7213a(this.f41083d, Float.hashCode(this.f41082c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM7227o = ml1.m7227o("RelativeQuadTo(dx1=", this.f41082c, ", dy1=", this.f41083d, ", dx2=");
        sbM7227o.append(this.f41084e);
        sbM7227o.append(", dy2=");
        sbM7227o.append(this.f41085f);
        sbM7227o.append(")");
        return sbM7227o.toString();
    }
}
