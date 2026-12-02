package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ah5 {

    /* JADX INFO: renamed from: a */
    public final String f782a;

    /* JADX INFO: renamed from: b */
    public final String f783b;

    /* JADX INFO: renamed from: c */
    public final String f784c;

    /* JADX INFO: renamed from: d */
    public final long f785d;

    public ah5(long j, String str, String str2, String str3) {
        str2.getClass();
        str3.getClass();
        this.f782a = str;
        this.f783b = str2;
        this.f784c = str3;
        this.f785d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ah5)) {
            return false;
        }
        ah5 ah5Var = (ah5) obj;
        return this.f782a.equals(ah5Var.f782a) && z14.m12812k(this.f783b, ah5Var.f783b) && z14.m12812k(this.f784c, ah5Var.f784c) && this.f785d == ah5Var.f785d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f785d) + wv8.m11684c(wv8.m11684c(this.f782a.hashCode() * 31, this.f783b, 31), this.f784c, 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("Owner(baseUrl=", this.f782a, ", installationId=", this.f783b, ", sessionKey=");
        sbM7228p.append(this.f784c);
        sbM7228p.append(", revision=");
        sbM7228p.append(this.f785d);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
