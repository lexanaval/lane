package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dx8 {

    /* JADX INFO: renamed from: b */
    public static final long f6868b = qr4.m8900c(0, 0);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f6869c = 0;

    /* JADX INFO: renamed from: a */
    public final long f6870a;

    public /* synthetic */ dx8(long j) {
        this.f6870a = j;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m2608a(long j, long j2) {
        return (m2614g(j) <= m2614g(j2)) & (m2613f(j2) <= m2613f(j));
    }

    /* JADX INFO: renamed from: b */
    public static boolean m2609b(long j, Object obj) {
        return (obj instanceof dx8) && j == ((dx8) obj).f6870a;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m2610c(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m2611d(long j) {
        return ((int) (j >> 32)) == ((int) (j & 4294967295L));
    }

    /* JADX INFO: renamed from: e */
    public static final int m2612e(long j) {
        return m2613f(j) - m2614g(j);
    }

    /* JADX INFO: renamed from: f */
    public static final int m2613f(long j) {
        return Math.max((int) (j >> 32), (int) (j & 4294967295L));
    }

    /* JADX INFO: renamed from: g */
    public static final int m2614g(long j) {
        return Math.min((int) (j >> 32), (int) (j & 4294967295L));
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m2615h(long j) {
        return ((int) (j >> 32)) > ((int) (j & 4294967295L));
    }

    /* JADX INFO: renamed from: i */
    public static String m2616i(long j) {
        return tc5.m10169l("TextRange(", (int) (j >> 32), ", ", (int) (j & 4294967295L), ")");
    }

    public final boolean equals(Object obj) {
        return m2609b(this.f6870a, obj);
    }

    public final int hashCode() {
        return Long.hashCode(this.f6870a);
    }

    public final String toString() {
        return m2616i(this.f6870a);
    }
}
