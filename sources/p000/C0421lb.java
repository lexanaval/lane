package p000;

/* JADX INFO: renamed from: lb */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0421lb {

    /* JADX INFO: renamed from: a */
    public final String f19475a;

    /* JADX INFO: renamed from: b */
    public final String f19476b;

    /* JADX INFO: renamed from: c */
    public final String f19477c;

    public C0421lb(String str, String str2, String str3) {
        str.getClass();
        this.f19475a = str;
        this.f19476b = str2;
        this.f19477c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0421lb)) {
            return false;
        }
        C0421lb c0421lb = (C0421lb) obj;
        return z14.m12812k(this.f19475a, c0421lb.f19475a) && z14.m12812k(this.f19476b, c0421lb.f19476b) && z14.m12812k(this.f19477c, c0421lb.f19477c);
    }

    public final int hashCode() {
        int iHashCode = this.f19475a.hashCode() * 31;
        String str = this.f19476b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f19477c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return ov6.m8187o(ml1.m7228p("AlbumReleaseDate(year=", this.f19475a, ", day=", this.f19476b, ", month="), this.f19477c, ")");
    }

    public /* synthetic */ C0421lb(int i, String str, String str2) {
        this(str, (String) null, (i & 4) != 0 ? null : str2);
    }
}
