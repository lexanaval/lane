package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wf6 {

    /* JADX INFO: renamed from: a */
    public final int f38636a;

    /* JADX INFO: renamed from: b */
    public final int f38637b;

    /* JADX INFO: renamed from: c */
    public final long f38638c;

    /* JADX INFO: renamed from: d */
    public final long f38639d;

    public wf6(long j, int i, int i2, long j2) {
        this.f38636a = i;
        this.f38637b = i2;
        this.f38638c = j;
        this.f38639d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wf6)) {
            return false;
        }
        wf6 wf6Var = (wf6) obj;
        return this.f38636a == wf6Var.f38636a && this.f38637b == wf6Var.f38637b && this.f38638c == wf6Var.f38638c && this.f38639d == wf6Var.f38639d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f38639d) + tc5.m10161d(tc5.m10160c(this.f38637b, Integer.hashCode(this.f38636a) * 31, 31), 31, this.f38638c);
    }

    public final String toString() {
        StringBuilder sbM10178u = tc5.m10178u("PlayerLyricsTimedWord(start=", this.f38636a, ", endExclusive=", this.f38637b, ", startTimeMs=");
        sbM10178u.append(this.f38638c);
        sbM10178u.append(", highlightEndTimeMs=");
        sbM10178u.append(this.f38639d);
        sbM10178u.append(")");
        return sbM10178u.toString();
    }
}
