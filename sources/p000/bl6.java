package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bl6 {

    /* JADX INFO: renamed from: a */
    public final boolean f2917a;

    /* JADX INFO: renamed from: b */
    public final nk6 f2918b;

    /* JADX INFO: renamed from: c */
    public final uk5 f2919c;

    public bl6(nk6 nk6Var, uk5 uk5Var, int i) {
        boolean z = (i & 1) != 0;
        nk6Var = (i & 2) != 0 ? null : nk6Var;
        uk5Var = (i & 4) != 0 ? null : uk5Var;
        this.f2917a = z;
        this.f2918b = nk6Var;
        this.f2919c = uk5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bl6)) {
            return false;
        }
        bl6 bl6Var = (bl6) obj;
        return this.f2917a == bl6Var.f2917a && z14.m12812k(this.f2918b, bl6Var.f2918b) && z14.m12812k(this.f2919c, bl6Var.f2919c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f2917a) * 31;
        nk6 nk6Var = this.f2918b;
        int iHashCode2 = (iHashCode + (nk6Var == null ? 0 : nk6Var.hashCode())) * 31;
        uk5 uk5Var = this.f2919c;
        return iHashCode2 + (uk5Var != null ? uk5Var.hashCode() : 0);
    }

    public final String toString() {
        return "PlaylistInviteLinkUiState(isLoading=" + this.f2917a + ", target=" + this.f2918b + ", error=" + this.f2919c + ")";
    }
}
