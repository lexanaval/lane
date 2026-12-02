package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kp7 {

    /* JADX INFO: renamed from: a */
    public final int f18420a;

    /* JADX INFO: renamed from: b */
    public final long f18421b;

    /* JADX INFO: renamed from: c */
    public final Long f18422c;

    public kp7(int i, long j, Long l, int i2) {
        i = (i2 & 1) != 0 ? 0 : i;
        j = (i2 & 2) != 0 ? 0L : j;
        l = (i2 & 4) != 0 ? null : l;
        this.f18420a = i;
        this.f18421b = j;
        this.f18422c = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kp7)) {
            return false;
        }
        kp7 kp7Var = (kp7) obj;
        return this.f18420a == kp7Var.f18420a && this.f18421b == kp7Var.f18421b && z14.m12812k(this.f18422c, kp7Var.f18422c);
    }

    public final int hashCode() {
        int iM10161d = tc5.m10161d(Integer.hashCode(this.f18420a) * 31, 31, this.f18421b);
        Long l = this.f18422c;
        return iM10161d + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "Attempt(count=" + this.f18420a + ", retryAt=" + this.f18421b + ", completedAt=" + this.f18422c + ")";
    }
}
