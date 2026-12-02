package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fm2 {

    /* JADX INFO: renamed from: a */
    public final jk4 f9582a;

    /* JADX INFO: renamed from: b */
    public final String f9583b;

    /* JADX INFO: renamed from: c */
    public final String f9584c;

    /* JADX INFO: renamed from: d */
    public final b45 f9585d;

    /* JADX INFO: renamed from: e */
    public final boolean f9586e;

    /* JADX INFO: renamed from: f */
    public final String f9587f;

    /* JADX INFO: renamed from: g */
    public final jk4 f9588g;

    /* JADX INFO: renamed from: h */
    public final boolean f9589h;

    /* JADX INFO: renamed from: i */
    public final ua3 f9590i;

    static {
        ik4 ik4Var = jk4.Companion;
    }

    public /* synthetic */ fm2(jk4 jk4Var, String str, String str2, int i) {
        this((i & 1) != 0 ? null : jk4Var, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, null, false, null, null, false, null);
    }

    /* JADX INFO: renamed from: a */
    public static fm2 m3578a(fm2 fm2Var, String str, String str2, b45 b45Var, boolean z, String str3, jk4 jk4Var, boolean z2, ua3 ua3Var, int i) {
        String str4 = str;
        jk4 jk4Var2 = fm2Var.f9582a;
        if ((i & 2) != 0) {
            str4 = fm2Var.f9583b;
        }
        if ((i & 4) != 0) {
            str2 = fm2Var.f9584c;
        }
        if ((i & 8) != 0) {
            b45Var = fm2Var.f9585d;
        }
        if ((i & 16) != 0) {
            z = fm2Var.f9586e;
        }
        if ((i & 32) != 0) {
            str3 = fm2Var.f9587f;
        }
        if ((i & 64) != 0) {
            jk4Var = fm2Var.f9588g;
        }
        if ((i & 128) != 0) {
            z2 = fm2Var.f9589h;
        }
        if ((i & 256) != 0) {
            ua3Var = fm2Var.f9590i;
        }
        ua3 ua3Var2 = ua3Var;
        fm2Var.getClass();
        str4.getClass();
        str2.getClass();
        boolean z3 = z2;
        jk4 jk4Var3 = jk4Var;
        String str5 = str3;
        boolean z4 = z;
        b45 b45Var2 = b45Var;
        return new fm2(jk4Var2, str4, str2, b45Var2, z4, str5, jk4Var3, z3, ua3Var2);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m3579b() {
        gk4 gk4Var;
        String str;
        jk4 jk4Var = this.f9582a;
        if (jk4Var == null || (gk4Var = jk4Var.f16366p) == null || !gk4Var.f11326d || (str = jk4Var.f16351a) == null || nl8.m7654p0(str)) {
            return false;
        }
        String str2 = this.f9583b;
        return !nl8.m7654p0(str2) && str2.length() <= 40 && this.f9584c.length() <= 180 && !this.f9586e && !this.f9589h && this.f9590i == null && this.f9588g == null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fm2)) {
            return false;
        }
        fm2 fm2Var = (fm2) obj;
        return z14.m12812k(this.f9582a, fm2Var.f9582a) && z14.m12812k(this.f9583b, fm2Var.f9583b) && z14.m12812k(this.f9584c, fm2Var.f9584c) && z14.m12812k(this.f9585d, fm2Var.f9585d) && this.f9586e == fm2Var.f9586e && z14.m12812k(this.f9587f, fm2Var.f9587f) && z14.m12812k(this.f9588g, fm2Var.f9588g) && this.f9589h == fm2Var.f9589h && z14.m12812k(this.f9590i, fm2Var.f9590i);
    }

    public final int hashCode() {
        jk4 jk4Var = this.f9582a;
        int iM11684c = wv8.m11684c(wv8.m11684c((jk4Var == null ? 0 : jk4Var.hashCode()) * 31, this.f9583b, 31), this.f9584c, 31);
        b45 b45Var = this.f9585d;
        int iM11683b = wv8.m11683b((iM11684c + (b45Var == null ? 0 : b45Var.hashCode())) * 31, 31, this.f9586e);
        String str = this.f9587f;
        int iHashCode = (iM11683b + (str == null ? 0 : str.hashCode())) * 31;
        jk4 jk4Var2 = this.f9588g;
        int iM11683b2 = wv8.m11683b((iHashCode + (jk4Var2 == null ? 0 : jk4Var2.hashCode())) * 31, 31, this.f9589h);
        ua3 ua3Var = this.f9590i;
        return iM11683b2 + (ua3Var != null ? ua3Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EditPlaylistUiState(collection=");
        sb.append(this.f9582a);
        sb.append(", name=");
        sb.append(this.f9583b);
        sb.append(", description=");
        sb.append(this.f9584c);
        sb.append(", cover=");
        sb.append(this.f9585d);
        sb.append(", isSubmitting=");
        tc5.m10156A(sb, this.f9586e, ", errorMessage=", this.f9587f, ", updatedCollection=");
        sb.append(this.f9588g);
        sb.append(", isCheckingGifAccess=");
        sb.append(this.f9589h);
        sb.append(", gifPaywall=");
        sb.append(this.f9590i);
        sb.append(")");
        return sb.toString();
    }

    public fm2(jk4 jk4Var, String str, String str2, b45 b45Var, boolean z, String str3, jk4 jk4Var2, boolean z2, ua3 ua3Var) {
        str.getClass();
        str2.getClass();
        this.f9582a = jk4Var;
        this.f9583b = str;
        this.f9584c = str2;
        this.f9585d = b45Var;
        this.f9586e = z;
        this.f9587f = str3;
        this.f9588g = jk4Var2;
        this.f9589h = z2;
        this.f9590i = ua3Var;
    }
}
