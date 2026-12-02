package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tz5 extends c06 {

    /* JADX INFO: renamed from: c */
    public final float f34900c;

    /* JADX INFO: renamed from: d */
    public final float f34901d;

    /* JADX INFO: renamed from: e */
    public final float f34902e;

    /* JADX INFO: renamed from: f */
    public final float f34903f;

    /* JADX INFO: renamed from: g */
    public final float f34904g;

    /* JADX INFO: renamed from: h */
    public final float f34905h;

    public tz5(float f, float f2, float f3, float f4, float f5, float f6) {
        super(2);
        this.f34900c = f;
        this.f34901d = f2;
        this.f34902e = f3;
        this.f34903f = f4;
        this.f34904g = f5;
        this.f34905h = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tz5)) {
            return false;
        }
        tz5 tz5Var = (tz5) obj;
        return Float.compare(this.f34900c, tz5Var.f34900c) == 0 && Float.compare(this.f34901d, tz5Var.f34901d) == 0 && Float.compare(this.f34902e, tz5Var.f34902e) == 0 && Float.compare(this.f34903f, tz5Var.f34903f) == 0 && Float.compare(this.f34904g, tz5Var.f34904g) == 0 && Float.compare(this.f34905h, tz5Var.f34905h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f34905h) + ml1.m7213a(this.f34904g, ml1.m7213a(this.f34903f, ml1.m7213a(this.f34902e, ml1.m7213a(this.f34901d, Float.hashCode(this.f34900c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM7227o = ml1.m7227o("RelativeCurveTo(dx1=", this.f34900c, ", dy1=", this.f34901d, ", dx2=");
        ml1.m7234v(sbM7227o, this.f34902e, ", dy2=", this.f34903f, ", dx3=");
        sbM7227o.append(this.f34904g);
        sbM7227o.append(", dy3=");
        sbM7227o.append(this.f34905h);
        sbM7227o.append(")");
        return sbM7227o.toString();
    }
}
