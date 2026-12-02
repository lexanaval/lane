package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w86 {

    /* JADX INFO: renamed from: a */
    public final String f38358a;

    /* JADX INFO: renamed from: b */
    public final String f38359b;

    /* JADX INFO: renamed from: c */
    public final String f38360c;

    /* JADX INFO: renamed from: d */
    public final String f38361d;

    /* JADX INFO: renamed from: e */
    public final long f38362e;

    /* JADX INFO: renamed from: f */
    public final String f38363f;

    public w86(String str, String str2, String str3, String str4, long j, String str5) {
        tc5.m10180w(str, str2, str3);
        this.f38358a = str;
        this.f38359b = str2;
        this.f38360c = str3;
        this.f38361d = str4;
        this.f38362e = j;
        this.f38363f = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w86)) {
            return false;
        }
        w86 w86Var = (w86) obj;
        return z14.m12812k(this.f38358a, w86Var.f38358a) && z14.m12812k(this.f38359b, w86Var.f38359b) && z14.m12812k(this.f38360c, w86Var.f38360c) && z14.m12812k(this.f38361d, w86Var.f38361d) && this.f38362e == w86Var.f38362e && z14.m12812k(this.f38363f, w86Var.f38363f);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(this.f38358a.hashCode() * 31, this.f38359b, 31), this.f38360c, 31);
        String str = this.f38361d;
        int iM10161d = tc5.m10161d((iM11684c + (str == null ? 0 : str.hashCode())) * 31, 31, this.f38362e);
        String str2 = this.f38363f;
        return iM10161d + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("PlaybackMetadata(trackId=", this.f38358a, ", title=", this.f38359b, ", artist=");
        ml1.m7235w(sbM7228p, this.f38360c, ", artworkUrl=", this.f38361d, ", durationMs=");
        tc5.m10181x(sbM7228p, this.f38362e, ", artworkUrlHighQuality=", this.f38363f);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
