package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f27 implements i27 {

    /* JADX INFO: renamed from: a */
    public final long f8755a;

    /* JADX INFO: renamed from: b */
    public final hd9 f8756b;

    public f27(long j, hd9 hd9Var) {
        hd9Var.getClass();
        this.f8755a = j;
        this.f8756b = hd9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f27)) {
            return false;
        }
        f27 f27Var = (f27) obj;
        return this.f8755a == f27Var.f8755a && z14.m12812k(this.f8756b, f27Var.f8756b);
    }

    public final int hashCode() {
        return this.f8756b.hashCode() + (Long.hashCode(this.f8755a) * 31);
    }

    public final String toString() {
        return "RetryReport(generation=" + this.f8755a + ", payload=" + this.f8756b + ")";
    }
}
