package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c27 implements i27 {

    /* JADX INFO: renamed from: a */
    public final long f3574a;

    /* JADX INFO: renamed from: b */
    public final long f3575b;

    /* JADX INFO: renamed from: c */
    public final qq7 f3576c;

    public c27(long j, long j2, qq7 qq7Var) {
        qq7Var.getClass();
        this.f3574a = j;
        this.f3575b = j2;
        this.f3576c = qq7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c27)) {
            return false;
        }
        c27 c27Var = (c27) obj;
        return this.f3574a == c27Var.f3574a && this.f3575b == c27Var.f3575b && z14.m12812k(this.f3576c, c27Var.f3576c);
    }

    public final int hashCode() {
        return this.f3576c.hashCode() + tc5.m10161d(Long.hashCode(this.f3574a) * 31, 31, this.f3575b);
    }

    public final String toString() {
        StringBuilder sbM10176s = tc5.m10176s(this.f3574a, "PollFinished(generation=", ", pollGeneration=");
        sbM10176s.append(this.f3575b);
        sbM10176s.append(", result=");
        sbM10176s.append(this.f3576c);
        sbM10176s.append(")");
        return sbM10176s.toString();
    }
}
