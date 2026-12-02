package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ib8 {

    /* JADX INFO: renamed from: a */
    public final long f14199a;

    public /* synthetic */ ib8(long j) {
        this.f14199a = j;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m4952a(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: b */
    public static final float m4953b(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* JADX INFO: renamed from: c */
    public static final float m4954c(long j) {
        return Math.min(Float.intBitsToFloat((int) ((j >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j & 2147483647L)));
    }

    /* JADX INFO: renamed from: d */
    public static final float m4955d(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m4956e(long j) {
        return (j == 9205357640488583168L) | (Float.intBitsToFloat((int) (j >> 32)) <= 0.0f) | (Float.intBitsToFloat((int) (j & 4294967295L)) <= 0.0f);
    }

    /* JADX INFO: renamed from: f */
    public static final long m4957f(float f, long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) * f;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) * f;
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    /* JADX INFO: renamed from: g */
    public static String m4958g(long j) {
        return j != 9205357640488583168L ? tc5.m10170m("Size(", ni0.m7563n0(Float.intBitsToFloat((int) (j >> 32))), ", ", ni0.m7563n0(Float.intBitsToFloat((int) (j & 4294967295L))), ")") : "Size.Unspecified";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ib8) {
            return this.f14199a == ((ib8) obj).f14199a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f14199a);
    }

    public final String toString() {
        return m4958g(this.f14199a);
    }
}
