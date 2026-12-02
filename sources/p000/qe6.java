package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qe6 {

    /* JADX INFO: renamed from: a */
    public final int f28692a;

    /* JADX INFO: renamed from: b */
    public final long f28693b;

    /* JADX INFO: renamed from: c */
    public final long f28694c;

    public qe6(long j, int i, long j2) {
        this.f28692a = i;
        this.f28693b = j;
        this.f28694c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qe6)) {
            return false;
        }
        qe6 qe6Var = (qe6) obj;
        return this.f28692a == qe6Var.f28692a && this.f28693b == qe6Var.f28693b && this.f28694c == qe6Var.f28694c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f28694c) + tc5.m10161d(Integer.hashCode(this.f28692a) * 31, 31, this.f28693b);
    }

    public final String toString() {
        return "PlayerLyricsInterlude(beforeLine=" + this.f28692a + ", startTimeMs=" + this.f28693b + ", endTimeMs=" + this.f28694c + ")";
    }
}
