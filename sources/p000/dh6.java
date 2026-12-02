package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dh6 {

    /* JADX INFO: renamed from: a */
    public final long f6165a;

    /* JADX INFO: renamed from: b */
    public final sa6 f6166b;

    /* JADX INFO: renamed from: c */
    public final long f6167c;

    /* JADX INFO: renamed from: d */
    public final boolean f6168d;

    /* JADX INFO: renamed from: e */
    public final long f6169e;

    /* JADX INFO: renamed from: f */
    public final long f6170f;

    /* JADX INFO: renamed from: g */
    public final boolean f6171g;

    public dh6(long j, sa6 sa6Var, long j2, boolean z, long j3, long j4, boolean z2) {
        sa6Var.getClass();
        this.f6165a = j;
        this.f6166b = sa6Var;
        this.f6167c = j2;
        this.f6168d = z;
        this.f6169e = j3;
        this.f6170f = j4;
        this.f6171g = z2;
    }

    /* JADX INFO: renamed from: b */
    public static dh6 m2405b(dh6 dh6Var, long j, long j2, long j3, boolean z, int i) {
        long j4 = dh6Var.f6165a;
        sa6 sa6Var = dh6Var.f6166b;
        if ((i & 4) != 0) {
            j = dh6Var.f6167c;
        }
        long j5 = j;
        boolean z2 = (i & 8) != 0 ? dh6Var.f6168d : false;
        long j6 = (i & 16) != 0 ? dh6Var.f6169e : j2;
        long j7 = (i & 32) != 0 ? dh6Var.f6170f : j3;
        boolean z3 = (i & 64) != 0 ? dh6Var.f6171g : z;
        sa6Var.getClass();
        return new dh6(j4, sa6Var, j5, z2, j6, j7, z3);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2406a(long j) {
        if (j < 0) {
            j = 0;
        }
        boolean z = this.f6171g;
        long j2 = this.f6169e;
        long j3 = this.f6167c;
        if (!z && j == j2 && j != j3) {
            return false;
        }
        long j4 = j - j3;
        if (Math.abs(j4) <= 1000) {
            return true;
        }
        if (z) {
            return Math.abs(j3 - j2) <= 2000 || Math.abs(j4) < Math.abs(j - j2);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dh6)) {
            return false;
        }
        dh6 dh6Var = (dh6) obj;
        return this.f6165a == dh6Var.f6165a && z14.m12812k(this.f6166b, dh6Var.f6166b) && this.f6167c == dh6Var.f6167c && this.f6168d == dh6Var.f6168d && this.f6169e == dh6Var.f6169e && this.f6170f == dh6Var.f6170f && this.f6171g == dh6Var.f6171g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f6171g) + tc5.m10161d(tc5.m10161d(wv8.m11683b(tc5.m10161d((this.f6166b.hashCode() + (Long.hashCode(this.f6165a) * 31)) * 31, 31, this.f6167c), 31, this.f6168d), 31, this.f6169e), 31, this.f6170f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SeekPreview(revision=");
        sb.append(this.f6165a);
        sb.append(", captured=");
        sb.append(this.f6166b);
        tc5.m10182y(sb, ", positionMs=", this.f6167c, ", dragging=");
        sb.append(this.f6168d);
        sb.append(", originPositionMs=");
        sb.append(this.f6169e);
        tc5.m10182y(sb, ", acceptedPositionMs=", this.f6170f, ", acknowledged=");
        return tc5.m10174q(sb, this.f6171g, ")");
    }
}
