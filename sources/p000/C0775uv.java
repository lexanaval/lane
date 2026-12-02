package p000;

/* JADX INFO: renamed from: uv */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0775uv implements InterfaceC0849wv {

    /* JADX INFO: renamed from: a */
    public final int f36156a;

    /* JADX INFO: renamed from: b */
    public final Long f36157b;

    public C0775uv(int i, Long l) {
        this.f36156a = i;
        this.f36157b = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0775uv)) {
            return false;
        }
        C0775uv c0775uv = (C0775uv) obj;
        return this.f36156a == c0775uv.f36156a && z14.m12812k(this.f36157b, c0775uv.f36157b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f36156a) * 31;
        Long l = this.f36157b;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "HttpFailure(status=" + this.f36156a + ", retryAfterMs=" + this.f36157b + ")";
    }
}
