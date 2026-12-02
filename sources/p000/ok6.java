package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ok6 {

    /* JADX INFO: renamed from: a */
    public final nk6 f25714a;

    /* JADX INFO: renamed from: b */
    public final long f25715b;

    /* JADX INFO: renamed from: c */
    public final boolean f25716c;

    /* JADX INFO: renamed from: d */
    public final uk5 f25717d;

    /* JADX INFO: renamed from: e */
    public final boolean f25718e;

    /* JADX INFO: renamed from: f */
    public final boolean f25719f;

    public ok6(nk6 nk6Var, long j, boolean z, uk5 uk5Var, boolean z2, boolean z3) {
        nk6Var.getClass();
        this.f25714a = nk6Var;
        this.f25715b = j;
        this.f25716c = z;
        this.f25717d = uk5Var;
        this.f25718e = z2;
        this.f25719f = z3;
    }

    /* JADX INFO: renamed from: a */
    public static ok6 m8064a(ok6 ok6Var, boolean z, uk5 uk5Var, boolean z2, int i) {
        nk6 nk6Var = ok6Var.f25714a;
        long j = ok6Var.f25715b;
        if ((i & 4) != 0) {
            z = ok6Var.f25716c;
        }
        boolean z3 = z;
        if ((i & 8) != 0) {
            uk5Var = ok6Var.f25717d;
        }
        uk5 uk5Var2 = uk5Var;
        boolean z4 = (i & 16) != 0 ? ok6Var.f25718e : true;
        if ((i & 32) != 0) {
            z2 = ok6Var.f25719f;
        }
        ok6Var.getClass();
        nk6Var.getClass();
        return new ok6(nk6Var, j, z3, uk5Var2, z4, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ok6)) {
            return false;
        }
        ok6 ok6Var = (ok6) obj;
        return z14.m12812k(this.f25714a, ok6Var.f25714a) && this.f25715b == ok6Var.f25715b && this.f25716c == ok6Var.f25716c && z14.m12812k(this.f25717d, ok6Var.f25717d) && this.f25718e == ok6Var.f25718e && this.f25719f == ok6Var.f25719f;
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(tc5.m10161d(this.f25714a.hashCode() * 31, 31, this.f25715b), 31, this.f25716c);
        uk5 uk5Var = this.f25717d;
        return Boolean.hashCode(this.f25719f) + wv8.m11683b((iM11683b + (uk5Var == null ? 0 : uk5Var.hashCode())) * 31, 31, this.f25718e);
    }

    public final String toString() {
        return "PlaylistInvitationUiState(target=" + this.f25714a + ", sessionRevision=" + this.f25715b + ", isSubmitting=" + this.f25716c + ", error=" + this.f25717d + ", isResolved=" + this.f25718e + ", accepted=" + this.f25719f + ")";
    }
}
