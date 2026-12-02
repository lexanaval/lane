package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rx8 {

    /* JADX INFO: renamed from: b */
    public static final sx8[] f31289b = {new sx8(0), new sx8(4294967296L), new sx8(8589934592L)};

    /* JADX INFO: renamed from: c */
    public static final long f31290c = qu4.m8963s(Float.NaN, 0);

    /* JADX INFO: renamed from: a */
    public final long f31291a;

    /* JADX INFO: renamed from: a */
    public static final boolean m9444a(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: b */
    public static final long m9445b(long j) {
        return f31289b[(int) ((j & 1095216660480L) >>> 32)].f33068a;
    }

    /* JADX INFO: renamed from: c */
    public static final float m9446c(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m9447d(long j) {
        return (j & 1095216660480L) == 8589934592L;
    }

    /* JADX INFO: renamed from: e */
    public static String m9448e(long j) {
        long jM9445b = m9445b(j);
        if (sx8.m9962a(jM9445b, 0L)) {
            return "Unspecified";
        }
        if (sx8.m9962a(jM9445b, 4294967296L)) {
            return m9446c(j) + ".sp";
        }
        if (!sx8.m9962a(jM9445b, 8589934592L)) {
            return "Invalid";
        }
        return m9446c(j) + ".em";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rx8) {
            return this.f31291a == ((rx8) obj).f31291a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f31291a);
    }

    public final String toString() {
        return m9448e(this.f31291a);
    }
}
