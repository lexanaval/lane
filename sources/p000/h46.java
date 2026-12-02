package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class h46 {
    public static final g46 Companion = new g46();

    /* JADX INFO: renamed from: a */
    public final String f12164a;

    /* JADX INFO: renamed from: b */
    public final String f12165b;

    /* JADX INFO: renamed from: c */
    public final String f12166c;

    /* JADX INFO: renamed from: d */
    public final String f12167d;

    /* JADX INFO: renamed from: e */
    public final String f12168e;

    public /* synthetic */ h46(int i, String str, String str2, String str3, String str4, String str5) {
        if (31 != (i & 31)) {
            s85.m9651F(i, 31, f46.f8800a.mo24e());
            throw null;
        }
        this.f12164a = str;
        this.f12165b = str2;
        this.f12166c = str3;
        this.f12167d = str4;
        this.f12168e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h46)) {
            return false;
        }
        h46 h46Var = (h46) obj;
        return z14.m12812k(this.f12164a, h46Var.f12164a) && z14.m12812k(this.f12165b, h46Var.f12165b) && z14.m12812k(this.f12166c, h46Var.f12166c) && z14.m12812k(this.f12167d, h46Var.f12167d) && z14.m12812k(this.f12168e, h46Var.f12168e);
    }

    public final int hashCode() {
        int iHashCode = this.f12164a.hashCode() * 31;
        String str = this.f12165b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f12166c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f12167d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f12168e;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("PlatformImportTrackPreview(songId=", this.f12164a, ", coverUrl=", this.f12165b, ", title=");
        ml1.m7235w(sbM7228p, this.f12166c, ", artistsDisplayedName=", this.f12167d, ", platform=");
        return ov6.m8187o(sbM7228p, this.f12168e, ")");
    }
}
