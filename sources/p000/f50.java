package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class f50 {
    public static final e50 Companion = new e50();

    /* JADX INFO: renamed from: a */
    public final String f8830a;

    /* JADX INFO: renamed from: b */
    public final String f8831b;

    /* JADX INFO: renamed from: c */
    public final String f8832c;

    public /* synthetic */ f50(int i, String str, String str2, String str3) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, d50.f5523a.mo24e());
            throw null;
        }
        this.f8830a = str;
        if ((i & 2) == 0) {
            this.f8831b = null;
        } else {
            this.f8831b = str2;
        }
        if ((i & 4) == 0) {
            this.f8832c = null;
        } else {
            this.f8832c = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f50)) {
            return false;
        }
        f50 f50Var = (f50) obj;
        return z14.m12812k(this.f8830a, f50Var.f8830a) && z14.m12812k(this.f8831b, f50Var.f8831b) && z14.m12812k(this.f8832c, f50Var.f8832c);
    }

    public final int hashCode() {
        int iHashCode = this.f8830a.hashCode() * 31;
        String str = this.f8831b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f8832c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return ov6.m8187o(ml1.m7228p("ArtistRoute(artistId=", this.f8830a, ", recommendationToken=", this.f8831b, ", recommendationOwnerKey="), this.f8832c, ")");
    }

    public f50(String str, String str2, String str3) {
        str.getClass();
        this.f8830a = str;
        this.f8831b = str2;
        this.f8832c = str3;
    }
}
