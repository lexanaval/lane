package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ib2 {

    /* JADX INFO: renamed from: a */
    public final long f14183a;

    /* JADX INFO: renamed from: a */
    public static final float m4924a(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    /* JADX INFO: renamed from: b */
    public static final float m4925b(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* JADX INFO: renamed from: c */
    public static String m4926c(long j) {
        return j != 9205357640488583168L ? tc5.m10170m("(", gb2.m3992d(m4924a(j)), ", ", gb2.m3992d(m4925b(j)), ")") : "DpOffset.Unspecified";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ib2) {
            return this.f14183a == ((ib2) obj).f14183a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f14183a);
    }

    public final String toString() {
        return m4926c(this.f14183a);
    }
}
