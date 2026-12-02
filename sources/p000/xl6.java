package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class xl6 {
    public static final wl6 Companion = new wl6();

    /* JADX INFO: renamed from: a */
    public final String f40556a;

    public /* synthetic */ xl6(int i, String str) {
        if (1 == (i & 1)) {
            this.f40556a = str;
        } else {
            s85.m9651F(i, 1, vl6.f37250a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xl6) && z14.m12812k(this.f40556a, ((xl6) obj).f40556a);
    }

    public final int hashCode() {
        return this.f40556a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("PlaylistParticipantsRoute(playlistId=", this.f40556a, ")");
    }

    public xl6(String str) {
        this.f40556a = str;
    }
}
