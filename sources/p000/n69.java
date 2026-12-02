package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n69 {

    /* JADX INFO: renamed from: a */
    public final String f23370a;

    /* JADX INFO: renamed from: b */
    public final String f23371b;

    /* JADX INFO: renamed from: c */
    public final long f23372c;

    /* JADX INFO: renamed from: d */
    public final long f23373d;

    public n69(String str, String str2, long j, long j2) {
        str.getClass();
        str2.getClass();
        this.f23370a = str;
        this.f23371b = str2;
        this.f23372c = j;
        this.f23373d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n69)) {
            return false;
        }
        n69 n69Var = (n69) obj;
        return z14.m12812k(this.f23370a, n69Var.f23370a) && z14.m12812k(this.f23371b, n69Var.f23371b) && this.f23372c == n69Var.f23372c && this.f23373d == n69Var.f23373d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f23373d) + tc5.m10161d(wv8.m11684c(this.f23370a.hashCode() * 31, this.f23371b, 31), 31, this.f23372c);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("RequestKey(trackId=", this.f23370a, ", session=", this.f23371b, ", revision=");
        sbM7228p.append(this.f23372c);
        sbM7228p.append(", invalidation=");
        sbM7228p.append(this.f23373d);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
