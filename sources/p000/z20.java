package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class z20 {
    public static final y20 Companion = new y20();

    /* JADX INFO: renamed from: a */
    public final String f42729a;

    /* JADX INFO: renamed from: b */
    public final String f42730b;

    public /* synthetic */ z20(int i, String str, String str2) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, x20.f39603a.mo24e());
            throw null;
        }
        this.f42729a = str;
        this.f42730b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z20)) {
            return false;
        }
        z20 z20Var = (z20) obj;
        return z14.m12812k(this.f42729a, z20Var.f42729a) && z14.m12812k(this.f42730b, z20Var.f42730b);
    }

    public final int hashCode() {
        return this.f42730b.hashCode() + (this.f42729a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("ArtistRecentTracksRoute(artistId=", this.f42729a, ", artistName=", this.f42730b, ")");
    }

    public z20(String str, String str2) {
        this.f42729a = str;
        this.f42730b = str2;
    }
}
