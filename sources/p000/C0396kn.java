package p000;

/* JADX INFO: renamed from: kn */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0396kn {

    /* JADX INFO: renamed from: a */
    public final String f18286a;

    /* JADX INFO: renamed from: b */
    public final String f18287b;

    /* JADX INFO: renamed from: c */
    public final u62 f18288c;

    /* JADX INFO: renamed from: d */
    public final long f18289d;

    public C0396kn(String str, String str2, u62 u62Var, long j) {
        str.getClass();
        str2.getClass();
        this.f18286a = str;
        this.f18287b = str2;
        this.f18288c = u62Var;
        this.f18289d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0396kn)) {
            return false;
        }
        C0396kn c0396kn = (C0396kn) obj;
        return z14.m12812k(this.f18286a, c0396kn.f18286a) && z14.m12812k(this.f18287b, c0396kn.f18287b) && this.f18288c.equals(c0396kn.f18288c) && this.f18289d == c0396kn.f18289d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f18289d) + ((this.f18288c.hashCode() + wv8.m11684c(this.f18286a.hashCode() * 31, this.f18287b, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("Attempt(id=", this.f18286a, ", trackId=", this.f18287b, ", owner=");
        sbM7228p.append(this.f18288c);
        sbM7228p.append(", player=");
        sbM7228p.append(this.f18289d);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
