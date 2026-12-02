package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sx8 {

    /* JADX INFO: renamed from: a */
    public final long f33068a;

    /* JADX INFO: renamed from: a */
    public static final boolean m9962a(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: b */
    public static String m9963b(long j) {
        if (m9962a(j, 0L)) {
            return "Unspecified";
        }
        if (m9962a(j, 4294967296L)) {
            return "Sp";
        }
        return m9962a(j, 8589934592L) ? "Em" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sx8) {
            return this.f33068a == ((sx8) obj).f33068a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f33068a);
    }

    public final String toString() {
        return m9963b(this.f33068a);
    }
}
