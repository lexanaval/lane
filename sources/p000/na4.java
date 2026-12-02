package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class na4 {

    /* JADX INFO: renamed from: a */
    public final float f23479a;

    /* JADX INFO: renamed from: b */
    public final float f23480b;

    /* JADX INFO: renamed from: c */
    public final float f23481c;

    public na4(float f, float f2, float f3) {
        this.f23479a = f;
        this.f23480b = f2;
        this.f23481c = f3;
    }

    /* JADX INFO: renamed from: a */
    public final float m7453a() {
        return (float) Math.hypot(this.f23480b, this.f23481c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof na4)) {
            return false;
        }
        na4 na4Var = (na4) obj;
        return Float.compare(this.f23479a, na4Var.f23479a) == 0 && Float.compare(this.f23480b, na4Var.f23480b) == 0 && Float.compare(this.f23481c, na4Var.f23481c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f23481c) + ml1.m7213a(this.f23480b, Float.hashCode(this.f23479a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbM7227o = ml1.m7227o("Lab(l=", this.f23479a, ", a=", this.f23480b, ", b=");
        sbM7227o.append(this.f23481c);
        sbM7227o.append(")");
        return sbM7227o.toString();
    }
}
