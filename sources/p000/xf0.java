package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xf0 {

    /* JADX INFO: renamed from: a */
    public final long f40220a;

    /* JADX INFO: renamed from: b */
    public final fg0 f40221b;

    /* JADX INFO: renamed from: c */
    public final jf0 f40222c;

    public xf0(long j, fg0 fg0Var, jf0 jf0Var) {
        this.f40220a = j;
        this.f40221b = fg0Var;
        this.f40222c = jf0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xf0)) {
            return false;
        }
        xf0 xf0Var = (xf0) obj;
        return this.f40220a == xf0Var.f40220a && this.f40221b.equals(xf0Var.f40221b) && this.f40222c.equals(xf0Var.f40222c);
    }

    public final int hashCode() {
        long j = this.f40220a;
        return ((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.f40221b.hashCode()) * 1000003) ^ this.f40222c.hashCode();
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f40220a + ", transportContext=" + this.f40221b + ", event=" + this.f40222c + "}";
    }
}
