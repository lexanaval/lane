package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n56 {

    /* JADX INFO: renamed from: a */
    public final String f23283a;

    /* JADX INFO: renamed from: b */
    public final String f23284b;

    /* JADX INFO: renamed from: c */
    public final Double f23285c;

    /* JADX INFO: renamed from: d */
    public final Double f23286d;

    /* JADX INFO: renamed from: e */
    public final String f23287e;

    /* JADX INFO: renamed from: f */
    public final q90 f23288f;

    /* JADX INFO: renamed from: g */
    public final String f23289g;

    /* JADX INFO: renamed from: h */
    public final boolean f23290h;

    /* JADX INFO: renamed from: i */
    public final Long f23291i;

    /* JADX INFO: renamed from: j */
    public final boolean f23292j;

    /* JADX INFO: renamed from: k */
    public final h66 f23293k;

    /* JADX INFO: renamed from: l */
    public final boolean f23294l;

    public n56(String str, String str2, Double d, Double d2, String str3, q90 q90Var, String str4, Long l, boolean z, h66 h66Var, boolean z2, int i) {
        str4 = (i & 64) != 0 ? null : str4;
        boolean z3 = (i & 128) == 0;
        h66 h66Var2 = (i & 1024) == 0 ? h66Var : null;
        boolean z4 = (i & 2048) == 0 ? z2 : false;
        str.getClass();
        str2.getClass();
        this.f23283a = str;
        this.f23284b = str2;
        this.f23285c = d;
        this.f23286d = d2;
        this.f23287e = str3;
        this.f23288f = q90Var;
        this.f23289g = str4;
        this.f23290h = z3;
        this.f23291i = l;
        this.f23292j = z;
        this.f23293k = h66Var2;
        this.f23294l = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n56)) {
            return false;
        }
        n56 n56Var = (n56) obj;
        return z14.m12812k(this.f23283a, n56Var.f23283a) && z14.m12812k(this.f23284b, n56Var.f23284b) && z14.m12812k(this.f23285c, n56Var.f23285c) && z14.m12812k(this.f23286d, n56Var.f23286d) && z14.m12812k(this.f23287e, n56Var.f23287e) && z14.m12812k(this.f23288f, n56Var.f23288f) && z14.m12812k(this.f23289g, n56Var.f23289g) && this.f23290h == n56Var.f23290h && z14.m12812k(this.f23291i, n56Var.f23291i) && this.f23292j == n56Var.f23292j && z14.m12812k(this.f23293k, n56Var.f23293k) && this.f23294l == n56Var.f23294l;
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(this.f23283a.hashCode() * 31, this.f23284b, 31);
        Double d = this.f23285c;
        int iHashCode = (iM11684c + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.f23286d;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str = this.f23287e;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        q90 q90Var = this.f23288f;
        int iHashCode4 = (iHashCode3 + (q90Var == null ? 0 : q90Var.hashCode())) * 31;
        String str2 = this.f23289g;
        int iM11683b = wv8.m11683b((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f23290h);
        Long l = this.f23291i;
        int iM11683b2 = wv8.m11683b((iM11683b + (l == null ? 0 : l.hashCode())) * 31, 31, this.f23292j);
        h66 h66Var = this.f23293k;
        return Boolean.hashCode(this.f23294l) + ((iM11683b2 + (h66Var != null ? h66Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("PlayableStream(url=", this.f23283a, ", playbackToken=", this.f23284b, ", integratedLufs=");
        sbM7228p.append(this.f23285c);
        sbM7228p.append(", truePeakDbtp=");
        sbM7228p.append(this.f23286d);
        sbM7228p.append(", audioVersion=");
        sbM7228p.append(this.f23287e);
        sbM7228p.append(", delivery=");
        sbM7228p.append(this.f23288f);
        sbM7228p.append(", fallbackUrl=");
        tc5.m10183z(sbM7228p, this.f23289g, ", isLocalDownload=", this.f23290h, ", tokenReceivedAtMs=");
        sbM7228p.append(this.f23291i);
        sbM7228p.append(", lossless=");
        sbM7228p.append(this.f23292j);
        sbM7228p.append(", checkpointClaim=");
        sbM7228p.append(this.f23293k);
        sbM7228p.append(", playbackCheckpoints=");
        sbM7228p.append(this.f23294l);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
