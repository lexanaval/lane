package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nk6 {

    /* JADX INFO: renamed from: a */
    public final String f23997a;

    /* JADX INFO: renamed from: b */
    public final String f23998b;

    /* JADX INFO: renamed from: c */
    public final String f23999c;

    /* JADX INFO: renamed from: d */
    public final String f24000d;

    /* JADX INFO: renamed from: e */
    public final C0419l9 f24001e;

    /* JADX INFO: renamed from: f */
    public final boolean f24002f;

    public nk6(String str, String str2, String str3, String str4, C0419l9 c0419l9, boolean z) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        c0419l9.getClass();
        this.f23997a = str;
        this.f23998b = str2;
        this.f23999c = str3;
        this.f24000d = str4;
        this.f24001e = c0419l9;
        this.f24002f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nk6)) {
            return false;
        }
        nk6 nk6Var = (nk6) obj;
        return z14.m12812k(this.f23997a, nk6Var.f23997a) && z14.m12812k(this.f23998b, nk6Var.f23998b) && z14.m12812k(this.f23999c, nk6Var.f23999c) && z14.m12812k(this.f24000d, nk6Var.f24000d) && z14.m12812k(this.f24001e, nk6Var.f24001e) && this.f24002f == nk6Var.f24002f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f24002f) + ((this.f24001e.hashCode() + wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f23997a.hashCode() * 31, this.f23998b, 31), this.f23999c, 31), this.f24000d, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("PlaylistInvitationTarget(invitationId=", this.f23997a, ", playlistId=", this.f23998b, ", playlistName=");
        ml1.m7235w(sbM7228p, this.f23999c, ", playlistCoverUrl=", this.f24000d, ", actorInfo=");
        sbM7228p.append(this.f24001e);
        sbM7228p.append(", fromLink=");
        sbM7228p.append(this.f24002f);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
