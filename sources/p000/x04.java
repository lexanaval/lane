package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x04 {

    /* JADX INFO: renamed from: a */
    public final long f39501a;

    public /* synthetic */ x04(long j) {
        this.f39501a = j;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m11749a(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: b */
    public static String m11750b(long j) {
        return ((int) (j >> 32)) + " x " + ((int) (j & 4294967295L));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x04) {
            return this.f39501a == ((x04) obj).f39501a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f39501a);
    }

    public final String toString() {
        return m11750b(this.f39501a);
    }
}
