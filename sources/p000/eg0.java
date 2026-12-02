package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class eg0 {

    /* JADX INFO: renamed from: a */
    public final String f7632a;

    /* JADX INFO: renamed from: b */
    public final long f7633b;

    /* JADX INFO: renamed from: c */
    public final int f7634c;

    public eg0(long j, int i, String str) {
        this.f7632a = str;
        this.f7633b = j;
        this.f7634c = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof eg0)) {
            return false;
        }
        eg0 eg0Var = (eg0) obj;
        String str = eg0Var.f7632a;
        String str2 = this.f7632a;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.f7633b != eg0Var.f7633b) {
            return false;
        }
        int i = eg0Var.f7634c;
        int i2 = this.f7634c;
        if (i2 == 0) {
            return i == 0;
        }
        return ov6.m8173a(i2, i);
    }

    public final int hashCode() {
        String str = this.f7632a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.f7633b;
        int i = (((iHashCode ^ 1000003) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        int i2 = this.f7634c;
        return i ^ (i2 != 0 ? ov6.m8171B(i2) : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TokenResult{token=");
        sb.append(this.f7632a);
        sb.append(", tokenExpirationTimestamp=");
        sb.append(this.f7633b);
        sb.append(", responseCode=");
        int i = this.f7634c;
        if (i == 1) {
            str = "OK";
        } else if (i != 2) {
            str = i != 3 ? "null" : "AUTH_ERROR";
        } else {
            str = "BAD_CONFIG";
        }
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }
}
