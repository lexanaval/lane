package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qf0 {

    /* JADX INFO: renamed from: a */
    public final String f28696a;

    /* JADX INFO: renamed from: b */
    public final long f28697b;

    /* JADX INFO: renamed from: c */
    public final long f28698c;

    public qf0(long j, String str, long j2) {
        this.f28696a = str;
        this.f28697b = j;
        this.f28698c = j2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qf0) {
            qf0 qf0Var = (qf0) obj;
            if (this.f28696a.equals(qf0Var.f28696a) && this.f28697b == qf0Var.f28697b && this.f28698c == qf0Var.f28698c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f28696a.hashCode() ^ 1000003) * 1000003;
        long j = this.f28697b;
        long j2 = this.f28698c;
        return ((iHashCode ^ ((int) ((j >>> 32) ^ j))) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstallationTokenResult{token=");
        sb.append(this.f28696a);
        sb.append(", tokenExpirationTimestamp=");
        sb.append(this.f28697b);
        sb.append(", tokenCreationTimestamp=");
        return ml1.m7223k(this.f28698c, "}", sb);
    }
}
