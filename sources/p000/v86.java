package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v86 {

    /* JADX INFO: renamed from: a */
    public final String f36752a;

    /* JADX INFO: renamed from: b */
    public final String f36753b;

    /* JADX INFO: renamed from: c */
    public final String f36754c;

    /* JADX INFO: renamed from: d */
    public final String f36755d;

    /* JADX INFO: renamed from: e */
    public final String f36756e;

    /* JADX INFO: renamed from: f */
    public final String f36757f;

    /* JADX INFO: renamed from: g */
    public final long f36758g;

    /* JADX INFO: renamed from: h */
    public final Double f36759h;

    /* JADX INFO: renamed from: i */
    public final Double f36760i;

    /* JADX INFO: renamed from: j */
    public final String f36761j;

    /* JADX INFO: renamed from: k */
    public final q90 f36762k;

    /* JADX INFO: renamed from: l */
    public final String f36763l;

    /* JADX INFO: renamed from: m */
    public final String f36764m;

    /* JADX INFO: renamed from: n */
    public final String f36765n;

    /* JADX INFO: renamed from: o */
    public final boolean f36766o;

    /* JADX INFO: renamed from: p */
    public final t07 f36767p;

    /* JADX INFO: renamed from: q */
    public final u86 f36768q;

    public /* synthetic */ v86(String str, String str2, String str3, String str4, String str5, String str6, long j, Double d, Double d2, String str7, q90 q90Var, String str8, String str9, boolean z, u86 u86Var, int i) {
        this(str, str2, str3, str4, str5, (i & 32) != 0 ? null : str6, j, d, d2, str7, q90Var, null, (i & 4096) != 0 ? null : str8, (i & 8192) != 0 ? null : str9, (i & 16384) != 0 ? false : z, null, (i & 65536) != 0 ? null : u86Var);
    }

    /* JADX INFO: renamed from: a */
    public static v86 m10976a(v86 v86Var, String str, t07 t07Var, u86 u86Var, int i) {
        String str2 = v86Var.f36752a;
        String str3 = v86Var.f36753b;
        String str4 = v86Var.f36754c;
        String str5 = v86Var.f36755d;
        String str6 = v86Var.f36756e;
        String str7 = v86Var.f36757f;
        long j = v86Var.f36758g;
        Double d = v86Var.f36759h;
        Double d2 = v86Var.f36760i;
        String str8 = v86Var.f36761j;
        q90 q90Var = v86Var.f36762k;
        String str9 = (i & 2048) != 0 ? v86Var.f36763l : str;
        String str10 = v86Var.f36764m;
        String str11 = str9;
        String str12 = v86Var.f36765n;
        boolean z = (i & 16384) != 0 ? v86Var.f36766o : false;
        t07 t07Var2 = (i & 32768) != 0 ? v86Var.f36767p : t07Var;
        u86 u86Var2 = (i & 65536) != 0 ? v86Var.f36768q : u86Var;
        v86Var.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        return new v86(str2, str3, str4, str5, str6, str7, j, d, d2, str8, q90Var, str11, str10, str12, z, t07Var2, u86Var2);
    }

    /* JADX INFO: renamed from: b */
    public final long m10977b() {
        long jLongValue = 0;
        u86 u86Var = this.f36768q;
        if (u86Var != null) {
            Long l = u86Var.f35279a;
            if (l == null) {
                return -1L;
            }
            if (l.longValue() == 0) {
                return -2L;
            }
            jLongValue = l.longValue();
            if (jLongValue < -1) {
                return -1L;
            }
        }
        return jLongValue;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v86)) {
            return false;
        }
        v86 v86Var = (v86) obj;
        return z14.m12812k(this.f36752a, v86Var.f36752a) && z14.m12812k(this.f36753b, v86Var.f36753b) && z14.m12812k(this.f36754c, v86Var.f36754c) && z14.m12812k(this.f36755d, v86Var.f36755d) && z14.m12812k(this.f36756e, v86Var.f36756e) && z14.m12812k(this.f36757f, v86Var.f36757f) && this.f36758g == v86Var.f36758g && z14.m12812k(this.f36759h, v86Var.f36759h) && z14.m12812k(this.f36760i, v86Var.f36760i) && z14.m12812k(this.f36761j, v86Var.f36761j) && z14.m12812k(this.f36762k, v86Var.f36762k) && z14.m12812k(this.f36763l, v86Var.f36763l) && z14.m12812k(this.f36764m, v86Var.f36764m) && z14.m12812k(this.f36765n, v86Var.f36765n) && this.f36766o == v86Var.f36766o && z14.m12812k(this.f36767p, v86Var.f36767p) && z14.m12812k(this.f36768q, v86Var.f36768q);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f36752a.hashCode() * 31, this.f36753b, 31), this.f36754c, 31), this.f36755d, 31);
        String str = this.f36756e;
        int iHashCode = (iM11684c + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f36757f;
        int iM10161d = tc5.m10161d((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f36758g);
        Double d = this.f36759h;
        int iHashCode2 = (iM10161d + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.f36760i;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str3 = this.f36761j;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        q90 q90Var = this.f36762k;
        int iHashCode5 = (iHashCode4 + (q90Var == null ? 0 : q90Var.hashCode())) * 31;
        String str4 = this.f36763l;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f36764m;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f36765n;
        int iM11683b = wv8.m11683b((iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.f36766o);
        t07 t07Var = this.f36767p;
        int iHashCode8 = (iM11683b + (t07Var == null ? 0 : t07Var.hashCode())) * 31;
        u86 u86Var = this.f36768q;
        return iHashCode8 + (u86Var != null ? u86Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("PlaybackMedia(url=", this.f36752a, ", trackId=", this.f36753b, ", title=");
        ml1.m7235w(sbM7228p, this.f36754c, ", artist=", this.f36755d, ", artworkUrl=");
        ml1.m7235w(sbM7228p, this.f36756e, ", mimeType=", this.f36757f, ", durationMs=");
        sbM7228p.append(this.f36758g);
        sbM7228p.append(", integratedLufs=");
        sbM7228p.append(this.f36759h);
        sbM7228p.append(", truePeakDbtp=");
        sbM7228p.append(this.f36760i);
        sbM7228p.append(", audioVersion=");
        sbM7228p.append(this.f36761j);
        sbM7228p.append(", delivery=");
        sbM7228p.append(this.f36762k);
        sbM7228p.append(", diagnosticAttemptId=");
        sbM7228p.append(this.f36763l);
        ml1.m7235w(sbM7228p, ", artworkUrlHighQuality=", this.f36764m, ", fallbackUrl=", this.f36765n);
        sbM7228p.append(", allowStreamingCache=");
        sbM7228p.append(this.f36766o);
        sbM7228p.append(", requiredSession=");
        sbM7228p.append(this.f36767p);
        sbM7228p.append(", excerpt=");
        sbM7228p.append(this.f36768q);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public v86(String str, String str2, String str3, String str4, String str5, String str6, long j, Double d, Double d2, String str7, q90 q90Var, String str8, String str9, String str10, boolean z, t07 t07Var, u86 u86Var) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.f36752a = str;
        this.f36753b = str2;
        this.f36754c = str3;
        this.f36755d = str4;
        this.f36756e = str5;
        this.f36757f = str6;
        this.f36758g = j;
        this.f36759h = d;
        this.f36760i = d2;
        this.f36761j = str7;
        this.f36762k = q90Var;
        this.f36763l = str8;
        this.f36764m = str9;
        this.f36765n = str10;
        this.f36766o = z;
        this.f36767p = t07Var;
        this.f36768q = u86Var;
    }
}
