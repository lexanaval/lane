package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class c40 {
    public static final b40 Companion = new b40();

    /* JADX INFO: renamed from: a */
    public final String f3681a;

    /* JADX INFO: renamed from: b */
    public final String f3682b;

    public /* synthetic */ c40(int i, String str, String str2) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, a40.f133a.mo24e());
            throw null;
        }
        this.f3681a = str;
        this.f3682b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c40)) {
            return false;
        }
        c40 c40Var = (c40) obj;
        return z14.m12812k(this.f3681a, c40Var.f3681a) && z14.m12812k(this.f3682b, c40Var.f3682b);
    }

    public final int hashCode() {
        return this.f3682b.hashCode() + (this.f3681a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("ArtistReleasesRoute(artistId=", this.f3681a, ", artistName=", this.f3682b, ")");
    }

    public c40(String str, String str2) {
        this.f3681a = str;
        this.f3682b = str2;
    }
}
