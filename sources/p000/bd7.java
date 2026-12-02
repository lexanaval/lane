package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bd7 {

    /* JADX INFO: renamed from: a */
    public final long f2530a;

    /* JADX INFO: renamed from: b */
    public final long f2531b;

    /* JADX INFO: renamed from: c */
    public final nc7 f2532c;

    public bd7(long j, long j2, nc7 nc7Var) {
        this.f2530a = j;
        this.f2531b = j2;
        this.f2532c = nc7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bd7)) {
            return false;
        }
        bd7 bd7Var = (bd7) obj;
        return this.f2530a == bd7Var.f2530a && this.f2531b == bd7Var.f2531b && z14.m12812k(this.f2532c, bd7Var.f2532c);
    }

    public final int hashCode() {
        int iM10161d = tc5.m10161d(Long.hashCode(this.f2530a) * 31, 31, this.f2531b);
        nc7 nc7Var = this.f2532c;
        return iM10161d + (nc7Var == null ? 0 : nc7Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbM10176s = tc5.m10176s(this.f2530a, "PushRegistrationCallback(sequence=", ", requestId=");
        sbM10176s.append(this.f2531b);
        sbM10176s.append(", registration=");
        sbM10176s.append(this.f2532c);
        sbM10176s.append(")");
        return sbM10176s.toString();
    }
}
