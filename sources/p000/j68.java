package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class j68 {
    public static final i68 Companion = new i68();

    /* JADX INFO: renamed from: a */
    public final boolean f15786a;

    public /* synthetic */ j68(int i, boolean z) {
        if (1 == (i & 1)) {
            this.f15786a = z;
        } else {
            s85.m9651F(i, 1, h68.f12251a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j68) && this.f15786a == ((j68) obj).f15786a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f15786a);
    }

    public final String toString() {
        return "SetPlaylistCollaborationRequest(allowCollaboratorInvites=" + this.f15786a + ")";
    }

    public j68(boolean z) {
        this.f15786a = z;
    }
}
