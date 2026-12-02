package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class as6 {

    /* JADX INFO: renamed from: a */
    public final String f1594a;

    /* JADX INFO: renamed from: b */
    public final String f1595b;

    /* JADX INFO: renamed from: c */
    public final int f1596c;

    /* JADX INFO: renamed from: d */
    public final int f1597d;

    /* JADX INFO: renamed from: e */
    public final int f1598e;

    /* JADX INFO: renamed from: f */
    public final int f1599f;

    /* JADX INFO: renamed from: g */
    public final long f1600g;

    /* JADX INFO: renamed from: h */
    public final int f1601h;

    /* JADX INFO: renamed from: i */
    public final int f1602i;

    public as6(String str, String str2, int i, int i2, int i3, int i4, long j, int i5, int i6) {
        str.getClass();
        str2.getClass();
        this.f1594a = str;
        this.f1595b = str2;
        this.f1596c = i;
        this.f1597d = i2;
        this.f1598e = i3;
        this.f1599f = i4;
        this.f1600g = j;
        this.f1601h = i5;
        this.f1602i = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof as6)) {
            return false;
        }
        as6 as6Var = (as6) obj;
        return z14.m12812k(this.f1594a, as6Var.f1594a) && z14.m12812k(this.f1595b, as6Var.f1595b) && this.f1596c == as6Var.f1596c && this.f1597d == as6Var.f1597d && this.f1598e == as6Var.f1598e && this.f1599f == as6Var.f1599f && this.f1600g == as6Var.f1600g && this.f1601h == as6Var.f1601h && this.f1602i == as6Var.f1602i;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1602i) + tc5.m10160c(this.f1601h, tc5.m10161d(tc5.m10160c(this.f1599f, tc5.m10160c(this.f1598e, tc5.m10160c(this.f1597d, tc5.m10160c(this.f1596c, wv8.m11684c(this.f1594a.hashCode() * 31, this.f1595b, 31), 31), 31), 31), 31), 31, this.f1600g), 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("PlaylistTrackPageEntity(userId=", this.f1594a, ", playlistId=", this.f1595b, ", page=");
        sbM7228p.append(this.f1596c);
        sbM7228p.append(", pageSize=");
        sbM7228p.append(this.f1597d);
        sbM7228p.append(", responsePage=");
        sbM7228p.append(this.f1598e);
        sbM7228p.append(", responsePageSize=");
        sbM7228p.append(this.f1599f);
        sbM7228p.append(", totalItems=");
        sbM7228p.append(this.f1600g);
        sbM7228p.append(", totalPages=");
        sbM7228p.append(this.f1601h);
        sbM7228p.append(", itemCount=");
        sbM7228p.append(this.f1602i);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
