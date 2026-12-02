package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yf6 {

    /* JADX INFO: renamed from: a */
    public final String f41815a;

    /* JADX INFO: renamed from: b */
    public final long f41816b;

    /* JADX INFO: renamed from: c */
    public final Long f41817c;

    /* JADX INFO: renamed from: d */
    public final boolean f41818d;

    public /* synthetic */ yf6(String str, long j, Long l, int i) {
        this(str, j, (i & 4) != 0 ? null : l, (i & 8) == 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yf6)) {
            return false;
        }
        yf6 yf6Var = (yf6) obj;
        return z14.m12812k(this.f41815a, yf6Var.f41815a) && this.f41816b == yf6Var.f41816b && z14.m12812k(this.f41817c, yf6Var.f41817c) && this.f41818d == yf6Var.f41818d;
    }

    public final int hashCode() {
        int iM10161d = tc5.m10161d(this.f41815a.hashCode() * 31, 31, this.f41816b);
        Long l = this.f41817c;
        return Boolean.hashCode(this.f41818d) + ((iM10161d + (l == null ? 0 : l.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f41816b, "PlayerLyricsWord(text=", this.f41815a, ", startTimeMs=");
        sbM10177t.append(", endTimeMs=");
        sbM10177t.append(this.f41817c);
        sbM10177t.append(", isLineFallback=");
        sbM10177t.append(this.f41818d);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }

    public yf6(String str, long j, Long l, boolean z) {
        this.f41815a = str;
        this.f41816b = j;
        this.f41817c = l;
        this.f41818d = z;
    }
}
