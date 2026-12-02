package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class rg3 {
    public static final qg3 Companion = new qg3();

    /* JADX INFO: renamed from: a */
    public final String f30434a;

    /* JADX INFO: renamed from: b */
    public final String f30435b;

    /* JADX INFO: renamed from: c */
    public final String f30436c;

    /* JADX INFO: renamed from: d */
    public final String f30437d;

    /* JADX INFO: renamed from: e */
    public final String f30438e;

    /* JADX INFO: renamed from: f */
    public final String f30439f;

    /* JADX INFO: renamed from: g */
    public final String f30440g;

    /* JADX INFO: renamed from: h */
    public final Integer f30441h;

    /* JADX INFO: renamed from: i */
    public final String f30442i;

    /* JADX INFO: renamed from: j */
    public final String f30443j;

    /* JADX INFO: renamed from: k */
    public final ug3 f30444k;

    /* JADX INFO: renamed from: l */
    public final Long f30445l;

    /* JADX INFO: renamed from: m */
    public final String f30446m;

    /* JADX INFO: renamed from: n */
    public final String f30447n;

    /* JADX INFO: renamed from: o */
    public final String f30448o;

    /* JADX INFO: renamed from: p */
    public final ri7 f30449p;

    static {
        qi7 qi7Var = ri7.Companion;
    }

    public /* synthetic */ rg3(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, String str8, String str9, ug3 ug3Var, Long l, String str10, String str11, String str12, ri7 ri7Var) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, pg3.f27247a.mo24e());
            throw null;
        }
        this.f30434a = str;
        this.f30435b = str2;
        this.f30436c = str3;
        if ((i & 8) == 0) {
            this.f30437d = "";
        } else {
            this.f30437d = str4;
        }
        if ((i & 16) == 0) {
            this.f30438e = null;
        } else {
            this.f30438e = str5;
        }
        if ((i & 32) == 0) {
            this.f30439f = null;
        } else {
            this.f30439f = str6;
        }
        if ((i & 64) == 0) {
            this.f30440g = null;
        } else {
            this.f30440g = str7;
        }
        if ((i & 128) == 0) {
            this.f30441h = null;
        } else {
            this.f30441h = num;
        }
        if ((i & 256) == 0) {
            this.f30442i = null;
        } else {
            this.f30442i = str8;
        }
        if ((i & 512) == 0) {
            this.f30443j = null;
        } else {
            this.f30443j = str9;
        }
        if ((i & 1024) == 0) {
            this.f30444k = null;
        } else {
            this.f30444k = ug3Var;
        }
        if ((i & 2048) == 0) {
            this.f30445l = null;
        } else {
            this.f30445l = l;
        }
        if ((i & 4096) == 0) {
            this.f30446m = null;
        } else {
            this.f30446m = str10;
        }
        if ((i & 8192) == 0) {
            this.f30447n = null;
        } else {
            this.f30447n = str11;
        }
        if ((i & 16384) == 0) {
            this.f30448o = null;
        } else {
            this.f30448o = str12;
        }
        if ((i & 32768) == 0) {
            this.f30449p = null;
        } else {
            this.f30449p = ri7Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rg3)) {
            return false;
        }
        rg3 rg3Var = (rg3) obj;
        return z14.m12812k(this.f30434a, rg3Var.f30434a) && z14.m12812k(this.f30435b, rg3Var.f30435b) && z14.m12812k(this.f30436c, rg3Var.f30436c) && z14.m12812k(this.f30437d, rg3Var.f30437d) && z14.m12812k(this.f30438e, rg3Var.f30438e) && z14.m12812k(this.f30439f, rg3Var.f30439f) && z14.m12812k(this.f30440g, rg3Var.f30440g) && z14.m12812k(this.f30441h, rg3Var.f30441h) && z14.m12812k(this.f30442i, rg3Var.f30442i) && z14.m12812k(this.f30443j, rg3Var.f30443j) && z14.m12812k(this.f30444k, rg3Var.f30444k) && z14.m12812k(this.f30445l, rg3Var.f30445l) && z14.m12812k(this.f30446m, rg3Var.f30446m) && z14.m12812k(this.f30447n, rg3Var.f30447n) && z14.m12812k(this.f30448o, rg3Var.f30448o) && z14.m12812k(this.f30449p, rg3Var.f30449p);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f30434a.hashCode() * 31, this.f30435b, 31), this.f30436c, 31), this.f30437d, 31);
        String str = this.f30438e;
        int iHashCode = (iM11684c + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f30439f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f30440g;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f30441h;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.f30442i;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f30443j;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ug3 ug3Var = this.f30444k;
        int iHashCode7 = (iHashCode6 + (ug3Var == null ? 0 : ug3Var.hashCode())) * 31;
        Long l = this.f30445l;
        int iHashCode8 = (iHashCode7 + (l == null ? 0 : l.hashCode())) * 31;
        String str6 = this.f30446m;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f30447n;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f30448o;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        ri7 ri7Var = this.f30449p;
        return iHashCode11 + (ri7Var != null ? ri7Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("HomeFeedCard(id=", this.f30434a, ", kind=", this.f30435b, ", title=");
        ml1.m7235w(sbM7228p, this.f30436c, ", imageUrl=", this.f30437d, ", subtitle=");
        ml1.m7235w(sbM7228p, this.f30438e, ", platform=", this.f30439f, ", authorName=");
        sbM7228p.append(this.f30440g);
        sbM7228p.append(", tracksCount=");
        sbM7228p.append(this.f30441h);
        sbM7228p.append(", variant=");
        ml1.m7235w(sbM7228p, this.f30442i, ", releaseType=", this.f30443j, ", source=");
        sbM7228p.append(this.f30444k);
        sbM7228p.append(", lastPlayedAt=");
        sbM7228p.append(this.f30445l);
        sbM7228p.append(", actionUrl=");
        ml1.m7235w(sbM7228p, this.f30446m, ", backgroundColor=", this.f30447n, ", buttonText=");
        sbM7228p.append(this.f30448o);
        sbM7228p.append(", tracking=");
        sbM7228p.append(this.f30449p);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
