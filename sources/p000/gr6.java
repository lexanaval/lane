package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gr6 {

    /* JADX INFO: renamed from: a */
    public final String f11689a;

    /* JADX INFO: renamed from: b */
    public final jk4 f11690b;

    /* JADX INFO: renamed from: c */
    public final boolean f11691c;

    static {
        ik4 ik4Var = jk4.Companion;
    }

    public gr6(jk4 jk4Var, String str, boolean z) {
        str.getClass();
        this.f11689a = str;
        this.f11690b = jk4Var;
        this.f11691c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gr6)) {
            return false;
        }
        gr6 gr6Var = (gr6) obj;
        return z14.m12812k(this.f11689a, gr6Var.f11689a) && this.f11690b.equals(gr6Var.f11690b) && this.f11691c == gr6Var.f11691c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f11691c) + ((this.f11690b.hashCode() + (this.f11689a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaylistTrackDestination(playlistId=");
        sb.append(this.f11689a);
        sb.append(", collection=");
        sb.append(this.f11690b);
        sb.append(", containsTrack=");
        return tc5.m10174q(sb, this.f11691c, ")");
    }
}
