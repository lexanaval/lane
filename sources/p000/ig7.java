package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ig7 {

    /* JADX INFO: renamed from: a */
    public final String f14547a;

    /* JADX INFO: renamed from: b */
    public final String f14548b;

    /* JADX INFO: renamed from: c */
    public final C0785v4 f14549c;

    public ig7(String str, String str2, C0785v4 c0785v4) {
        this.f14547a = str;
        this.f14548b = str2;
        this.f14549c = c0785v4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ig7)) {
            return false;
        }
        ig7 ig7Var = (ig7) obj;
        return this.f14547a.equals(ig7Var.f14547a) && this.f14548b.equals(ig7Var.f14548b) && z14.m12812k(this.f14549c, ig7Var.f14549c);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(this.f14547a.hashCode() * 31, this.f14548b, 31);
        C0785v4 c0785v4 = this.f14549c;
        return iM11684c + (c0785v4 == null ? 0 : c0785v4.hashCode());
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("RecommendationExposureIdentity(ownerKey=", this.f14547a, ", sessionId=", this.f14548b, ", admissionIdentity=");
        sbM7228p.append(this.f14549c);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
