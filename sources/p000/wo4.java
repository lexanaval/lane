package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wo4 {

    /* JADX INFO: renamed from: a */
    public final String f39044a;

    /* JADX INFO: renamed from: b */
    public final String f39045b;

    /* JADX INFO: renamed from: c */
    public final String f39046c;

    /* JADX INFO: renamed from: d */
    public final boolean f39047d;

    /* JADX INFO: renamed from: e */
    public final boolean f39048e;

    /* JADX INFO: renamed from: f */
    public final Integer f39049f;

    public wo4(String str, String str2, String str3, boolean z, boolean z2, Integer num) {
        this.f39044a = str;
        this.f39045b = str2;
        this.f39046c = str3;
        this.f39047d = z;
        this.f39048e = z2;
        this.f39049f = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wo4)) {
            return false;
        }
        wo4 wo4Var = (wo4) obj;
        return this.f39044a.equals(wo4Var.f39044a) && this.f39045b.equals(wo4Var.f39045b) && this.f39046c.equals(wo4Var.f39046c) && this.f39047d == wo4Var.f39047d && this.f39048e == wo4Var.f39048e && z14.m12812k(this.f39049f, wo4Var.f39049f);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11684c(wv8.m11684c(this.f39044a.hashCode() * 31, this.f39045b, 31), this.f39046c, 31), 31, this.f39047d), 31, this.f39048e);
        Integer num = this.f39049f;
        return iM11683b + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("LinkUrlParts(scheme=", this.f39044a, ", host=", this.f39045b, ", encodedPath=");
        tc5.m10183z(sbM7228p, this.f39046c, ", hasUserInfo=", this.f39047d, ", hasPort=");
        sbM7228p.append(this.f39048e);
        sbM7228p.append(", port=");
        sbM7228p.append(this.f39049f);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
