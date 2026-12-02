package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fq5 {

    /* JADX INFO: renamed from: a */
    public final String f9804a;

    /* JADX INFO: renamed from: b */
    public final long f9805b;

    public fq5(long j, String str) {
        this.f9804a = str;
        this.f9805b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fq5)) {
            return false;
        }
        fq5 fq5Var = (fq5) obj;
        return this.f9804a.equals(fq5Var.f9804a) && this.f9805b == fq5Var.f9805b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f9805b) + (this.f9804a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f9805b, "Session(key=", this.f9804a, ", revision=");
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
