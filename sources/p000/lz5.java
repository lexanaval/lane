package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lz5 extends c06 {

    /* JADX INFO: renamed from: c */
    public final float f20597c;

    /* JADX INFO: renamed from: d */
    public final float f20598d;

    /* JADX INFO: renamed from: e */
    public final float f20599e;

    /* JADX INFO: renamed from: f */
    public final float f20600f;

    /* JADX INFO: renamed from: g */
    public final float f20601g;

    /* JADX INFO: renamed from: h */
    public final float f20602h;

    public lz5(float f, float f2, float f3, float f4, float f5, float f6) {
        super(2);
        this.f20597c = f;
        this.f20598d = f2;
        this.f20599e = f3;
        this.f20600f = f4;
        this.f20601g = f5;
        this.f20602h = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lz5)) {
            return false;
        }
        lz5 lz5Var = (lz5) obj;
        return Float.compare(this.f20597c, lz5Var.f20597c) == 0 && Float.compare(this.f20598d, lz5Var.f20598d) == 0 && Float.compare(this.f20599e, lz5Var.f20599e) == 0 && Float.compare(this.f20600f, lz5Var.f20600f) == 0 && Float.compare(this.f20601g, lz5Var.f20601g) == 0 && Float.compare(this.f20602h, lz5Var.f20602h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f20602h) + ml1.m7213a(this.f20601g, ml1.m7213a(this.f20600f, ml1.m7213a(this.f20599e, ml1.m7213a(this.f20598d, Float.hashCode(this.f20597c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM7227o = ml1.m7227o("CurveTo(x1=", this.f20597c, ", y1=", this.f20598d, ", x2=");
        ml1.m7234v(sbM7227o, this.f20599e, ", y2=", this.f20600f, ", x3=");
        sbM7227o.append(this.f20601g);
        sbM7227o.append(", y3=");
        sbM7227o.append(this.f20602h);
        sbM7227o.append(")");
        return sbM7227o.toString();
    }
}
