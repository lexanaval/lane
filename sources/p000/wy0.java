package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wy0 {

    /* JADX INFO: renamed from: a */
    public final float f39441a;

    /* JADX INFO: renamed from: b */
    public final te8 f39442b;

    public wy0(float f, te8 te8Var) {
        this.f39441a = f;
        this.f39442b = te8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wy0)) {
            return false;
        }
        wy0 wy0Var = (wy0) obj;
        return gb2.m3991c(this.f39441a, wy0Var.f39441a) && this.f39442b.equals(wy0Var.f39442b);
    }

    public final int hashCode() {
        return this.f39442b.hashCode() + (Float.hashCode(this.f39441a) * 31);
    }

    public final String toString() {
        return "BorderStroke(width=" + gb2.m3992d(this.f39441a) + ", brush=" + this.f39442b + ")";
    }
}
