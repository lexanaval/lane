package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a07 {

    /* JADX INFO: renamed from: a */
    public final String f17a;

    /* JADX INFO: renamed from: b */
    public final String f18b;

    /* JADX INFO: renamed from: c */
    public final String f19c;

    /* JADX INFO: renamed from: d */
    public final int f20d;

    public /* synthetic */ a07(int i, String str, int i2) {
        this((i2 & 8) != 0 ? 0 : i, "lane_likes", jd4.m5641b(mc4.f21910u7, new Object[0]), (i2 & 4) != 0 ? null : str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a07)) {
            return false;
        }
        a07 a07Var = (a07) obj;
        return z14.m12812k(this.f17a, a07Var.f17a) && z14.m12812k(this.f18b, a07Var.f18b) && z14.m12812k(this.f19c, a07Var.f19c) && this.f20d == a07Var.f20d;
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(this.f17a.hashCode() * 31, this.f18b, 31);
        String str = this.f19c;
        return Integer.hashCode(this.f20d) + ((iM11684c + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("PremiumPlaylistPreview(id=", this.f17a, ", name=", this.f18b, ", coverUrl=");
        sbM7228p.append(this.f19c);
        sbM7228p.append(", trackCount=");
        sbM7228p.append(this.f20d);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public a07(int i, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.f17a = str;
        this.f18b = str2;
        this.f19c = str3;
        this.f20d = i;
    }
}
