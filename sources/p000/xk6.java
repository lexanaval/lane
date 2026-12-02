package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class xk6 {
    public static final wk6 Companion = new wk6();

    /* JADX INFO: renamed from: a */
    public final String f40520a;

    /* JADX INFO: renamed from: b */
    public final long f40521b;

    public /* synthetic */ xk6(long j, int i, String str) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, vk6.f37223a.mo24e());
            throw null;
        }
        this.f40520a = str;
        this.f40521b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xk6)) {
            return false;
        }
        xk6 xk6Var = (xk6) obj;
        return z14.m12812k(this.f40520a, xk6Var.f40520a) && this.f40521b == xk6Var.f40521b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f40521b) + (this.f40520a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f40521b, "PlaylistInviteLinkResponse(url=", this.f40520a, ", expiresAt=");
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
