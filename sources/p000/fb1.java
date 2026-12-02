package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fb1 {

    /* JADX INFO: renamed from: a */
    public final float f9141a;

    /* JADX INFO: renamed from: b */
    public final float f9142b;

    public fb1(float f, float f2) {
        this.f9141a = f;
        this.f9142b = f2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static boolean m3381b(Comparable comparable, Comparable comparable2) {
        return ((Number) comparable).floatValue() <= ((Number) comparable2).floatValue();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3382a() {
        return this.f9141a > this.f9142b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fb1)) {
            return false;
        }
        if (m3382a() && ((fb1) obj).m3382a()) {
            return true;
        }
        fb1 fb1Var = (fb1) obj;
        return this.f9141a == fb1Var.f9141a && this.f9142b == fb1Var.f9142b;
    }

    public final int hashCode() {
        if (m3382a()) {
            return -1;
        }
        return Float.hashCode(this.f9142b) + (Float.hashCode(this.f9141a) * 31);
    }

    public final String toString() {
        return this.f9141a + ".." + this.f9142b;
    }
}
