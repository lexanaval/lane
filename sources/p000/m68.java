package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class m68 {
    public static final l68 Companion = new l68();

    /* JADX INFO: renamed from: a */
    public final String f20945a;

    public /* synthetic */ m68(int i, String str) {
        if (1 == (i & 1)) {
            this.f20945a = str;
        } else {
            s85.m9651F(i, 1, k68.f17373a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m68) && z14.m12812k(this.f20945a, ((m68) obj).f20945a);
    }

    public final int hashCode() {
        return this.f20945a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("SetPlaylistVisibilityRequest(visibility=", this.f20945a, ")");
    }

    public m68(String str) {
        str.getClass();
        this.f20945a = str;
    }
}
