package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class eq4 {
    public static final dq4 Companion = new dq4();

    /* JADX INFO: renamed from: g */
    public static final byte f8197g = j39.f15649n;

    /* JADX INFO: renamed from: a */
    public final String f8198a;

    /* JADX INFO: renamed from: b */
    public final String f8199b;

    /* JADX INFO: renamed from: c */
    public final long f8200c;

    /* JADX INFO: renamed from: d */
    public final j39 f8201d;

    /* JADX INFO: renamed from: e */
    public final String f8202e;

    /* JADX INFO: renamed from: f */
    public final String f8203f;

    public /* synthetic */ eq4(int i, String str, String str2, long j, j39 j39Var, String str3, String str4) {
        if (15 != (i & 15)) {
            s85.m9651F(i, 15, cq4.f4948a.mo24e());
            throw null;
        }
        this.f8198a = str;
        this.f8199b = str2;
        this.f8200c = j;
        this.f8201d = j39Var;
        if ((i & 16) == 0) {
            this.f8202e = null;
        } else {
            this.f8202e = str3;
        }
        if ((i & 32) == 0) {
            this.f8203f = null;
        } else {
            this.f8203f = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eq4)) {
            return false;
        }
        eq4 eq4Var = (eq4) obj;
        return z14.m12812k(this.f8198a, eq4Var.f8198a) && z14.m12812k(this.f8199b, eq4Var.f8199b) && this.f8200c == eq4Var.f8200c && z14.m12812k(this.f8201d, eq4Var.f8201d) && z14.m12812k(this.f8202e, eq4Var.f8202e) && z14.m12812k(this.f8203f, eq4Var.f8203f);
    }

    public final int hashCode() {
        int iM10161d = tc5.m10161d(wv8.m11684c(this.f8198a.hashCode() * 31, this.f8199b, 31), 31, this.f8200c);
        j39 j39Var = this.f8201d;
        int iHashCode = (iM10161d + (j39Var == null ? 0 : j39Var.hashCode())) * 31;
        String str = this.f8202e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f8203f;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("ListeningHistoryEntry(id=", this.f8198a, ", trackId=", this.f8199b, ", playedAt=");
        sbM7228p.append(this.f8200c);
        sbM7228p.append(", track=");
        sbM7228p.append(this.f8201d);
        ml1.m7235w(sbM7228p, ", playlistId=", this.f8202e, ", albumId=", this.f8203f);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
