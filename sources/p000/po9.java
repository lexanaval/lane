package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class po9 {

    /* JADX INFO: renamed from: a */
    public final float f27612a;

    /* JADX INFO: renamed from: b */
    public final float f27613b;

    /* JADX INFO: renamed from: c */
    public final float f27614c;

    /* JADX INFO: renamed from: d */
    public final float f27615d;

    public po9(float f, float f2, float f3, float f4) {
        this.f27612a = f;
        this.f27613b = f2;
        this.f27614c = f3;
        this.f27615d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof po9)) {
            return false;
        }
        po9 po9Var = (po9) obj;
        return Float.compare(this.f27612a, po9Var.f27612a) == 0 && Float.compare(this.f27613b, po9Var.f27613b) == 0 && Float.compare(this.f27614c, po9Var.f27614c) == 0 && Float.compare(this.f27615d, po9Var.f27615d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f27615d) + ml1.m7213a(this.f27614c, ml1.m7213a(this.f27613b, Float.hashCode(this.f27612a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM7227o = ml1.m7227o("WinterLetterPose(x=", this.f27612a, ", y=", this.f27613b, ", alpha=");
        sbM7227o.append(this.f27614c);
        sbM7227o.append(", rotation=");
        sbM7227o.append(this.f27615d);
        sbM7227o.append(")");
        return sbM7227o.toString();
    }
}
