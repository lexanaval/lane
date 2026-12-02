package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bs6 {

    /* JADX INFO: renamed from: a */
    public final String f3199a;

    /* JADX INFO: renamed from: b */
    public final String f3200b;

    /* JADX INFO: renamed from: c */
    public final int f3201c;

    /* JADX INFO: renamed from: d */
    public final int f3202d;

    /* JADX INFO: renamed from: e */
    public final int f3203e;

    /* JADX INFO: renamed from: f */
    public final String f3204f;

    /* JADX INFO: renamed from: g */
    public final String f3205g;

    /* JADX INFO: renamed from: h */
    public final String f3206h;

    public bs6(String str, String str2, int i, int i2, int i3, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.f3199a = str;
        this.f3200b = str2;
        this.f3201c = i;
        this.f3202d = i2;
        this.f3203e = i3;
        this.f3204f = str3;
        this.f3205g = str4;
        this.f3206h = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bs6)) {
            return false;
        }
        bs6 bs6Var = (bs6) obj;
        return z14.m12812k(this.f3199a, bs6Var.f3199a) && z14.m12812k(this.f3200b, bs6Var.f3200b) && this.f3201c == bs6Var.f3201c && this.f3202d == bs6Var.f3202d && this.f3203e == bs6Var.f3203e && z14.m12812k(this.f3204f, bs6Var.f3204f) && z14.m12812k(this.f3205g, bs6Var.f3205g) && this.f3206h.equals(bs6Var.f3206h);
    }

    public final int hashCode() {
        return this.f3206h.hashCode() + wv8.m11684c(wv8.m11684c(tc5.m10160c(this.f3203e, tc5.m10160c(this.f3202d, tc5.m10160c(this.f3201c, wv8.m11684c(this.f3199a.hashCode() * 31, this.f3200b, 31), 31), 31), 31), this.f3204f, 31), this.f3205g, 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("PlaylistTrackPageItemEntity(userId=", this.f3199a, ", playlistId=", this.f3200b, ", page=");
        sbM7228p.append(this.f3201c);
        sbM7228p.append(", pageSize=");
        sbM7228p.append(this.f3202d);
        sbM7228p.append(", position=");
        sbM7228p.append(this.f3203e);
        sbM7228p.append(", platform=");
        sbM7228p.append(this.f3204f);
        sbM7228p.append(", songId=");
        return ml1.m7225m(sbM7228p, this.f3205g, ", trackPayload=", this.f3206h, ")");
    }
}
