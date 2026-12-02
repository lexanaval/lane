package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t66 implements u66, b76 {

    /* JADX INFO: renamed from: a */
    public final Long f33438a;

    public t66(Long l) {
        this.f33438a = l;
    }

    @Override // p000.b76
    /* JADX INFO: renamed from: a */
    public final Long mo929a() {
        return this.f33438a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t66) && z14.m12812k(this.f33438a, ((t66) obj).f33438a);
    }

    public final int hashCode() {
        Long l = this.f33438a;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final String toString() {
        return "Retry(retryAfterMs=" + this.f33438a + ")";
    }
}
