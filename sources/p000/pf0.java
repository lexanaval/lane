package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pf0 {

    /* JADX INFO: renamed from: a */
    public final String f27210a;

    /* JADX INFO: renamed from: b */
    public final String f27211b;

    /* JADX INFO: renamed from: c */
    public final String f27212c;

    /* JADX INFO: renamed from: d */
    public final eg0 f27213d;

    /* JADX INFO: renamed from: e */
    public final int f27214e;

    public pf0(String str, String str2, String str3, eg0 eg0Var, int i) {
        this.f27210a = str;
        this.f27211b = str2;
        this.f27212c = str3;
        this.f27213d = eg0Var;
        this.f27214e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pf0)) {
            return false;
        }
        pf0 pf0Var = (pf0) obj;
        String str = pf0Var.f27210a;
        String str2 = this.f27210a;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        String str3 = pf0Var.f27211b;
        String str4 = this.f27211b;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        String str5 = pf0Var.f27212c;
        String str6 = this.f27212c;
        if (str6 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str6.equals(str5)) {
            return false;
        }
        eg0 eg0Var = pf0Var.f27213d;
        eg0 eg0Var2 = this.f27213d;
        if (eg0Var2 == null) {
            if (eg0Var != null) {
                return false;
            }
        } else if (!eg0Var2.equals(eg0Var)) {
            return false;
        }
        int i = pf0Var.f27214e;
        int i2 = this.f27214e;
        if (i2 == 0) {
            return i == 0;
        }
        return ov6.m8173a(i2, i);
    }

    public final int hashCode() {
        String str = this.f27210a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f27211b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f27212c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        eg0 eg0Var = this.f27213d;
        int iHashCode4 = (iHashCode3 ^ (eg0Var == null ? 0 : eg0Var.hashCode())) * 1000003;
        int i = this.f27214e;
        return iHashCode4 ^ (i != 0 ? ov6.m8171B(i) : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("InstallationResponse{uri=");
        sb.append(this.f27210a);
        sb.append(", fid=");
        sb.append(this.f27211b);
        sb.append(", refreshToken=");
        sb.append(this.f27212c);
        sb.append(", authToken=");
        sb.append(this.f27213d);
        sb.append(", responseCode=");
        int i = this.f27214e;
        if (i != 1) {
            str = i != 2 ? "null" : "BAD_CONFIG";
        } else {
            str = "OK";
        }
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }
}
