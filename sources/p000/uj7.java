package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uj7 {

    /* JADX INFO: renamed from: e */
    public static final uj7 f35798e = new uj7(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: a */
    public final float f35799a;

    /* JADX INFO: renamed from: b */
    public final float f35800b;

    /* JADX INFO: renamed from: c */
    public final float f35801c;

    /* JADX INFO: renamed from: d */
    public final float f35802d;

    public uj7(float f, float f2, float f3, float f4) {
        this.f35799a = f;
        this.f35800b = f2;
        this.f35801c = f3;
        this.f35802d = f4;
    }

    /* JADX INFO: renamed from: b */
    public static uj7 m10727b(uj7 uj7Var, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = uj7Var.f35799a;
        }
        return new uj7(f, uj7Var.f35800b, f2, uj7Var.f35802d);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m10728a(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return (fIntBitsToFloat >= this.f35799a) & (fIntBitsToFloat < this.f35801c) & (fIntBitsToFloat2 >= this.f35800b) & (fIntBitsToFloat2 < this.f35802d);
    }

    /* JADX INFO: renamed from: c */
    public final long m10729c() {
        float f = this.f35801c;
        float f2 = this.f35799a;
        return (((long) Float.floatToRawIntBits(((f - f2) / 2.0f) + f2)) << 32) | (((long) Float.floatToRawIntBits(this.f35802d)) & 4294967295L);
    }

    /* JADX INFO: renamed from: d */
    public final long m10730d() {
        return (((long) Float.floatToRawIntBits(this.f35799a)) << 32) | (((long) Float.floatToRawIntBits(this.f35802d)) & 4294967295L);
    }

    /* JADX INFO: renamed from: e */
    public final long m10731e() {
        return (((long) Float.floatToRawIntBits(this.f35801c)) << 32) | (((long) Float.floatToRawIntBits(this.f35802d)) & 4294967295L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uj7)) {
            return false;
        }
        uj7 uj7Var = (uj7) obj;
        return Float.compare(this.f35799a, uj7Var.f35799a) == 0 && Float.compare(this.f35800b, uj7Var.f35800b) == 0 && Float.compare(this.f35801c, uj7Var.f35801c) == 0 && Float.compare(this.f35802d, uj7Var.f35802d) == 0;
    }

    /* JADX INFO: renamed from: f */
    public final long m10732f() {
        float f = this.f35801c;
        float f2 = this.f35799a;
        float f3 = ((f - f2) / 2.0f) + f2;
        float f4 = this.f35802d;
        float f5 = this.f35800b;
        float f6 = ((f4 - f5) / 2.0f) + f5;
        return (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
    }

    /* JADX INFO: renamed from: g */
    public final long m10733g() {
        float f = this.f35801c - this.f35799a;
        float f2 = this.f35802d - this.f35800b;
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
    }

    /* JADX INFO: renamed from: h */
    public final long m10734h() {
        return (((long) Float.floatToRawIntBits(this.f35799a)) << 32) | (((long) Float.floatToRawIntBits(this.f35800b)) & 4294967295L);
    }

    public final int hashCode() {
        return Float.hashCode(this.f35802d) + ml1.m7213a(this.f35801c, ml1.m7213a(this.f35800b, Float.hashCode(this.f35799a) * 31, 31), 31);
    }

    /* JADX INFO: renamed from: i */
    public final uj7 m10735i(uj7 uj7Var) {
        return new uj7(Math.max(this.f35799a, uj7Var.f35799a), Math.max(this.f35800b, uj7Var.f35800b), Math.min(this.f35801c, uj7Var.f35801c), Math.min(this.f35802d, uj7Var.f35802d));
    }

    /* JADX INFO: renamed from: j */
    public final boolean m10736j() {
        return (this.f35799a >= this.f35801c) | (this.f35800b >= this.f35802d);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m10737k(uj7 uj7Var) {
        return (this.f35799a < uj7Var.f35801c) & (uj7Var.f35799a < this.f35801c) & (this.f35800b < uj7Var.f35802d) & (uj7Var.f35800b < this.f35802d);
    }

    /* JADX INFO: renamed from: l */
    public final uj7 m10738l(float f, float f2) {
        return new uj7(this.f35799a + f, this.f35800b + f2, this.f35801c + f, this.f35802d + f2);
    }

    /* JADX INFO: renamed from: m */
    public final uj7 m10739m(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new uj7(Float.intBitsToFloat(i) + this.f35799a, Float.intBitsToFloat(i2) + this.f35800b, Float.intBitsToFloat(i) + this.f35801c, Float.intBitsToFloat(i2) + this.f35802d);
    }

    public final String toString() {
        String strM7563n0 = ni0.m7563n0(this.f35799a);
        String strM7563n1 = ni0.m7563n0(this.f35800b);
        return ml1.m7225m(ml1.m7228p("Rect.fromLTRB(", strM7563n0, ", ", strM7563n1, ", "), ni0.m7563n0(this.f35801c), ", ", ni0.m7563n0(this.f35802d), ")");
    }
}
