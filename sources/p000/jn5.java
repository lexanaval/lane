package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jn5 {

    /* JADX INFO: renamed from: a */
    public final String f16472a;

    /* JADX INFO: renamed from: b */
    public final long f16473b;

    public jn5(long j, String str) {
        str.getClass();
        this.f16472a = str;
        this.f16473b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jn5)) {
            return false;
        }
        jn5 jn5Var = (jn5) obj;
        return z14.m12812k(this.f16472a, jn5Var.f16472a) && this.f16473b == jn5Var.f16473b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f16473b) + (this.f16472a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f16473b, "OpenAcceptedPlaylist(playlistId=", this.f16472a, ", sessionRevision=");
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
