package p000;

/* JADX INFO: renamed from: h6 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0269h6 implements InterfaceC0379k6 {

    /* JADX INFO: renamed from: a */
    public final long f12221a;

    /* JADX INFO: renamed from: b */
    public final boolean f12222b;

    public /* synthetic */ C0269h6(long j, int i) {
        this((i & 1) != 0 ? 0L : j, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0269h6)) {
            return false;
        }
        C0269h6 c0269h6 = (C0269h6) obj;
        return this.f12221a == c0269h6.f12221a && this.f12222b == c0269h6.f12222b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f12222b) + (Long.hashCode(this.f12221a) * 31);
    }

    public final String toString() {
        return "Retry(afterMs=" + this.f12221a + ", rejectedBeforeProcessing=" + this.f12222b + ")";
    }

    public C0269h6(long j, boolean z) {
        this.f12221a = j;
        this.f12222b = z;
    }
}
