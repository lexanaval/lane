package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class de0 {

    /* JADX INFO: renamed from: a */
    public final String f5931a;

    /* JADX INFO: renamed from: b */
    public final long f5932b;

    /* JADX INFO: renamed from: c */
    public final String f5933c;

    /* JADX INFO: renamed from: d */
    public final boolean f5934d;

    public de0(String str, long j, String str2, boolean z) {
        this.f5931a = str;
        this.f5932b = j;
        this.f5933c = str2;
        this.f5934d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof de0)) {
            return false;
        }
        de0 de0Var = (de0) obj;
        return z14.m12812k(this.f5931a, de0Var.f5931a) && this.f5932b == de0Var.f5932b && this.f5933c.equals(de0Var.f5933c) && this.f5934d == de0Var.f5934d;
    }

    public final int hashCode() {
        String str = this.f5931a;
        return Boolean.hashCode(this.f5934d) + wv8.m11684c(tc5.m10161d((str == null ? 0 : str.hashCode()) * 31, 31, this.f5932b), this.f5933c, 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f5932b, "AuthorizationSnapshot(key=", this.f5931a, ", revision=");
        sbM10177t.append(", token=");
        sbM10177t.append(this.f5933c);
        sbM10177t.append(", closing=");
        sbM10177t.append(this.f5934d);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
