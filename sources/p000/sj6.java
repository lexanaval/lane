package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sj6 {

    /* JADX INFO: renamed from: a */
    public final String f32473a;

    /* JADX INFO: renamed from: b */
    public final String f32474b;

    /* JADX INFO: renamed from: c */
    public final String f32475c;

    /* JADX INFO: renamed from: d */
    public final String f32476d;

    /* JADX INFO: renamed from: e */
    public final String f32477e;

    /* JADX INFO: renamed from: f */
    public final int f32478f;

    /* JADX INFO: renamed from: g */
    public final String f32479g;

    /* JADX INFO: renamed from: h */
    public final String f32480h;

    public sj6(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        this.f32473a = str;
        this.f32474b = str2;
        this.f32475c = str3;
        this.f32476d = str4;
        this.f32477e = str5;
        this.f32478f = i;
        this.f32479g = str6;
        this.f32480h = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sj6)) {
            return false;
        }
        sj6 sj6Var = (sj6) obj;
        return z14.m12812k(this.f32473a, sj6Var.f32473a) && z14.m12812k(this.f32474b, sj6Var.f32474b) && z14.m12812k(this.f32475c, sj6Var.f32475c) && z14.m12812k(this.f32476d, sj6Var.f32476d) && z14.m12812k(this.f32477e, sj6Var.f32477e) && this.f32478f == sj6Var.f32478f && z14.m12812k(this.f32479g, sj6Var.f32479g) && z14.m12812k(this.f32480h, sj6Var.f32480h);
    }

    public final int hashCode() {
        return this.f32480h.hashCode() + wv8.m11684c(tc5.m10160c(this.f32478f, wv8.m11684c(wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f32473a.hashCode() * 31, this.f32474b, 31), this.f32475c, 31), this.f32476d, 31), this.f32477e, 31), 31), this.f32479g, 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("PlaylistDownloadTrackEntity(owner=", this.f32473a, ", collectionPlatform=", this.f32474b, ", playlistId=");
        ml1.m7235w(sbM7228p, this.f32475c, ", platform=", this.f32476d, ", songId=");
        sbM7228p.append(this.f32477e);
        sbM7228p.append(", position=");
        sbM7228p.append(this.f32478f);
        sbM7228p.append(", payload=");
        return ml1.m7225m(sbM7228p, this.f32479g, ", collectionType=", this.f32480h, ")");
    }
}
