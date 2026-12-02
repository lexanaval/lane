package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gj6 {

    /* JADX INFO: renamed from: a */
    public final String f11209a;

    /* JADX INFO: renamed from: b */
    public final String f11210b;

    /* JADX INFO: renamed from: c */
    public final String f11211c;

    /* JADX INFO: renamed from: d */
    public final String f11212d;

    /* JADX INFO: renamed from: e */
    public final String f11213e;

    /* JADX INFO: renamed from: f */
    public final String f11214f;

    public gj6(String str, String str2, String str3, String str4, String str5, String str6) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.f11209a = str;
        this.f11210b = str2;
        this.f11211c = str3;
        this.f11212d = str4;
        this.f11213e = str5;
        this.f11214f = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gj6)) {
            return false;
        }
        gj6 gj6Var = (gj6) obj;
        return z14.m12812k(this.f11209a, gj6Var.f11209a) && z14.m12812k(this.f11210b, gj6Var.f11210b) && z14.m12812k(this.f11211c, gj6Var.f11211c) && z14.m12812k(this.f11212d, gj6Var.f11212d) && z14.m12812k(this.f11213e, gj6Var.f11213e) && z14.m12812k(this.f11214f, gj6Var.f11214f);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f11209a.hashCode() * 31, this.f11210b, 31), this.f11211c, 31), this.f11212d, 31), this.f11213e, 31);
        String str = this.f11214f;
        return iM11684c + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("PlaylistDownloadManifestEntity(owner=", this.f11209a, ", platform=", this.f11210b, ", playlistId=");
        ml1.m7235w(sbM7228p, this.f11211c, ", payload=", this.f11212d, ", collectionType=");
        return ml1.m7225m(sbM7228p, this.f11213e, ", albumPayload=", this.f11214f, ")");
    }
}
