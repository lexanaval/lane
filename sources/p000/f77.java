package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f77 {

    /* JADX INFO: renamed from: a */
    public final String f8938a;

    /* JADX INFO: renamed from: b */
    public final long f8939b;

    public f77(long j, String str) {
        this.f8938a = str;
        this.f8939b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f77)) {
            return false;
        }
        f77 f77Var = (f77) obj;
        return this.f8938a.equals(f77Var.f8938a) && this.f8939b == f77Var.f8939b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f8939b) + (this.f8938a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f8939b, "Session(key=", this.f8938a, ", revision=");
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
