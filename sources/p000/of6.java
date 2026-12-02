package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class of6 {

    /* JADX INFO: renamed from: a */
    public final String f25310a;

    /* JADX INFO: renamed from: b */
    public final String f25311b;

    /* JADX INFO: renamed from: c */
    public final int f25312c;

    /* JADX INFO: renamed from: d */
    public final String f25313d;

    /* JADX INFO: renamed from: e */
    public final long f25314e;

    /* JADX INFO: renamed from: f */
    public final xa6 f25315f;

    /* JADX INFO: renamed from: g */
    public final boolean f25316g;

    /* JADX INFO: renamed from: h */
    public final e19 f25317h;

    /* JADX INFO: renamed from: i */
    public final long f25318i;

    /* JADX INFO: renamed from: j */
    public final Long f25319j;

    public of6(String str, String str2, int i, String str3, long j, xa6 xa6Var, boolean z, e19 e19Var, long j2, Long l) {
        str.getClass();
        xa6Var.getClass();
        e19Var.getClass();
        this.f25310a = str;
        this.f25311b = str2;
        this.f25312c = i;
        this.f25313d = str3;
        this.f25314e = j;
        this.f25315f = xa6Var;
        this.f25316g = z;
        this.f25317h = e19Var;
        this.f25318i = j2;
        this.f25319j = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof of6)) {
            return false;
        }
        of6 of6Var = (of6) obj;
        return z14.m12812k(this.f25310a, of6Var.f25310a) && this.f25311b.equals(of6Var.f25311b) && this.f25312c == of6Var.f25312c && z14.m12812k(this.f25313d, of6Var.f25313d) && this.f25314e == of6Var.f25314e && this.f25315f == of6Var.f25315f && this.f25316g == of6Var.f25316g && this.f25317h == of6Var.f25317h && this.f25318i == of6Var.f25318i && z14.m12812k(this.f25319j, of6Var.f25319j);
    }

    public final int hashCode() {
        int iM10160c = tc5.m10160c(this.f25312c, wv8.m11684c(this.f25310a.hashCode() * 31, this.f25311b, 31), 31);
        String str = this.f25313d;
        int iM10161d = tc5.m10161d((this.f25317h.hashCode() + wv8.m11683b((this.f25315f.hashCode() + tc5.m10161d((iM10160c + (str == null ? 0 : str.hashCode())) * 31, 31, this.f25314e)) * 31, 31, this.f25316g)) * 31, 31, this.f25318i);
        Long l = this.f25319j;
        return iM10161d + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("SampleFingerprint(trackId=", this.f25310a, ", platform=", this.f25311b, ", currentIndex=");
        sbM7228p.append(this.f25312c);
        sbM7228p.append(", queueEntryKey=");
        sbM7228p.append(this.f25313d);
        sbM7228p.append(", positionMs=");
        sbM7228p.append(this.f25314e);
        sbM7228p.append(", status=");
        sbM7228p.append(this.f25315f);
        sbM7228p.append(", isPlaying=");
        sbM7228p.append(this.f25316g);
        sbM7228p.append(", effect=");
        sbM7228p.append(this.f25317h);
        tc5.m10182y(sbM7228p, ", fileDurationMs=", this.f25318i, ", originalDurationMs=");
        sbM7228p.append(this.f25319j);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
