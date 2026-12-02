package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ex7 {

    /* JADX INFO: renamed from: a */
    public final float f8573a;

    /* JADX INFO: renamed from: b */
    public final long f8574b;

    /* JADX INFO: renamed from: c */
    public final k99 f8575c;

    public ex7(float f, long j, k99 k99Var) {
        this.f8573a = f;
        this.f8574b = j;
        this.f8575c = k99Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ex7)) {
            return false;
        }
        ex7 ex7Var = (ex7) obj;
        return Float.compare(this.f8573a, ex7Var.f8573a) == 0 && j79.m5524a(this.f8574b, ex7Var.f8574b) && this.f8575c.equals(ex7Var.f8575c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.f8573a) * 31;
        int i = j79.f15876c;
        return this.f8575c.hashCode() + tc5.m10161d(iHashCode, 31, this.f8574b);
    }

    public final String toString() {
        return "Scale(scale=" + this.f8573a + ", transformOrigin=" + j79.m5525b(this.f8574b) + ", animationSpec=" + this.f8575c + ")";
    }
}
