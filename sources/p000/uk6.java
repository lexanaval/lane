package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class uk6 {
    public static final tk6 Companion = new tk6();

    /* JADX INFO: renamed from: a */
    public final String f35818a;

    /* JADX INFO: renamed from: b */
    public final String f35819b;

    /* JADX INFO: renamed from: c */
    public final String f35820c;

    /* JADX INFO: renamed from: d */
    public final String f35821d;

    /* JADX INFO: renamed from: e */
    public final re9 f35822e;

    /* JADX INFO: renamed from: f */
    public final long f35823f;

    static {
        qe9 qe9Var = re9.Companion;
    }

    public /* synthetic */ uk6(int i, String str, String str2, String str3, String str4, re9 re9Var, long j) {
        if (63 != (i & 63)) {
            s85.m9651F(i, 63, sk6.f32501a.mo24e());
            throw null;
        }
        this.f35818a = str;
        this.f35819b = str2;
        this.f35820c = str3;
        this.f35821d = str4;
        this.f35822e = re9Var;
        this.f35823f = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uk6)) {
            return false;
        }
        uk6 uk6Var = (uk6) obj;
        return z14.m12812k(this.f35818a, uk6Var.f35818a) && z14.m12812k(this.f35819b, uk6Var.f35819b) && z14.m12812k(this.f35820c, uk6Var.f35820c) && z14.m12812k(this.f35821d, uk6Var.f35821d) && z14.m12812k(this.f35822e, uk6Var.f35822e) && this.f35823f == uk6Var.f35823f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f35823f) + ((this.f35822e.hashCode() + wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f35818a.hashCode() * 31, this.f35819b, 31), this.f35820c, 31), this.f35821d, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("PlaylistInviteLinkPreview(invitationId=", this.f35818a, ", playlistId=", this.f35819b, ", playlistName=");
        ml1.m7235w(sbM7228p, this.f35820c, ", playlistCoverUrl=", this.f35821d, ", inviter=");
        sbM7228p.append(this.f35822e);
        sbM7228p.append(", expiresAt=");
        sbM7228p.append(this.f35823f);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
