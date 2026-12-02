package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ua3 {

    /* JADX INFO: renamed from: a */
    public final ab3 f35333a;

    /* JADX INFO: renamed from: b */
    public final b45 f35334b;

    /* JADX INFO: renamed from: c */
    public final String f35335c;

    /* JADX INFO: renamed from: d */
    public final String f35336d;

    /* JADX INFO: renamed from: e */
    public final String f35337e;

    /* JADX INFO: renamed from: f */
    public final String f35338f;

    public /* synthetic */ ua3(ab3 ab3Var, b45 b45Var, String str, String str2, String str3, String str4, int i) {
        this(ab3Var, b45Var, (i & 4) != 0 ? null : str, (i & 8) != 0 ? "" : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ua3)) {
            return false;
        }
        ua3 ua3Var = (ua3) obj;
        return this.f35333a == ua3Var.f35333a && z14.m12812k(this.f35334b, ua3Var.f35334b) && z14.m12812k(this.f35335c, ua3Var.f35335c) && z14.m12812k(this.f35336d, ua3Var.f35336d) && z14.m12812k(this.f35337e, ua3Var.f35337e) && z14.m12812k(this.f35338f, ua3Var.f35338f);
    }

    public final int hashCode() {
        int iHashCode = this.f35333a.hashCode() * 31;
        b45 b45Var = this.f35334b;
        int iHashCode2 = (iHashCode + (b45Var == null ? 0 : b45Var.hashCode())) * 31;
        String str = this.f35335c;
        int iM11684c = wv8.m11684c((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, this.f35336d, 31);
        String str2 = this.f35337e;
        int iHashCode3 = (iM11684c + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f35338f;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GifPaywallRequest(action=");
        sb.append(this.f35333a);
        sb.append(", media=");
        sb.append(this.f35334b);
        sb.append(", title=");
        ml1.m7235w(sb, this.f35335c, ", displayName=", this.f35336d, ", avatarUrl=");
        return ml1.m7225m(sb, this.f35337e, ", bannerUrl=", this.f35338f, ")");
    }

    public ua3(ab3 ab3Var, b45 b45Var, String str, String str2, String str3, String str4) {
        ab3Var.getClass();
        str2.getClass();
        this.f35333a = ab3Var;
        this.f35334b = b45Var;
        this.f35335c = str;
        this.f35336d = str2;
        this.f35337e = str3;
        this.f35338f = str4;
    }
}
