package p000;

/* JADX INFO: renamed from: tw */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0739tw {

    /* JADX INFO: renamed from: a */
    public final Object f34750a;

    /* JADX INFO: renamed from: b */
    public final C0665rw f34751b;

    /* JADX INFO: renamed from: c */
    public final long f34752c;

    /* JADX INFO: renamed from: d */
    public final long f34753d;

    public /* synthetic */ C0739tw(Object obj, long j, long j2, int i) {
        this((i & 1) != 0 ? null : obj, (C0665rw) null, (i & 4) != 0 ? 0L : j, (i & 8) != 0 ? 0L : j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0739tw)) {
            return false;
        }
        C0739tw c0739tw = (C0739tw) obj;
        return z14.m12812k(this.f34750a, c0739tw.f34750a) && z14.m12812k(this.f34751b, c0739tw.f34751b) && this.f34752c == c0739tw.f34752c && this.f34753d == c0739tw.f34753d;
    }

    public final int hashCode() {
        Object obj = this.f34750a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        C0665rw c0665rw = this.f34751b;
        return Long.hashCode(this.f34753d) + tc5.m10161d((iHashCode + (c0665rw != null ? c0665rw.hashCode() : 0)) * 31, 31, this.f34752c);
    }

    public final String toString() {
        return "Snapshot(session=" + this.f34750a + ", observation=" + this.f34751b + ", lifecycleRevision=" + this.f34752c + ", generation=" + this.f34753d + ")";
    }

    public C0739tw(Object obj, C0665rw c0665rw, long j, long j2) {
        this.f34750a = obj;
        this.f34751b = c0665rw;
        this.f34752c = j;
        this.f34753d = j2;
    }
}
