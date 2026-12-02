package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v62 implements x62 {

    /* JADX INFO: renamed from: a */
    public final String f36650a;

    /* JADX INFO: renamed from: b */
    public final Long f36651b;

    public v62(String str) {
        this.f36650a = str;
        this.f36651b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v62)) {
            return false;
        }
        v62 v62Var = (v62) obj;
        return z14.m12812k(this.f36650a, v62Var.f36650a) && z14.m12812k(this.f36651b, v62Var.f36651b);
    }

    public final int hashCode() {
        int iHashCode = this.f36650a.hashCode() * 31;
        Long l = this.f36651b;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "Failure(code=" + this.f36650a + ", retryAfterMs=" + this.f36651b + ")";
    }

    public v62(String str, Long l) {
        this.f36650a = str;
        this.f36651b = l;
    }
}
