package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y66 implements z66, b76 {

    /* JADX INFO: renamed from: a */
    public final Long f41419a;

    public y66(Long l) {
        this.f41419a = l;
    }

    @Override // p000.b76
    /* JADX INFO: renamed from: a */
    public final Long mo929a() {
        return this.f41419a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y66) && z14.m12812k(this.f41419a, ((y66) obj).f41419a);
    }

    public final int hashCode() {
        Long l = this.f41419a;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final String toString() {
        return "Retry(retryAfterMs=" + this.f41419a + ")";
    }
}
