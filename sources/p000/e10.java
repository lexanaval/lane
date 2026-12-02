package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e10 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f7000f = 0;

    /* JADX INFO: renamed from: a */
    public final String f7001a;

    /* JADX INFO: renamed from: b */
    public final String f7002b;

    /* JADX INFO: renamed from: c */
    public final boolean f7003c;

    /* JADX INFO: renamed from: d */
    public final c10 f7004d;

    /* JADX INFO: renamed from: e */
    public final String f7005e;

    static {
        b10 b10Var = c10.Companion;
    }

    public e10(String str, String str2, boolean z, c10 c10Var, String str3, int i) {
        str = (i & 1) != 0 ? "" : str;
        str2 = (i & 2) != 0 ? "" : str2;
        z = (i & 4) != 0 ? false : z;
        c10Var = (i & 8) != 0 ? null : c10Var;
        str3 = (i & 16) != 0 ? null : str3;
        str.getClass();
        str2.getClass();
        this.f7001a = str;
        this.f7002b = str2;
        this.f7003c = z;
        this.f7004d = c10Var;
        this.f7005e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e10)) {
            return false;
        }
        e10 e10Var = (e10) obj;
        return this.f7001a.equals(e10Var.f7001a) && this.f7002b.equals(e10Var.f7002b) && this.f7003c == e10Var.f7003c && z14.m12812k(this.f7004d, e10Var.f7004d) && z14.m12812k(this.f7005e, e10Var.f7005e);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(wv8.m11684c(this.f7001a.hashCode() * 31, this.f7002b, 31), 31, this.f7003c);
        c10 c10Var = this.f7004d;
        int iHashCode = (iM11683b + (c10Var == null ? 0 : c10Var.hashCode())) * 31;
        String str = this.f7005e;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("ArtistCatalogSearchUiState(artistId=", this.f7001a, ", query=", this.f7002b, ", isLoading=");
        sbM7228p.append(this.f7003c);
        sbM7228p.append(", result=");
        sbM7228p.append(this.f7004d);
        sbM7228p.append(", errorMessage=");
        return ov6.m8187o(sbM7228p, this.f7005e, ")");
    }
}
