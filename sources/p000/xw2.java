package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xw2 {

    /* JADX INFO: renamed from: a */
    public final long f40981a;

    /* JADX INFO: renamed from: a */
    public static long m12326a(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xw2) {
            return this.f40981a == ((xw2) obj).f40981a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f40981a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        long j = this.f40981a;
        sb.append(Float.intBitsToFloat((int) (j >> 32)));
        sb.append(", ");
        sb.append(Float.intBitsToFloat((int) (j & 4294967295L)));
        sb.append(')');
        return sb.toString();
    }
}
