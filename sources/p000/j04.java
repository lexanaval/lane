package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j04 {

    /* JADX INFO: renamed from: a */
    public final long f15460a;

    /* JADX INFO: renamed from: a */
    public static long m5391a(int i, int i2) {
        return (((long) i) << 32) | (((long) i2) & 4294967295L);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j04) {
            return this.f15460a == ((j04) obj).f15460a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f15460a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        long j = this.f15460a;
        sb.append((int) (j >> 32));
        sb.append(", ");
        sb.append((int) (j & 4294967295L));
        sb.append(')');
        return sb.toString();
    }
}
