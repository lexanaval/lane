package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n42 {

    /* JADX INFO: renamed from: c */
    public static final n42 f23207c = new n42(0, 0);

    /* JADX INFO: renamed from: a */
    public final long f23208a;

    /* JADX INFO: renamed from: b */
    public final long f23209b;

    public n42(long j, long j2) {
        this.f23208a = j;
        this.f23209b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n42) {
            n42 n42Var = (n42) obj;
            return x04.m11749a(this.f23208a, n42Var.f23208a) && this.f23209b == n42Var.f23209b;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f23209b) + (Long.hashCode(this.f23208a) * 31);
    }
}
