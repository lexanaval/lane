package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dq1 {

    /* JADX INFO: renamed from: a */
    public final String f6501a;

    /* JADX INFO: renamed from: b */
    public final String f6502b;

    /* JADX INFO: renamed from: c */
    public final b45 f6503c;

    /* JADX INFO: renamed from: d */
    public final boolean f6504d;

    /* JADX INFO: renamed from: e */
    public final String f6505e;

    /* JADX INFO: renamed from: f */
    public final boolean f6506f;

    /* JADX INFO: renamed from: g */
    public final ua3 f6507g;

    public dq1(String str, String str2, b45 b45Var, boolean z, String str3, boolean z2, ua3 ua3Var) {
        this.f6501a = str;
        this.f6502b = str2;
        this.f6503c = b45Var;
        this.f6504d = z;
        this.f6505e = str3;
        this.f6506f = z2;
        this.f6507g = ua3Var;
    }

    /* JADX INFO: renamed from: a */
    public static dq1 m2444a(dq1 dq1Var, String str, String str2, b45 b45Var, boolean z, String str3, boolean z2, ua3 ua3Var, int i) {
        if ((i & 1) != 0) {
            str = dq1Var.f6501a;
        }
        String str4 = str;
        if ((i & 2) != 0) {
            str2 = dq1Var.f6502b;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            b45Var = dq1Var.f6503c;
        }
        b45 b45Var2 = b45Var;
        if ((i & 8) != 0) {
            z = dq1Var.f6504d;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            str3 = dq1Var.f6505e;
        }
        String str6 = str3;
        if ((i & 32) != 0) {
            z2 = dq1Var.f6506f;
        }
        boolean z4 = z2;
        if ((i & 64) != 0) {
            ua3Var = dq1Var.f6507g;
        }
        dq1Var.getClass();
        str4.getClass();
        str5.getClass();
        return new dq1(str4, str5, b45Var2, z3, str6, z4, ua3Var);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m2445b() {
        String str = this.f6501a;
        return !nl8.m7654p0(str) && str.length() <= 40 && this.f6502b.length() <= 180 && !this.f6504d && !this.f6506f && this.f6507g == null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dq1)) {
            return false;
        }
        dq1 dq1Var = (dq1) obj;
        return z14.m12812k(this.f6501a, dq1Var.f6501a) && z14.m12812k(this.f6502b, dq1Var.f6502b) && z14.m12812k(this.f6503c, dq1Var.f6503c) && this.f6504d == dq1Var.f6504d && z14.m12812k(this.f6505e, dq1Var.f6505e) && this.f6506f == dq1Var.f6506f && z14.m12812k(this.f6507g, dq1Var.f6507g);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(this.f6501a.hashCode() * 31, this.f6502b, 31);
        b45 b45Var = this.f6503c;
        int iM11683b = wv8.m11683b((iM11684c + (b45Var == null ? 0 : b45Var.hashCode())) * 31, 31, this.f6504d);
        String str = this.f6505e;
        int iM11683b2 = wv8.m11683b((iM11683b + (str == null ? 0 : str.hashCode())) * 31, 31, this.f6506f);
        ua3 ua3Var = this.f6507g;
        return iM11683b2 + (ua3Var != null ? ua3Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("CreatePlaylistUiState(name=", this.f6501a, ", description=", this.f6502b, ", cover=");
        sbM7228p.append(this.f6503c);
        sbM7228p.append(", isSubmitting=");
        sbM7228p.append(this.f6504d);
        sbM7228p.append(", errorMessage=");
        tc5.m10183z(sbM7228p, this.f6505e, ", isCheckingGifAccess=", this.f6506f, ", gifPaywall=");
        sbM7228p.append(this.f6507g);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public /* synthetic */ dq1() {
        this("", "", null, false, null, false, null);
    }
}
