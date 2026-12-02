package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zp9 {

    /* JADX INFO: renamed from: a */
    public final float f43737a;

    /* JADX INFO: renamed from: b */
    public final float f43738b;

    /* JADX INFO: renamed from: c */
    public final float f43739c;

    /* JADX INFO: renamed from: d */
    public final float f43740d;

    public zp9(float f, float f2, float f3, float f4) {
        this.f43737a = f;
        this.f43738b = f2;
        this.f43739c = f3;
        this.f43740d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zp9)) {
            return false;
        }
        zp9 zp9Var = (zp9) obj;
        return Float.compare(this.f43737a, zp9Var.f43737a) == 0 && Float.compare(this.f43738b, zp9Var.f43738b) == 0 && Float.compare(this.f43739c, zp9Var.f43739c) == 0 && Float.compare(this.f43740d, zp9Var.f43740d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f43740d) + ml1.m7213a(this.f43739c, ml1.m7213a(this.f43738b, Float.hashCode(this.f43737a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM7227o = ml1.m7227o("WordEmphasis(duration=", this.f43737a, ", amount=", this.f43738b, ", glow=");
        sbM7227o.append(this.f43739c);
        sbM7227o.append(", glyphInterval=");
        sbM7227o.append(this.f43740d);
        sbM7227o.append(")");
        return sbM7227o.toString();
    }
}
