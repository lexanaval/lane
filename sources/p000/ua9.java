package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ua9 implements Comparable {

    /* JADX INFO: renamed from: i */
    public final long f35363i;

    public /* synthetic */ ua9(long j) {
        this.f35363i = j;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m10669a(long j, long j2) {
        return j == j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return z14.m12821u(this.f35363i ^ Long.MIN_VALUE, ((ua9) obj).f35363i ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ua9) {
            return this.f35363i == ((ua9) obj).f35363i;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f35363i);
    }

    public final String toString() {
        return jt4.m5874v(10, this.f35363i);
    }
}
