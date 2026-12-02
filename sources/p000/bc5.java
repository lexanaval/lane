package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bc5 {

    /* JADX INFO: renamed from: a */
    public final float f2467a;

    /* JADX INFO: renamed from: b */
    public final float f2468b;

    /* JADX INFO: renamed from: c */
    public final float f2469c;

    public bc5(float f, float f2, float f3) {
        this.f2467a = f;
        this.f2468b = f2;
        this.f2469c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bc5)) {
            return false;
        }
        bc5 bc5Var = (bc5) obj;
        return Float.compare(this.f2467a, bc5Var.f2467a) == 0 && Float.compare(this.f2468b, bc5Var.f2468b) == 0 && Float.compare(this.f2469c, bc5Var.f2469c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2469c) + ml1.m7213a(this.f2468b, Float.hashCode(this.f2467a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbM7227o = ml1.m7227o("Caption(alpha=", this.f2467a, ", x=", this.f2468b, ", y=");
        sbM7227o.append(this.f2469c);
        sbM7227o.append(")");
        return sbM7227o.toString();
    }
}
