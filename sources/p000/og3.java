package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class og3 {

    /* JADX INFO: renamed from: a */
    public final oe9 f25343a;

    /* JADX INFO: renamed from: b */
    public final String f25344b;

    /* JADX INFO: renamed from: c */
    public final long f25345c;

    static {
        ne9 ne9Var = oe9.Companion;
    }

    public og3(oe9 oe9Var, String str, long j) {
        this.f25343a = oe9Var;
        this.f25344b = str;
        this.f25345c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof og3)) {
            return false;
        }
        og3 og3Var = (og3) obj;
        return this.f25343a.equals(og3Var.f25343a) && z14.m12812k(this.f25344b, og3Var.f25344b) && this.f25345c == og3Var.f25345c;
    }

    public final int hashCode() {
        int iHashCode = this.f25343a.hashCode() * 31;
        String str = this.f25344b;
        return Long.hashCode(this.f25345c) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HomeFeedCachedPage(feed=");
        sb.append(this.f25343a);
        sb.append(", cursor=");
        sb.append(this.f25344b);
        sb.append(", receivedAtMs=");
        return ml1.m7223k(this.f25345c, ")", sb);
    }
}
