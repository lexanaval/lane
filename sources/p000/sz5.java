package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sz5 extends c06 {

    /* JADX INFO: renamed from: c */
    public final float f33118c;

    /* JADX INFO: renamed from: d */
    public final float f33119d;

    /* JADX INFO: renamed from: e */
    public final float f33120e;

    /* JADX INFO: renamed from: f */
    public final boolean f33121f;

    /* JADX INFO: renamed from: g */
    public final boolean f33122g;

    /* JADX INFO: renamed from: h */
    public final float f33123h;

    /* JADX INFO: renamed from: i */
    public final float f33124i;

    public sz5(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        super(3);
        this.f33118c = f;
        this.f33119d = f2;
        this.f33120e = f3;
        this.f33121f = z;
        this.f33122g = z2;
        this.f33123h = f4;
        this.f33124i = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sz5)) {
            return false;
        }
        sz5 sz5Var = (sz5) obj;
        return Float.compare(this.f33118c, sz5Var.f33118c) == 0 && Float.compare(this.f33119d, sz5Var.f33119d) == 0 && Float.compare(this.f33120e, sz5Var.f33120e) == 0 && this.f33121f == sz5Var.f33121f && this.f33122g == sz5Var.f33122g && Float.compare(this.f33123h, sz5Var.f33123h) == 0 && Float.compare(this.f33124i, sz5Var.f33124i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f33124i) + ml1.m7213a(this.f33123h, wv8.m11683b(wv8.m11683b(ml1.m7213a(this.f33120e, ml1.m7213a(this.f33119d, Float.hashCode(this.f33118c) * 31, 31), 31), 31, this.f33121f), 31, this.f33122g), 31);
    }

    public final String toString() {
        StringBuilder sbM7227o = ml1.m7227o("RelativeArcTo(horizontalEllipseRadius=", this.f33118c, ", verticalEllipseRadius=", this.f33119d, ", theta=");
        sbM7227o.append(this.f33120e);
        sbM7227o.append(", isMoreThanHalf=");
        sbM7227o.append(this.f33121f);
        sbM7227o.append(", isPositiveArc=");
        sbM7227o.append(this.f33122g);
        sbM7227o.append(", arcStartDx=");
        sbM7227o.append(this.f33123h);
        sbM7227o.append(", arcStartDy=");
        sbM7227o.append(this.f33124i);
        sbM7227o.append(")");
        return sbM7227o.toString();
    }
}
