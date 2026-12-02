package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d27 implements i27 {

    /* JADX INFO: renamed from: a */
    public final long f5387a;

    /* JADX INFO: renamed from: b */
    public final hd9 f5388b;

    /* JADX INFO: renamed from: c */
    public final long f5389c;

    /* JADX INFO: renamed from: d */
    public final qq7 f5390d;

    public d27(long j, hd9 hd9Var, long j2, qq7 qq7Var) {
        hd9Var.getClass();
        this.f5387a = j;
        this.f5388b = hd9Var;
        this.f5389c = j2;
        this.f5390d = qq7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d27)) {
            return false;
        }
        d27 d27Var = (d27) obj;
        return this.f5387a == d27Var.f5387a && z14.m12812k(this.f5388b, d27Var.f5388b) && this.f5389c == d27Var.f5389c && this.f5390d.equals(d27Var.f5390d);
    }

    public final int hashCode() {
        return this.f5390d.hashCode() + tc5.m10161d((this.f5388b.hashCode() + (Long.hashCode(this.f5387a) * 31)) * 31, 31, this.f5389c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReportFinished(generation=");
        sb.append(this.f5387a);
        sb.append(", payload=");
        sb.append(this.f5388b);
        tc5.m10182y(sb, ", startedAt=", this.f5389c, ", result=");
        sb.append(this.f5390d);
        sb.append(")");
        return sb.toString();
    }
}
