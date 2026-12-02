package p000;

/* JADX INFO: renamed from: uu */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0774uu {

    /* JADX INFO: renamed from: a */
    public final Long f36130a;

    /* JADX INFO: renamed from: b */
    public final long f36131b;

    public C0774uu(Long l, long j) {
        this.f36130a = l;
        this.f36131b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0774uu)) {
            return false;
        }
        C0774uu c0774uu = (C0774uu) obj;
        return z14.m12812k(this.f36130a, c0774uu.f36130a) && this.f36131b == c0774uu.f36131b;
    }

    public final int hashCode() {
        Long l = this.f36130a;
        return Long.hashCode(this.f36131b) + ((l == null ? 0 : l.hashCode()) * 31);
    }

    public final String toString() {
        return "NextCheck(at=" + this.f36130a + ", revision=" + this.f36131b + ")";
    }
}
