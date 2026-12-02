package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s56 {

    /* JADX INFO: renamed from: a */
    public final String f31618a;

    /* JADX INFO: renamed from: b */
    public final String f31619b;

    /* JADX INFO: renamed from: c */
    public final String f31620c;

    /* JADX INFO: renamed from: d */
    public final ra6 f31621d;

    /* JADX INFO: renamed from: e */
    public final C0563p5 f31622e;

    /* JADX INFO: renamed from: f */
    public final String f31623f;

    public s56(String str, String str2, String str3, ra6 ra6Var, C0563p5 c0563p5, String str4) {
        str2.getClass();
        ra6Var.getClass();
        this.f31618a = str;
        this.f31619b = str2;
        this.f31620c = str3;
        this.f31621d = ra6Var;
        this.f31622e = c0563p5;
        this.f31623f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s56)) {
            return false;
        }
        s56 s56Var = (s56) obj;
        return z14.m12812k(this.f31618a, s56Var.f31618a) && z14.m12812k(this.f31619b, s56Var.f31619b) && z14.m12812k(this.f31620c, s56Var.f31620c) && this.f31621d == s56Var.f31621d && z14.m12812k(this.f31622e, s56Var.f31622e) && z14.m12812k(this.f31623f, s56Var.f31623f);
    }

    public final int hashCode() {
        String str = this.f31618a;
        int iM11684c = wv8.m11684c((str == null ? 0 : str.hashCode()) * 31, this.f31619b, 31);
        String str2 = this.f31620c;
        int iHashCode = (this.f31621d.hashCode() + ((iM11684c + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        C0563p5 c0563p5 = this.f31622e;
        int iHashCode2 = (iHashCode + (c0563p5 == null ? 0 : c0563p5.hashCode())) * 31;
        String str3 = this.f31623f;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("PendingPlayback(ownerKey=", this.f31618a, ", trackId=", this.f31619b, ", playbackToken=");
        sbM7228p.append(this.f31620c);
        sbM7228p.append(", startedBy=");
        sbM7228p.append(this.f31621d);
        sbM7228p.append(", context=");
        sbM7228p.append(this.f31622e);
        sbM7228p.append(", trackingToken=");
        sbM7228p.append(this.f31623f);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
