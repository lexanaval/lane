package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dj9 {

    /* JADX INFO: renamed from: a */
    public final String f6261a;

    /* JADX INFO: renamed from: b */
    public final Long f6262b;

    /* JADX INFO: renamed from: c */
    public final boolean f6263c;

    /* JADX INFO: renamed from: d */
    public final Long f6264d;

    public dj9(String str, Long l, boolean z, Long l2) {
        str.getClass();
        this.f6261a = str;
        this.f6262b = l;
        this.f6263c = z;
        this.f6264d = l2;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2411a(long j) {
        Long l = this.f6264d;
        return l != null && l.longValue() >= 0 && j >= l.longValue() && j - l.longValue() < 7200000;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dj9)) {
            return false;
        }
        dj9 dj9Var = (dj9) obj;
        return z14.m12812k(this.f6261a, dj9Var.f6261a) && z14.m12812k(this.f6262b, dj9Var.f6262b) && this.f6263c == dj9Var.f6263c && z14.m12812k(this.f6264d, dj9Var.f6264d);
    }

    public final int hashCode() {
        int iHashCode = this.f6261a.hashCode() * 31;
        Long l = this.f6262b;
        int iM11683b = wv8.m11683b((iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31, this.f6263c);
        Long l2 = this.f6264d;
        return iM11683b + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        return "VerifiedListenToken(value=" + this.f6261a + ", receivedAtMs=" + this.f6262b + ", playbackCheckpoints=" + this.f6263c + ", issuedAtMs=" + this.f6264d + ")";
    }
}
