package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class zn8 {
    public static final yn8 Companion = new yn8();

    /* JADX INFO: renamed from: a */
    public final String f43656a;

    /* JADX INFO: renamed from: b */
    public final String f43657b;

    public /* synthetic */ zn8(int i, String str, String str2) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, xn8.f40673a.mo24e());
            throw null;
        }
        this.f43656a = str;
        this.f43657b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zn8)) {
            return false;
        }
        zn8 zn8Var = (zn8) obj;
        return z14.m12812k(this.f43656a, zn8Var.f43656a) && z14.m12812k(this.f43657b, zn8Var.f43657b);
    }

    public final int hashCode() {
        return this.f43657b.hashCode() + (this.f43656a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("SuccessfulPlaylistInvitation(userId=", this.f43656a, ", invitationId=", this.f43657b, ")");
    }
}
