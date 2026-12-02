package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nb0 {

    /* JADX INFO: renamed from: a */
    public final n90 f23492a;

    /* JADX INFO: renamed from: b */
    public final Long f23493b;

    public nb0(n90 n90Var, Long l) {
        n90Var.getClass();
        this.f23492a = n90Var;
        this.f23493b = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nb0)) {
            return false;
        }
        nb0 nb0Var = (nb0) obj;
        return z14.m12812k(this.f23492a, nb0Var.f23492a) && z14.m12812k(this.f23493b, nb0Var.f23493b);
    }

    public final int hashCode() {
        int iHashCode = this.f23492a.hashCode() * 31;
        Long l = this.f23493b;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "AudioStorageSnapshot(usage=" + this.f23492a + ", limitBytes=" + this.f23493b + ")";
    }
}
