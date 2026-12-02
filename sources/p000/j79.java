package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j79 {

    /* JADX INFO: renamed from: b */
    public static final long f15875b = yy4.m12756i(0.5f, 0.5f);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f15876c = 0;

    /* JADX INFO: renamed from: a */
    public final long f15877a;

    /* JADX INFO: renamed from: a */
    public static final boolean m5524a(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: b */
    public static String m5525b(long j) {
        return ml1.m7222j(j, "TransformOrigin(packedValue=", ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j79) {
            return this.f15877a == ((j79) obj).f15877a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f15877a);
    }

    public final String toString() {
        return m5525b(this.f15877a);
    }
}
