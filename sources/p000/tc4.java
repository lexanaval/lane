package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class tc4 {
    public static final sc4 Companion = new sc4();

    /* JADX INFO: renamed from: a */
    public final String f33699a;

    /* JADX INFO: renamed from: b */
    public final String f33700b;

    /* JADX INFO: renamed from: c */
    public final String f33701c;

    /* JADX INFO: renamed from: d */
    public final String f33702d;

    /* JADX INFO: renamed from: e */
    public final String f33703e;

    /* JADX INFO: renamed from: f */
    public final String f33704f;

    /* JADX INFO: renamed from: g */
    public final String f33705g;

    /* JADX INFO: renamed from: h */
    public final String f33706h;

    /* JADX INFO: renamed from: i */
    public final String f33707i;

    /* JADX INFO: renamed from: j */
    public final String f33708j;

    public /* synthetic */ tc4(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, rc4.f30293a.mo24e());
            throw null;
        }
        this.f33699a = str;
        this.f33700b = str2;
        if ((i & 4) == 0) {
            this.f33701c = null;
        } else {
            this.f33701c = str3;
        }
        if ((i & 8) == 0) {
            this.f33702d = null;
        } else {
            this.f33702d = str4;
        }
        if ((i & 16) == 0) {
            this.f33703e = null;
        } else {
            this.f33703e = str5;
        }
        if ((i & 32) == 0) {
            this.f33704f = null;
        } else {
            this.f33704f = str6;
        }
        if ((i & 64) == 0) {
            this.f33705g = "";
        } else {
            this.f33705g = str7;
        }
        if ((i & 128) == 0) {
            this.f33706h = "";
        } else {
            this.f33706h = str8;
        }
        if ((i & 256) == 0) {
            this.f33707i = "";
        } else {
            this.f33707i = str9;
        }
        if ((i & 512) == 0) {
            this.f33708j = "";
        } else {
            this.f33708j = str10;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tc4)) {
            return false;
        }
        tc4 tc4Var = (tc4) obj;
        return z14.m12812k(this.f33699a, tc4Var.f33699a) && z14.m12812k(this.f33700b, tc4Var.f33700b) && z14.m12812k(this.f33701c, tc4Var.f33701c) && z14.m12812k(this.f33702d, tc4Var.f33702d) && z14.m12812k(this.f33703e, tc4Var.f33703e) && z14.m12812k(this.f33704f, tc4Var.f33704f) && z14.m12812k(this.f33705g, tc4Var.f33705g) && z14.m12812k(this.f33706h, tc4Var.f33706h) && z14.m12812k(this.f33707i, tc4Var.f33707i) && z14.m12812k(this.f33708j, tc4Var.f33708j);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(this.f33699a.hashCode() * 31, this.f33700b, 31);
        String str = this.f33701c;
        int iHashCode = (iM11684c + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f33702d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f33703e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f33704f;
        return this.f33708j.hashCode() + wv8.m11684c(wv8.m11684c(wv8.m11684c((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31, this.f33705g, 31), this.f33706h, 31), this.f33707i, 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("LaneOpenShareItem(shareContentType=", this.f33699a, ", shareItemId=", this.f33700b, ", trackName=");
        ml1.m7235w(sbM7228p, this.f33701c, ", albumName=", this.f33702d, ", playlistName=");
        ml1.m7235w(sbM7228p, this.f33703e, ", artistName=", this.f33704f, ", shareCoverUrl=");
        ml1.m7235w(sbM7228p, this.f33705g, ", userName=", this.f33706h, ", userId=");
        return ml1.m7225m(sbM7228p, this.f33707i, ", userAvatarUrl=", this.f33708j, ")");
    }
}
