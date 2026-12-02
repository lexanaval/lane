package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jx7 {

    /* JADX INFO: renamed from: a */
    public final mx0 f16982a;

    /* JADX INFO: renamed from: b */
    public final long f16983b;

    /* JADX INFO: renamed from: c */
    public final float f16984c;

    /* JADX INFO: renamed from: d */
    public final byte f16985d;

    /* JADX INFO: renamed from: e */
    public final float f16986e;

    /* JADX INFO: renamed from: f */
    public final float f16987f;

    /* JADX WARN: Multi-variable type inference failed */
    public jx7(mx0 mx0Var, long j, float f, int i, float f2, float f3) {
        this.f16982a = mx0Var;
        this.f16983b = j;
        this.f16984c = f;
        this.f16985d = i;
        this.f16986e = f2;
        this.f16987f = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jx7) {
            jx7 jx7Var = (jx7) obj;
            if (this.f16982a.equals(jx7Var.f16982a) && this.f16983b == jx7Var.f16983b && gb2.m3991c(this.f16984c, jx7Var.f16984c) && this.f16985d == jx7Var.f16985d && Float.compare(this.f16986e, jx7Var.f16986e) == 0 && Float.compare(this.f16987f, jx7Var.f16987f) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f16987f) + ml1.m7213a(this.f16986e, tc5.m10160c(this.f16985d, ml1.m7213a(this.f16984c, tc5.m10161d(this.f16982a.hashCode() * 31, 31, this.f16983b), 31), 31), 31);
    }

    public final String toString() {
        return "ScatteredAvatarConfig(alignment=" + this.f16982a + ", offset=" + ib2.m4926c(this.f16983b) + ", size=" + gb2.m3992d(this.f16984c) + ", waves=" + ((int) this.f16985d) + ", waveHeightFraction=" + this.f16986e + ", seedOffset=" + this.f16987f + ")";
    }
}
