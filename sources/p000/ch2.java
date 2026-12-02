package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ch2 {

    /* JADX INFO: renamed from: a */
    public final float f4277a;

    /* JADX INFO: renamed from: b */
    public final float f4278b;

    /* JADX INFO: renamed from: c */
    public final float f4279c;

    /* JADX INFO: renamed from: d */
    public final float f4280d;

    /* JADX INFO: renamed from: e */
    public final float f4281e;

    public /* synthetic */ ch2(float f, float f2, float f3, float f4, int i) {
        this(f, f2, f3, (i & 8) != 0 ? 0.0f : f4, 0.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ch2)) {
            return false;
        }
        ch2 ch2Var = (ch2) obj;
        return Float.compare(this.f4277a, ch2Var.f4277a) == 0 && Float.compare(this.f4278b, ch2Var.f4278b) == 0 && Float.compare(this.f4279c, ch2Var.f4279c) == 0 && Float.compare(this.f4280d, ch2Var.f4280d) == 0 && Float.compare(this.f4281e, ch2Var.f4281e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4281e) + ml1.m7213a(this.f4280d, ml1.m7213a(this.f4279c, ml1.m7213a(this.f4278b, Float.hashCode(this.f4277a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM7227o = ml1.m7227o("EchoPose(x=", this.f4277a, ", y=", this.f4278b, ", side=");
        ml1.m7234v(sbM7227o, this.f4279c, ", turn=", this.f4280d, ", tilt=");
        sbM7227o.append(this.f4281e);
        sbM7227o.append(")");
        return sbM7227o.toString();
    }

    public ch2(float f, float f2, float f3, float f4, float f5) {
        this.f4277a = f;
        this.f4278b = f2;
        this.f4279c = f3;
        this.f4280d = f4;
        this.f4281e = f5;
    }
}
