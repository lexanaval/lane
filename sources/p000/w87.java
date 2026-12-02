package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w87 {

    /* JADX INFO: renamed from: a */
    public final String f38364a;

    /* JADX INFO: renamed from: b */
    public final String f38365b;

    /* JADX INFO: renamed from: c */
    public final String f38366c;

    /* JADX INFO: renamed from: d */
    public final String f38367d;

    /* JADX INFO: renamed from: e */
    public final String f38368e;

    public w87(String str, String str2, String str3, String str4, String str5) {
        tc5.m10180w(str2, str3, str4);
        this.f38364a = str;
        this.f38365b = str2;
        this.f38366c = str3;
        this.f38367d = str4;
        this.f38368e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w87)) {
            return false;
        }
        w87 w87Var = (w87) obj;
        return this.f38364a.equals(w87Var.f38364a) && z14.m12812k(this.f38365b, w87Var.f38365b) && z14.m12812k(this.f38366c, w87Var.f38366c) && z14.m12812k(this.f38367d, w87Var.f38367d) && z14.m12812k(this.f38368e, w87Var.f38368e);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f38364a.hashCode() * 31, this.f38365b, 31), this.f38366c, 31), this.f38367d, 31);
        String str = this.f38368e;
        return iM11684c + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("ProfilePublicPlaylist(playlistId=", this.f38364a, ", name=", this.f38365b, ", imageUrl=");
        ml1.m7235w(sbM7228p, this.f38366c, ", description=", this.f38367d, ", platform=");
        return ov6.m8187o(sbM7228p, this.f38368e, ")");
    }
}
