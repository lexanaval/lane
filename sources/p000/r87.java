package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class r87 {
    public static final q87 Companion = new q87();

    /* JADX INFO: renamed from: a */
    public final String f30134a;

    /* JADX INFO: renamed from: b */
    public final String f30135b;

    /* JADX INFO: renamed from: c */
    public final String f30136c;

    /* JADX INFO: renamed from: d */
    public final String f30137d;

    /* JADX INFO: renamed from: e */
    public final String f30138e;

    /* JADX INFO: renamed from: f */
    public final String f30139f;

    public /* synthetic */ r87(int i, String str, String str2, String str3, String str4, String str5, String str6) {
        if ((i & 1) == 0) {
            this.f30134a = null;
        } else {
            this.f30134a = str;
        }
        if ((i & 2) == 0) {
            this.f30135b = "";
        } else {
            this.f30135b = str2;
        }
        if ((i & 4) == 0) {
            this.f30136c = "";
        } else {
            this.f30136c = str3;
        }
        if ((i & 8) == 0) {
            this.f30137d = "";
        } else {
            this.f30137d = str4;
        }
        if ((i & 16) == 0) {
            this.f30138e = "PLAYLIST";
        } else {
            this.f30138e = str5;
        }
        if ((i & 32) == 0) {
            this.f30139f = null;
        } else {
            this.f30139f = str6;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r87)) {
            return false;
        }
        r87 r87Var = (r87) obj;
        return z14.m12812k(this.f30134a, r87Var.f30134a) && z14.m12812k(this.f30135b, r87Var.f30135b) && z14.m12812k(this.f30136c, r87Var.f30136c) && z14.m12812k(this.f30137d, r87Var.f30137d) && z14.m12812k(this.f30138e, r87Var.f30138e) && z14.m12812k(this.f30139f, r87Var.f30139f);
    }

    public final int hashCode() {
        String str = this.f30134a;
        int iM11684c = wv8.m11684c(wv8.m11684c(wv8.m11684c(wv8.m11684c((str == null ? 0 : str.hashCode()) * 31, this.f30135b, 31), this.f30136c, 31), this.f30137d, 31), this.f30138e, 31);
        String str2 = this.f30139f;
        return iM11684c + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("ProfilePlaylist(playlistId=", this.f30134a, ", playlistImageUrl=", this.f30135b, ", playlistName=");
        ml1.m7235w(sbM7228p, this.f30136c, ", playlistDescription=", this.f30137d, ", kind=");
        return ml1.m7225m(sbM7228p, this.f30138e, ", platform=", this.f30139f, ")");
    }
}
