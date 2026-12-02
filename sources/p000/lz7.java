package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lz7 {

    /* JADX INFO: renamed from: a */
    public final String f20610a;

    /* JADX INFO: renamed from: b */
    public final long f20611b;

    /* JADX INFO: renamed from: c */
    public final e08 f20612c;

    public lz7(String str, long j, e08 e08Var) {
        str.getClass();
        e08Var.getClass();
        this.f20610a = str;
        this.f20611b = j;
        this.f20612c = e08Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lz7)) {
            return false;
        }
        lz7 lz7Var = (lz7) obj;
        return z14.m12812k(this.f20610a, lz7Var.f20610a) && this.f20611b == lz7Var.f20611b && z14.m12812k(this.f20612c, lz7Var.f20612c);
    }

    public final int hashCode() {
        return this.f20612c.hashCode() + tc5.m10161d(this.f20610a.hashCode() * 31, 31, this.f20611b);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f20611b, "Entry(sessionKey=", this.f20610a, ", revision=");
        sbM10177t.append(", snapshot=");
        sbM10177t.append(this.f20612c);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
