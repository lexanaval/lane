package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class w69 {
    public static final v69 Companion = new v69();

    /* JADX INFO: renamed from: a */
    public final String f38305a;

    /* JADX INFO: renamed from: b */
    public final String f38306b;

    /* JADX INFO: renamed from: c */
    public final String f38307c;

    /* JADX INFO: renamed from: d */
    public final long f38308d;

    /* JADX INFO: renamed from: e */
    public final Double f38309e;

    /* JADX INFO: renamed from: f */
    public final Double f38310f;

    /* JADX INFO: renamed from: g */
    public final String f38311g;

    /* JADX INFO: renamed from: h */
    public final q90 f38312h;

    /* JADX INFO: renamed from: i */
    public final String f38313i;

    /* JADX INFO: renamed from: j */
    public final String f38314j;

    /* JADX INFO: renamed from: k */
    public final boolean f38315k;

    /* JADX INFO: renamed from: l */
    public final boolean f38316l;

    static {
        new w69("", "", 90000L, null, null, null, null, false, 4080);
    }

    public /* synthetic */ w69(int i, String str, String str2, String str3, long j, Double d, Double d2, String str4, q90 q90Var, String str5, String str6, boolean z, boolean z2) {
        if (11 != (i & 11)) {
            s85.m9651F(i, 11, u69.f35220a.mo24e());
            throw null;
        }
        this.f38305a = str;
        this.f38306b = str2;
        if ((i & 4) == 0) {
            this.f38307c = "";
        } else {
            this.f38307c = str3;
        }
        this.f38308d = j;
        if ((i & 16) == 0) {
            this.f38309e = null;
        } else {
            this.f38309e = d;
        }
        if ((i & 32) == 0) {
            this.f38310f = null;
        } else {
            this.f38310f = d2;
        }
        if ((i & 64) == 0) {
            this.f38311g = null;
        } else {
            this.f38311g = str4;
        }
        if ((i & 128) == 0) {
            this.f38312h = null;
        } else {
            this.f38312h = q90Var;
        }
        if ((i & 256) == 0) {
            this.f38313i = null;
        } else {
            this.f38313i = str5;
        }
        if ((i & 512) == 0) {
            this.f38314j = null;
        } else {
            this.f38314j = str6;
        }
        this.f38315k = (i & 1024) == 0 ? z14.m12812k(this.f38314j, "flac") || z14.m12812k(this.f38314j, "320") : z;
        if ((i & 2048) == 0) {
            this.f38316l = false;
        } else {
            this.f38316l = z2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static w69 m11398a(w69 w69Var, String str, int i) {
        String str2 = (i & 1) != 0 ? w69Var.f38305a : str;
        String str3 = w69Var.f38306b;
        String str4 = (i & 4) != 0 ? w69Var.f38307c : "";
        long j = (i & 8) != 0 ? w69Var.f38308d : 0L;
        Double d = w69Var.f38309e;
        Double d2 = w69Var.f38310f;
        String str5 = w69Var.f38311g;
        q90 q90Var = w69Var.f38312h;
        String str6 = (i & 256) != 0 ? w69Var.f38313i : null;
        String str7 = w69Var.f38314j;
        boolean z = w69Var.f38315k;
        boolean z2 = w69Var.f38316l;
        w69Var.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new w69(str2, str3, str4, j, d, d2, str5, q90Var, str6, str7, z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w69)) {
            return false;
        }
        w69 w69Var = (w69) obj;
        return z14.m12812k(this.f38305a, w69Var.f38305a) && z14.m12812k(this.f38306b, w69Var.f38306b) && z14.m12812k(this.f38307c, w69Var.f38307c) && this.f38308d == w69Var.f38308d && z14.m12812k(this.f38309e, w69Var.f38309e) && z14.m12812k(this.f38310f, w69Var.f38310f) && z14.m12812k(this.f38311g, w69Var.f38311g) && z14.m12812k(this.f38312h, w69Var.f38312h) && z14.m12812k(this.f38313i, w69Var.f38313i) && z14.m12812k(this.f38314j, w69Var.f38314j) && this.f38315k == w69Var.f38315k && this.f38316l == w69Var.f38316l;
    }

    public final int hashCode() {
        int iM10161d = tc5.m10161d(wv8.m11684c(wv8.m11684c(this.f38305a.hashCode() * 31, this.f38306b, 31), this.f38307c, 31), 31, this.f38308d);
        Double d = this.f38309e;
        int iHashCode = (iM10161d + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.f38310f;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str = this.f38311g;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        q90 q90Var = this.f38312h;
        int iHashCode4 = (iHashCode3 + (q90Var == null ? 0 : q90Var.hashCode())) * 31;
        String str2 = this.f38313i;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f38314j;
        return Boolean.hashCode(this.f38316l) + wv8.m11683b((iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.f38315k);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("TrackStreamingResult(url=", this.f38305a, ", trackId=", this.f38306b, ", playbackToken=");
        sbM7228p.append(this.f38307c);
        sbM7228p.append(", ttl=");
        sbM7228p.append(this.f38308d);
        sbM7228p.append(", integratedLufs=");
        sbM7228p.append(this.f38309e);
        sbM7228p.append(", truePeakDbtp=");
        sbM7228p.append(this.f38310f);
        sbM7228p.append(", audioVersion=");
        sbM7228p.append(this.f38311g);
        sbM7228p.append(", delivery=");
        sbM7228p.append(this.f38312h);
        ml1.m7235w(sbM7228p, ", fallbackUrl=", this.f38313i, ", quality=", this.f38314j);
        sbM7228p.append(", lossless=");
        sbM7228p.append(this.f38315k);
        sbM7228p.append(", playbackCheckpoints=");
        sbM7228p.append(this.f38316l);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public w69(String str, String str2, String str3, long j, Double d, Double d2, String str4, q90 q90Var, String str5, String str6, boolean z, boolean z2) {
        str3.getClass();
        this.f38305a = str;
        this.f38306b = str2;
        this.f38307c = str3;
        this.f38308d = j;
        this.f38309e = d;
        this.f38310f = d2;
        this.f38311g = str4;
        this.f38312h = q90Var;
        this.f38313i = str5;
        this.f38314j = str6;
        this.f38315k = z;
        this.f38316l = z2;
    }

    public w69(String str, String str2, long j, Double d, Double d2, String str3, q90 q90Var, boolean z, int i) {
        this(str, str2, "", j, (i & 16) != 0 ? null : d, (i & 32) != 0 ? null : d2, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : q90Var, null, null, (i & 1024) != 0 ? false : z, false);
    }
}
