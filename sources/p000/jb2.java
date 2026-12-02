package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jb2 {

    /* JADX INFO: renamed from: a */
    public final long f15983a;

    /* JADX INFO: renamed from: a */
    public static final float m5557a(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* JADX INFO: renamed from: b */
    public static final float m5558b(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jb2) {
            return this.f15983a == ((jb2) obj).f15983a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f15983a);
    }

    public final String toString() {
        long j = this.f15983a;
        return j != 9205357640488583168L ? ml1.m7224l(gb2.m3992d(m5558b(j)), " x ", gb2.m3992d(m5557a(j))) : "DpSize.Unspecified";
    }
}
