package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class zo6 {
    public static final yo6 Companion = new yo6();

    /* JADX INFO: renamed from: a */
    public final String f43686a;

    /* JADX INFO: renamed from: b */
    public final String f43687b;

    /* JADX INFO: renamed from: c */
    public final String f43688c;

    /* JADX INFO: renamed from: d */
    public final String f43689d;

    public /* synthetic */ zo6(int i, String str, String str2, String str3, String str4) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, xo6.f40708a.mo24e());
            throw null;
        }
        this.f43686a = str;
        if ((i & 2) == 0) {
            this.f43687b = null;
        } else {
            this.f43687b = str2;
        }
        if ((i & 4) == 0) {
            this.f43688c = null;
        } else {
            this.f43688c = str3;
        }
        if ((i & 8) == 0) {
            this.f43689d = null;
        } else {
            this.f43689d = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zo6)) {
            return false;
        }
        zo6 zo6Var = (zo6) obj;
        return z14.m12812k(this.f43686a, zo6Var.f43686a) && z14.m12812k(this.f43687b, zo6Var.f43687b) && z14.m12812k(this.f43688c, zo6Var.f43688c) && z14.m12812k(this.f43689d, zo6Var.f43689d);
    }

    public final int hashCode() {
        int iHashCode = this.f43686a.hashCode() * 31;
        String str = this.f43687b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f43688c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f43689d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return ml1.m7225m(ml1.m7228p("PlaylistRoute(playlistId=", this.f43686a, ", platform=", this.f43687b, ", recommendationToken="), this.f43688c, ", recommendationOwnerKey=", this.f43689d, ")");
    }

    public zo6(String str, String str2, String str3, String str4) {
        str.getClass();
        this.f43686a = str;
        this.f43687b = str2;
        this.f43688c = str3;
        this.f43689d = str4;
    }
}
