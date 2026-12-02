package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n19 {

    /* JADX INFO: renamed from: g */
    public static final byte f23124g = pd4.f27137q;

    /* JADX INFO: renamed from: a */
    public final pd4 f23125a;

    /* JADX INFO: renamed from: b */
    public final yd1 f23126b;

    /* JADX INFO: renamed from: c */
    public final String f23127c;

    /* JADX INFO: renamed from: d */
    public final boolean f23128d;

    /* JADX INFO: renamed from: e */
    public final String f23129e;

    /* JADX INFO: renamed from: f */
    public final boolean f23130f;

    public n19(pd4 pd4Var, yd1 yd1Var, String str, boolean z, String str2, boolean z2) {
        this.f23125a = pd4Var;
        this.f23126b = yd1Var;
        this.f23127c = str;
        this.f23128d = z;
        this.f23129e = str2;
        this.f23130f = z2;
    }

    /* JADX INFO: renamed from: a */
    public static n19 m7403a(n19 n19Var, yd1 yd1Var, String str, boolean z, String str2, boolean z2, int i) {
        yd1 yd1Var2 = yd1Var;
        pd4 pd4Var = n19Var.f23125a;
        if ((i & 2) != 0) {
            yd1Var2 = n19Var.f23126b;
        }
        if ((i & 4) != 0) {
            str = n19Var.f23127c;
        }
        if ((i & 8) != 0) {
            z = n19Var.f23128d;
        }
        if ((i & 32) != 0) {
            z2 = n19Var.f23130f;
        }
        n19Var.getClass();
        boolean z3 = z;
        String str3 = str;
        return new n19(pd4Var, yd1Var2, str3, z3, str2, z2);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m7404b() {
        return (this.f23128d || this.f23130f) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m7405c() {
        return (this.f23126b == null || this.f23128d || this.f23127c.length() > 1000) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n19)) {
            return false;
        }
        n19 n19Var = (n19) obj;
        return this.f23125a.equals(n19Var.f23125a) && this.f23126b == n19Var.f23126b && this.f23127c.equals(n19Var.f23127c) && this.f23128d == n19Var.f23128d && z14.m12812k(this.f23129e, n19Var.f23129e) && this.f23130f == n19Var.f23130f;
    }

    public final int hashCode() {
        int iHashCode = this.f23125a.hashCode() * 31;
        yd1 yd1Var = this.f23126b;
        int iM11683b = wv8.m11683b(wv8.m11684c((iHashCode + (yd1Var == null ? 0 : yd1Var.hashCode())) * 31, this.f23127c, 31), 31, this.f23128d);
        String str = this.f23129e;
        return Boolean.hashCode(this.f23130f) + ((iM11683b + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrackCommentReportUiState(comment=");
        sb.append(this.f23125a);
        sb.append(", reason=");
        sb.append(this.f23126b);
        sb.append(", details=");
        tc5.m10183z(sb, this.f23127c, ", isSubmitting=", this.f23128d, ", error=");
        sb.append(this.f23129e);
        sb.append(", retryLocked=");
        sb.append(this.f23130f);
        sb.append(")");
        return sb.toString();
    }
}
