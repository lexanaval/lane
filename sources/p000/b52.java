package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b52 {

    /* JADX INFO: renamed from: a */
    public final boolean f2091a;

    /* JADX INFO: renamed from: b */
    public final List f2092b;

    /* JADX INFO: renamed from: c */
    public final String f2093c;

    /* JADX INFO: renamed from: d */
    public final String f2094d;

    /* JADX INFO: renamed from: e */
    public final boolean f2095e;

    /* JADX INFO: renamed from: f */
    public final String f2096f;

    public b52(boolean z, List list, String str, String str2, boolean z2, String str3) {
        this.f2091a = z;
        this.f2092b = list;
        this.f2093c = str;
        this.f2094d = str2;
        this.f2095e = z2;
        this.f2096f = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b52)) {
            return false;
        }
        b52 b52Var = (b52) obj;
        return this.f2091a == b52Var.f2091a && this.f2092b.equals(b52Var.f2092b) && z14.m12812k(this.f2093c, b52Var.f2093c) && z14.m12812k(this.f2094d, b52Var.f2094d) && this.f2095e == b52Var.f2095e && z14.m12812k(this.f2096f, b52Var.f2096f);
    }

    public final int hashCode() {
        int iM11682a = wv8.m11682a(Boolean.hashCode(this.f2091a) * 31, 31, this.f2092b);
        String str = this.f2093c;
        int iHashCode = (iM11682a + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f2094d;
        int iM11683b = wv8.m11683b((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f2095e);
        String str3 = this.f2096f;
        return iM11683b + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeveloperSettingsUiState(loading=");
        sb.append(this.f2091a);
        sb.append(", options=");
        sb.append(this.f2092b);
        sb.append(", selectedOrigin=");
        ml1.m7235w(sb, this.f2093c, ", activeApiHost=", this.f2094d, ", saving=");
        sb.append(this.f2095e);
        sb.append(", error=");
        sb.append(this.f2096f);
        sb.append(")");
        return sb.toString();
    }
}
