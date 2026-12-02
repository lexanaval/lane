package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mt6 {

    /* JADX INFO: renamed from: a */
    public final long f22755a;

    public /* synthetic */ mt6(long j) {
        this.f22755a = j;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m7329a(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: b */
    public static String m7330b(long j) {
        return ml1.m7222j(j, "PointerId(value=", ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof mt6) {
            return this.f22755a == ((mt6) obj).f22755a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f22755a);
    }

    public final String toString() {
        return m7330b(this.f22755a);
    }
}
