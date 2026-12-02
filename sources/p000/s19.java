package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s19 {

    /* JADX INFO: renamed from: a */
    public final kx5 f31439a;

    /* JADX INFO: renamed from: b */
    public final long f31440b;

    public s19(kx5 kx5Var, long j) {
        kx5Var.getClass();
        this.f31439a = kx5Var;
        this.f31440b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s19)) {
            return false;
        }
        s19 s19Var = (s19) obj;
        return z14.m12812k(this.f31439a, s19Var.f31439a) && this.f31440b == s19Var.f31440b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f31440b) + (this.f31439a.hashCode() * 31);
    }

    public final String toString() {
        return "Entry(page=" + this.f31439a + ", fetchedAt=" + this.f31440b + ")";
    }
}
