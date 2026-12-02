package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class yh6 {
    public static final xh6 Companion = new xh6();

    /* JADX INFO: renamed from: a */
    public final String f41885a;

    /* JADX INFO: renamed from: b */
    public final boolean f41886b;

    public /* synthetic */ yh6(int i, String str, boolean z) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, wh6.f38768a.mo24e());
            throw null;
        }
        this.f41885a = str;
        this.f41886b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yh6)) {
            return false;
        }
        yh6 yh6Var = (yh6) obj;
        return z14.m12812k(this.f41885a, yh6Var.f41885a) && this.f41886b == yh6Var.f41886b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f41886b) + (this.f41885a.hashCode() * 31);
    }

    public final String toString() {
        return "PlaylistCollaborationSettings(playlistId=" + this.f41885a + ", allowCollaboratorInvites=" + this.f41886b + ")";
    }
}
