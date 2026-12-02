package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class l60 {
    public static final k60 Companion = new k60();

    /* JADX INFO: renamed from: a */
    public final String f19190a;

    /* JADX INFO: renamed from: b */
    public final String f19191b;

    /* JADX INFO: renamed from: c */
    public final String f19192c;

    /* JADX INFO: renamed from: d */
    public final String f19193d;

    /* JADX INFO: renamed from: e */
    public final String f19194e;

    /* JADX INFO: renamed from: f */
    public final String f19195f;

    /* JADX INFO: renamed from: g */
    public final String f19196g;

    public /* synthetic */ l60(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        if (31 != (i & 31)) {
            s85.m9651F(i, 31, j60.f15758a.mo24e());
            throw null;
        }
        this.f19190a = str;
        this.f19191b = str2;
        this.f19192c = str3;
        this.f19193d = str4;
        this.f19194e = str5;
        if ((i & 32) == 0) {
            this.f19195f = null;
        } else {
            this.f19195f = str6;
        }
        if ((i & 64) == 0) {
            this.f19196g = null;
        } else {
            this.f19196g = str7;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l60)) {
            return false;
        }
        l60 l60Var = (l60) obj;
        return z14.m12812k(this.f19190a, l60Var.f19190a) && z14.m12812k(this.f19191b, l60Var.f19191b) && z14.m12812k(this.f19192c, l60Var.f19192c) && z14.m12812k(this.f19193d, l60Var.f19193d) && z14.m12812k(this.f19194e, l60Var.f19194e) && z14.m12812k(this.f19195f, l60Var.f19195f) && z14.m12812k(this.f19196g, l60Var.f19196g);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f19190a.hashCode() * 31, this.f19191b, 31), this.f19192c, 31), this.f19193d, 31), this.f19194e, 31);
        String str = this.f19195f;
        int iHashCode = (iM11684c + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f19196g;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("ArtistSearchTrack(trackId=", this.f19190a, ", title=", this.f19191b, ", coverUrl=");
        ml1.m7235w(sbM7228p, this.f19192c, ", artistsDisplayedName=", this.f19193d, ", platform=");
        ml1.m7235w(sbM7228p, this.f19194e, ", albumId=", this.f19195f, ", albumName=");
        return ov6.m8187o(sbM7228p, this.f19196g, ")");
    }
}
