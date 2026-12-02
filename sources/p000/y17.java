package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y17 implements i27 {

    /* JADX INFO: renamed from: a */
    public final long f41181a;

    /* JADX INFO: renamed from: b */
    public final long f41182b;

    /* JADX INFO: renamed from: c */
    public final long f41183c;

    /* JADX INFO: renamed from: d */
    public final qq7 f41184d;

    public y17(long j, long j2, long j3, qq7 qq7Var) {
        qq7Var.getClass();
        this.f41181a = j;
        this.f41182b = j2;
        this.f41183c = j3;
        this.f41184d = qq7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y17)) {
            return false;
        }
        y17 y17Var = (y17) obj;
        return this.f41181a == y17Var.f41181a && this.f41182b == y17Var.f41182b && this.f41183c == y17Var.f41183c && z14.m12812k(this.f41184d, y17Var.f41184d);
    }

    public final int hashCode() {
        return this.f41184d.hashCode() + tc5.m10161d(tc5.m10161d(Long.hashCode(this.f41181a) * 31, 31, this.f41182b), 31, this.f41183c);
    }

    public final String toString() {
        StringBuilder sbM10176s = tc5.m10176s(this.f41181a, "HeartbeatFinished(generation=", ", reportSequence=");
        sbM10176s.append(this.f41182b);
        tc5.m10182y(sbM10176s, ", startedAt=", this.f41183c, ", result=");
        sbM10176s.append(this.f41184d);
        sbM10176s.append(")");
        return sbM10176s.toString();
    }
}
