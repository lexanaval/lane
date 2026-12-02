package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p04 {

    /* JADX INFO: renamed from: a */
    public final long f26552a;

    /* JADX INFO: renamed from: a */
    public static long m8245a(int i, int i2, int i3, long j) {
        if ((i3 & 1) != 0) {
            i = (int) (j >> 32);
        }
        if ((i3 & 2) != 0) {
            i2 = (int) (j & 4294967295L);
        }
        return (((long) i) << 32) | (((long) i2) & 4294967295L);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m8246b(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: c */
    public static final long m8247c(long j, long j2) {
        return (((long) (((int) (j >> 32)) - ((int) (j2 >> 32)))) << 32) | (((long) (((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L)))) & 4294967295L);
    }

    /* JADX INFO: renamed from: d */
    public static final long m8248d(long j, long j2) {
        return (((long) (((int) (j >> 32)) + ((int) (j2 >> 32)))) << 32) | (((long) (((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L)))) & 4294967295L);
    }

    /* JADX INFO: renamed from: e */
    public static String m8249e(long j) {
        return tc5.m10169l("(", (int) (j >> 32), ", ", (int) (j & 4294967295L), ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p04) {
            return this.f26552a == ((p04) obj).f26552a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f26552a);
    }

    public final String toString() {
        return m8249e(this.f26552a);
    }
}
