package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class aa6 {

    /* JADX INFO: renamed from: a */
    public final String f429a;

    /* JADX INFO: renamed from: b */
    public final String f430b;

    /* JADX INFO: renamed from: c */
    public final String f431c;

    /* JADX INFO: renamed from: d */
    public final int f432d;

    /* JADX INFO: renamed from: e */
    public final long f433e;

    /* JADX INFO: renamed from: f */
    public final long f434f;

    /* JADX INFO: renamed from: g */
    public final boolean f435g;

    public aa6(String str, String str2, String str3, int i, long j, long j2, boolean z) {
        tc5.m10180w(str, str2, str3);
        this.f429a = str;
        this.f430b = str2;
        this.f431c = str3;
        this.f432d = i;
        this.f433e = j;
        this.f434f = j2;
        this.f435g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aa6)) {
            return false;
        }
        aa6 aa6Var = (aa6) obj;
        return z14.m12812k(this.f429a, aa6Var.f429a) && z14.m12812k(this.f430b, aa6Var.f430b) && z14.m12812k(this.f431c, aa6Var.f431c) && this.f432d == aa6Var.f432d && this.f433e == aa6Var.f433e && this.f434f == aa6Var.f434f && this.f435g == aa6Var.f435g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f435g) + tc5.m10161d(tc5.m10161d(tc5.m10160c(this.f432d, wv8.m11684c(wv8.m11684c(this.f429a.hashCode() * 31, this.f430b, 31), this.f431c, 31), 31), 31, this.f433e), 31, this.f434f);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("PlaybackSessionEntity(ownerKey=", this.f429a, ", queueId=", this.f430b, ", payload=");
        sbM7228p.append(this.f431c);
        sbM7228p.append(", currentIndex=");
        sbM7228p.append(this.f432d);
        sbM7228p.append(", positionMs=");
        sbM7228p.append(this.f433e);
        tc5.m10182y(sbM7228p, ", durationMs=", this.f434f, ", ended=");
        return tc5.m10174q(sbM7228p, this.f435g, ")");
    }
}
