package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tf6 {

    /* JADX INFO: renamed from: a */
    public final String f33894a;

    /* JADX INFO: renamed from: b */
    public final long f33895b;

    public tf6(long j, String str) {
        this.f33894a = str;
        this.f33895b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tf6)) {
            return false;
        }
        tf6 tf6Var = (tf6) obj;
        return z14.m12812k(this.f33894a, tf6Var.f33894a) && this.f33895b == tf6Var.f33895b;
    }

    public final int hashCode() {
        String str = this.f33894a;
        return Long.hashCode(this.f33895b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f33895b, "SessionIdentity(key=", this.f33894a, ", revision=");
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
