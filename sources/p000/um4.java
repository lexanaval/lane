package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class um4 {

    /* JADX INFO: renamed from: a */
    public final uk4 f35875a;

    /* JADX INFO: renamed from: b */
    public final String f35876b;

    /* JADX INFO: renamed from: c */
    public final String f35877c;

    /* JADX INFO: renamed from: d */
    public final String f35878d;

    /* JADX INFO: renamed from: e */
    public final String f35879e;

    /* JADX INFO: renamed from: f */
    public final Long f35880f;

    /* JADX INFO: renamed from: g */
    public final Long f35881g;

    /* JADX INFO: renamed from: h */
    public final String f35882h;

    /* JADX INFO: renamed from: i */
    public final Long f35883i;

    public um4(uk4 uk4Var, String str, String str2, String str3, String str4, Long l, Long l2, String str5, Long l3) {
        str.getClass();
        str2.getClass();
        this.f35875a = uk4Var;
        this.f35876b = str;
        this.f35877c = str2;
        this.f35878d = str3;
        this.f35879e = str4;
        this.f35880f = l;
        this.f35881g = l2;
        this.f35882h = str5;
        this.f35883i = l3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof um4)) {
            return false;
        }
        um4 um4Var = (um4) obj;
        return this.f35875a == um4Var.f35875a && z14.m12812k(this.f35876b, um4Var.f35876b) && z14.m12812k(this.f35877c, um4Var.f35877c) && z14.m12812k(this.f35878d, um4Var.f35878d) && z14.m12812k(this.f35879e, um4Var.f35879e) && z14.m12812k(this.f35880f, um4Var.f35880f) && z14.m12812k(this.f35881g, um4Var.f35881g) && z14.m12812k(this.f35882h, um4Var.f35882h) && z14.m12812k(this.f35883i, um4Var.f35883i);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(this.f35875a.hashCode() * 31, this.f35876b, 31), this.f35877c, 31);
        String str = this.f35878d;
        int iHashCode = (iM11684c + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f35879e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.f35880f;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.f35881g;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str3 = this.f35882h;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l3 = this.f35883i;
        return iHashCode5 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibraryUiItem(kind=");
        sb.append(this.f35875a);
        sb.append(", id=");
        sb.append(this.f35876b);
        sb.append(", name=");
        ml1.m7235w(sb, this.f35877c, ", imageUrl=", this.f35878d, ", platform=");
        sb.append(this.f35879e);
        sb.append(", pinnedAt=");
        sb.append(this.f35880f);
        sb.append(", addedAt=");
        sb.append(this.f35881g);
        sb.append(", authorName=");
        sb.append(this.f35882h);
        sb.append(", lastPlayedAt=");
        sb.append(this.f35883i);
        sb.append(")");
        return sb.toString();
    }
}
