package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jz5 extends c06 {

    /* JADX INFO: renamed from: c */
    public final float f17046c;

    /* JADX INFO: renamed from: d */
    public final float f17047d;

    /* JADX INFO: renamed from: e */
    public final float f17048e;

    /* JADX INFO: renamed from: f */
    public final boolean f17049f;

    /* JADX INFO: renamed from: g */
    public final boolean f17050g;

    /* JADX INFO: renamed from: h */
    public final float f17051h;

    /* JADX INFO: renamed from: i */
    public final float f17052i;

    public jz5(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        super(3);
        this.f17046c = f;
        this.f17047d = f2;
        this.f17048e = f3;
        this.f17049f = z;
        this.f17050g = z2;
        this.f17051h = f4;
        this.f17052i = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jz5)) {
            return false;
        }
        jz5 jz5Var = (jz5) obj;
        return Float.compare(this.f17046c, jz5Var.f17046c) == 0 && Float.compare(this.f17047d, jz5Var.f17047d) == 0 && Float.compare(this.f17048e, jz5Var.f17048e) == 0 && this.f17049f == jz5Var.f17049f && this.f17050g == jz5Var.f17050g && Float.compare(this.f17051h, jz5Var.f17051h) == 0 && Float.compare(this.f17052i, jz5Var.f17052i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f17052i) + ml1.m7213a(this.f17051h, wv8.m11683b(wv8.m11683b(ml1.m7213a(this.f17048e, ml1.m7213a(this.f17047d, Float.hashCode(this.f17046c) * 31, 31), 31), 31, this.f17049f), 31, this.f17050g), 31);
    }

    public final String toString() {
        StringBuilder sbM7227o = ml1.m7227o("ArcTo(horizontalEllipseRadius=", this.f17046c, ", verticalEllipseRadius=", this.f17047d, ", theta=");
        sbM7227o.append(this.f17048e);
        sbM7227o.append(", isMoreThanHalf=");
        sbM7227o.append(this.f17049f);
        sbM7227o.append(", isPositiveArc=");
        sbM7227o.append(this.f17050g);
        sbM7227o.append(", arcStartX=");
        sbM7227o.append(this.f17051h);
        sbM7227o.append(", arcStartY=");
        sbM7227o.append(this.f17052i);
        sbM7227o.append(")");
        return sbM7227o.toString();
    }
}
