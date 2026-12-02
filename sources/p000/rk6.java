package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class rk6 {
    public static final qk6 Companion = new qk6();

    /* JADX INFO: renamed from: a */
    public final String f30684a;

    /* JADX INFO: renamed from: b */
    public final boolean f30685b;

    public /* synthetic */ rk6(int i, String str, boolean z) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, pk6.f27410a.mo24e());
            throw null;
        }
        this.f30684a = str;
        if ((i & 2) == 0) {
            this.f30685b = false;
        } else {
            this.f30685b = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rk6)) {
            return false;
        }
        rk6 rk6Var = (rk6) obj;
        return z14.m12812k(this.f30684a, rk6Var.f30684a) && this.f30685b == rk6Var.f30685b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f30685b) + (this.f30684a.hashCode() * 31);
    }

    public final String toString() {
        return "PlaylistInviteFriendsRoute(playlistId=" + this.f30684a + ", finishToPlaylist=" + this.f30685b + ")";
    }

    public rk6(String str, boolean z) {
        str.getClass();
        this.f30684a = str;
        this.f30685b = z;
    }
}
