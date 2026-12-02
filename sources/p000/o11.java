package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o11 {

    /* JADX INFO: renamed from: a */
    public final float f24663a;

    /* JADX INFO: renamed from: b */
    public final float f24664b;

    /* JADX INFO: renamed from: c */
    public final float f24665c;

    /* JADX INFO: renamed from: d */
    public final float f24666d;

    public o11(float f, float f2, float f3, float f4) {
        this.f24663a = f;
        this.f24664b = f2;
        this.f24665c = f3;
        this.f24666d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o11)) {
            return false;
        }
        o11 o11Var = (o11) obj;
        return Float.compare(this.f24663a, o11Var.f24663a) == 0 && Float.compare(this.f24664b, o11Var.f24664b) == 0 && Float.compare(this.f24665c, o11Var.f24665c) == 0 && Float.compare(this.f24666d, o11Var.f24666d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f24666d) + ml1.m7213a(this.f24665c, ml1.m7213a(this.f24664b, Float.hashCode(this.f24663a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM7227o = ml1.m7227o("Bulb(x=", this.f24663a, ", y=", this.f24664b, ", z=");
        sbM7227o.append(this.f24665c);
        sbM7227o.append(", weight=");
        sbM7227o.append(this.f24666d);
        sbM7227o.append(")");
        return sbM7227o.toString();
    }
}
