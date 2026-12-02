package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yh0 extends cr4 {

    /* JADX INFO: renamed from: b */
    public final Object f41874b;

    /* JADX INFO: renamed from: c */
    public final long f41875c;

    public yh0(long j, Object obj) {
        this.f41874b = obj;
        this.f41875c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yh0)) {
            return false;
        }
        yh0 yh0Var = (yh0) obj;
        return this.f41874b.equals(yh0Var.f41874b) && this.f41875c == yh0Var.f41875c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f41875c) + (this.f41874b.hashCode() * 31);
    }

    public final String toString() {
        return "BackHandlerInfo(owner=" + this.f41874b + ", compositeKey=" + this.f41875c + ')';
    }
}
