package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cv6 extends cr4 {

    /* JADX INFO: renamed from: b */
    public final Object f5147b;

    /* JADX INFO: renamed from: c */
    public final long f5148c;

    public cv6(long j, Object obj) {
        this.f5147b = obj;
        this.f5148c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cv6)) {
            return false;
        }
        cv6 cv6Var = (cv6) obj;
        return this.f5147b.equals(cv6Var.f5147b) && this.f5148c == cv6Var.f5148c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f5148c) + (this.f5147b.hashCode() * 31);
    }

    public final String toString() {
        return "PredictiveBackHandlerInfo(owner=" + this.f5147b + ", compositeKey=" + this.f5148c + ')';
    }
}
