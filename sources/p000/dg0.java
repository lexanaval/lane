package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dg0 {

    /* JADX INFO: renamed from: a */
    public final long f6089a;

    /* JADX INFO: renamed from: b */
    public final long f6090b;

    /* JADX INFO: renamed from: c */
    public final long f6091c;

    public dg0(long j, long j2, long j3) {
        this.f6089a = j;
        this.f6090b = j2;
        this.f6091c = j3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dg0) {
            dg0 dg0Var = (dg0) obj;
            if (this.f6089a == dg0Var.f6089a && this.f6090b == dg0Var.f6090b && this.f6091c == dg0Var.f6091c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f6089a;
        long j2 = this.f6090b;
        int i = (((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003;
        long j3 = this.f6091c;
        return i ^ ((int) ((j3 >>> 32) ^ j3));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StartupTime{epochMillis=");
        sb.append(this.f6089a);
        sb.append(", elapsedRealtime=");
        sb.append(this.f6090b);
        sb.append(", uptimeMillis=");
        return ml1.m7223k(this.f6091c, "}", sb);
    }
}
