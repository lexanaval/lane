package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class df0 {

    /* JADX INFO: renamed from: a */
    public final int f6030a;

    /* JADX INFO: renamed from: b */
    public final long f6031b;

    /* JADX INFO: renamed from: c */
    public final String f6032c;

    public df0(long j, int i, String str) {
        if (i == 0) {
            fr2.m3614m("Null status");
            throw null;
        }
        this.f6030a = i;
        this.f6031b = j;
        this.f6032c = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof df0)) {
            return false;
        }
        df0 df0Var = (df0) obj;
        if (!ov6.m8173a(this.f6030a, df0Var.f6030a) || this.f6031b != df0Var.f6031b) {
            return false;
        }
        String str = df0Var.f6032c;
        String str2 = this.f6032c;
        if (str2 == null) {
            return str == null;
        }
        return str2.equals(str);
    }

    public final int hashCode() {
        int iM8171B = (ov6.m8171B(this.f6030a) ^ 1000003) * 1000003;
        long j = this.f6031b;
        int i = (iM8171B ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        String str = this.f6032c;
        return i ^ (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BackendResponse{status=");
        int i = this.f6030a;
        if (i == 1) {
            str = "OK";
        } else if (i == 2) {
            str = "TRANSIENT_ERROR";
        } else if (i != 3) {
            str = i != 4 ? "null" : "INVALID_PAYLOAD";
        } else {
            str = "FATAL_ERROR";
        }
        sb.append(str);
        sb.append(", nextRequestWaitMillis=");
        sb.append(this.f6031b);
        sb.append(", updatedPseudonymousId=");
        return ov6.m8187o(sb, this.f6032c, "}");
    }
}
