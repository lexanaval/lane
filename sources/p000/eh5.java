package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class eh5 {

    /* JADX INFO: renamed from: a */
    public final int f7688a;

    /* JADX INFO: renamed from: b */
    public final boolean f7689b;

    /* JADX INFO: renamed from: c */
    public final long f7690c;

    /* JADX INFO: renamed from: d */
    public final long f7691d;

    /* JADX INFO: renamed from: e */
    public final int f7692e;

    /* JADX INFO: renamed from: f */
    public final String f7693f;

    /* JADX INFO: renamed from: g */
    public final long f7694g;

    /* JADX INFO: renamed from: h */
    public final long f7695h;

    public eh5(int i, boolean z, long j, long j2, int i2, String str, long j3, long j4) {
        this.f7688a = i;
        this.f7689b = z;
        this.f7690c = j;
        this.f7691d = j2;
        this.f7692e = i2;
        this.f7693f = str;
        this.f7694g = j3;
        this.f7695h = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eh5)) {
            return false;
        }
        eh5 eh5Var = (eh5) obj;
        return this.f7688a == eh5Var.f7688a && this.f7689b == eh5Var.f7689b && this.f7690c == eh5Var.f7690c && this.f7691d == eh5Var.f7691d && this.f7692e == eh5Var.f7692e && z14.m12812k(this.f7693f, eh5Var.f7693f) && this.f7694g == eh5Var.f7694g && this.f7695h == eh5Var.f7695h;
    }

    public final int hashCode() {
        int iM10160c = tc5.m10160c(this.f7692e, tc5.m10161d(tc5.m10161d(wv8.m11683b(Integer.hashCode(this.f7688a) * 31, 31, this.f7689b), 31, this.f7690c), 31, this.f7691d), 31);
        String str = this.f7693f;
        return Long.hashCode(this.f7695h) + tc5.m10161d((iM10160c + (str == null ? 0 : str.hashCode())) * 31, 31, this.f7694g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NativeAudioSnapshot(status=");
        sb.append(this.f7688a);
        sb.append(", isPlaying=");
        sb.append(this.f7689b);
        sb.append(", positionMs=");
        sb.append(this.f7690c);
        tc5.m10182y(sb, ", durationMs=", this.f7691d, ", error=");
        sb.append(this.f7692e);
        sb.append(", retiringTrackId=");
        sb.append(this.f7693f);
        sb.append(", loadGeneration=");
        sb.append(this.f7694g);
        sb.append(", requestedGeneration=");
        sb.append(this.f7695h);
        sb.append(")");
        return sb.toString();
    }
}
