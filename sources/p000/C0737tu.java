package p000;

/* JADX INFO: renamed from: tu */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0737tu {

    /* JADX INFO: renamed from: a */
    public final boolean f34673a;

    /* JADX INFO: renamed from: b */
    public final long f34674b;

    /* JADX INFO: renamed from: c */
    public final long f34675c;

    /* JADX INFO: renamed from: d */
    public final int f34676d;

    /* JADX INFO: renamed from: e */
    public final long f34677e;

    public /* synthetic */ C0737tu(long j, long j2, int i, long j3, int i2) {
        this((i2 & 1) == 0, (i2 & 2) != 0 ? 0L : j, (i2 & 4) != 0 ? 0L : j2, (i2 & 8) != 0 ? 0 : i, j3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0737tu)) {
            return false;
        }
        C0737tu c0737tu = (C0737tu) obj;
        return this.f34673a == c0737tu.f34673a && this.f34674b == c0737tu.f34674b && this.f34675c == c0737tu.f34675c && this.f34676d == c0737tu.f34676d && this.f34677e == c0737tu.f34677e;
    }

    public final int hashCode() {
        return Long.hashCode(this.f34677e) + tc5.m10160c(this.f34676d, tc5.m10161d(tc5.m10161d(Boolean.hashCode(this.f34673a) * 31, 31, this.f34674b), 31, this.f34675c), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Health(healthy=");
        sb.append(this.f34673a);
        sb.append(", backupRefreshAt=");
        sb.append(this.f34674b);
        tc5.m10182y(sb, ", cooldownUntil=", this.f34675c, ", failures=");
        sb.append(this.f34676d);
        sb.append(", validationRevision=");
        sb.append(this.f34677e);
        sb.append(")");
        return sb.toString();
    }

    public C0737tu(boolean z, long j, long j2, int i, long j3) {
        this.f34673a = z;
        this.f34674b = j;
        this.f34675c = j2;
        this.f34676d = i;
        this.f34677e = j3;
    }
}
