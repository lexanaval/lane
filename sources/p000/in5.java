package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class in5 {

    /* JADX INFO: renamed from: a */
    public final String f14903a;

    /* JADX INFO: renamed from: b */
    public final gn5 f14904b;

    /* JADX INFO: renamed from: c */
    public final String f14905c;

    /* JADX INFO: renamed from: d */
    public final String f14906d;

    /* JADX INFO: renamed from: e */
    public final String f14907e;

    /* JADX INFO: renamed from: f */
    public final String f14908f;

    /* JADX INFO: renamed from: g */
    public final String f14909g;

    /* JADX INFO: renamed from: h */
    public final long f14910h;

    /* JADX INFO: renamed from: i */
    public final boolean f14911i;

    /* JADX INFO: renamed from: j */
    public final boolean f14912j;

    /* JADX INFO: renamed from: k */
    public final uk5 f14913k;

    public in5(String str, gn5 gn5Var, String str2, String str3, String str4, String str5, String str6, long j, boolean z, boolean z2, uk5 uk5Var) {
        tc5.m10180w(str, str2, str4);
        this.f14903a = str;
        this.f14904b = gn5Var;
        this.f14905c = str2;
        this.f14906d = str3;
        this.f14907e = str4;
        this.f14908f = str5;
        this.f14909g = str6;
        this.f14910h = j;
        this.f14911i = z;
        this.f14912j = z2;
        this.f14913k = uk5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof in5)) {
            return false;
        }
        in5 in5Var = (in5) obj;
        return z14.m12812k(this.f14903a, in5Var.f14903a) && this.f14904b == in5Var.f14904b && z14.m12812k(this.f14905c, in5Var.f14905c) && z14.m12812k(this.f14906d, in5Var.f14906d) && z14.m12812k(this.f14907e, in5Var.f14907e) && z14.m12812k(this.f14908f, in5Var.f14908f) && z14.m12812k(this.f14909g, in5Var.f14909g) && this.f14910h == in5Var.f14910h && this.f14911i == in5Var.f14911i && this.f14912j == in5Var.f14912j && z14.m12812k(this.f14913k, in5Var.f14913k);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c((this.f14904b.hashCode() + (this.f14903a.hashCode() * 31)) * 31, this.f14905c, 31);
        String str = this.f14906d;
        int iM11684c2 = wv8.m11684c((iM11684c + (str == null ? 0 : str.hashCode())) * 31, this.f14907e, 31);
        String str2 = this.f14908f;
        int iHashCode = (iM11684c2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f14909g;
        int iM11683b = wv8.m11683b(wv8.m11683b(tc5.m10161d((iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f14910h), 31, this.f14911i), 31, this.f14912j);
        uk5 uk5Var = this.f14913k;
        return iM11683b + (uk5Var != null ? uk5Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotificationUi(id=");
        sb.append(this.f14903a);
        sb.append(", kind=");
        sb.append(this.f14904b);
        sb.append(", actorName=");
        ml1.m7235w(sb, this.f14905c, ", actorAvatarUrl=", this.f14906d, ", action=");
        ml1.m7235w(sb, this.f14907e, ", preview=", this.f14908f, ", artworkUrl=");
        sb.append(this.f14909g);
        sb.append(", timestamp=");
        sb.append(this.f14910h);
        sb.append(", isRead=");
        sb.append(this.f14911i);
        sb.append(", isBusy=");
        sb.append(this.f14912j);
        sb.append(", error=");
        sb.append(this.f14913k);
        sb.append(")");
        return sb.toString();
    }
}
