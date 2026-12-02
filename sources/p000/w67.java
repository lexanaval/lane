package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w67 {

    /* JADX INFO: renamed from: a */
    public final String f38296a;

    /* JADX INFO: renamed from: b */
    public final String f38297b;

    /* JADX INFO: renamed from: c */
    public final String f38298c;

    /* JADX INFO: renamed from: d */
    public final String f38299d;

    /* JADX INFO: renamed from: e */
    public final boolean f38300e;

    /* JADX INFO: renamed from: f */
    public final boolean f38301f;

    /* JADX INFO: renamed from: g */
    public final boolean f38302g;

    /* JADX INFO: renamed from: h */
    public final uk5 f38303h;

    public w67(String str, String str2, String str3, String str4, boolean z, boolean z2, boolean z3, uk5 uk5Var) {
        str2.getClass();
        str3.getClass();
        this.f38296a = str;
        this.f38297b = str2;
        this.f38298c = str3;
        this.f38299d = str4;
        this.f38300e = z;
        this.f38301f = z2;
        this.f38302g = z3;
        this.f38303h = uk5Var;
    }

    /* JADX INFO: renamed from: a */
    public static w67 m11397a(w67 w67Var, boolean z, boolean z2, uk5 uk5Var, int i) {
        String str = w67Var.f38296a;
        String str2 = w67Var.f38297b;
        String str3 = w67Var.f38298c;
        String str4 = w67Var.f38299d;
        if ((i & 16) != 0) {
            z = w67Var.f38300e;
        }
        boolean z3 = z;
        boolean z4 = w67Var.f38301f;
        if ((i & 64) != 0) {
            z2 = w67Var.f38302g;
        }
        boolean z5 = z2;
        if ((i & 128) != 0) {
            uk5Var = w67Var.f38303h;
        }
        w67Var.getClass();
        str2.getClass();
        str3.getClass();
        return new w67(str, str2, str3, str4, z3, z4, z5, uk5Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w67)) {
            return false;
        }
        w67 w67Var = (w67) obj;
        return this.f38296a.equals(w67Var.f38296a) && z14.m12812k(this.f38297b, w67Var.f38297b) && z14.m12812k(this.f38298c, w67Var.f38298c) && z14.m12812k(this.f38299d, w67Var.f38299d) && this.f38300e == w67Var.f38300e && this.f38301f == w67Var.f38301f && this.f38302g == w67Var.f38302g && z14.m12812k(this.f38303h, w67Var.f38303h);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(this.f38296a.hashCode() * 31, this.f38297b, 31), this.f38298c, 31);
        String str = this.f38299d;
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11683b((iM11684c + (str == null ? 0 : str.hashCode())) * 31, 31, this.f38300e), 31, this.f38301f), 31, this.f38302g);
        uk5 uk5Var = this.f38303h;
        return iM11683b + (uk5Var != null ? uk5Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("ProfileConnectionUi(laneId=", this.f38296a, ", displayedName=", this.f38297b, ", userName=");
        ml1.m7235w(sbM7228p, this.f38298c, ", avatarUrl=", this.f38299d, ", isFollowing=");
        tc5.m10157B(sbM7228p, this.f38300e, ", isSelf=", this.f38301f, ", followInProgress=");
        sbM7228p.append(this.f38302g);
        sbM7228p.append(", followError=");
        sbM7228p.append(this.f38303h);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
