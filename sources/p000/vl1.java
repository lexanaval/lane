package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vl1 {

    /* JADX INFO: renamed from: a */
    public final int f37238a;

    /* JADX INFO: renamed from: b */
    public final long f37239b;

    /* JADX INFO: renamed from: c */
    public final wl1 f37240c;

    /* JADX INFO: renamed from: d */
    public final jl9 f37241d;

    public vl1(int i, long j, wl1 wl1Var, jl9 jl9Var) {
        this.f37238a = i;
        this.f37239b = j;
        this.f37240c = wl1Var;
        this.f37241d = jl9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vl1)) {
            return false;
        }
        vl1 vl1Var = (vl1) obj;
        return this.f37238a == vl1Var.f37238a && this.f37239b == vl1Var.f37239b && this.f37240c == vl1Var.f37240c && z14.m12812k(this.f37241d, vl1Var.f37241d);
    }

    public final int hashCode() {
        int iHashCode = (this.f37240c.hashCode() + tc5.m10161d(Integer.hashCode(this.f37238a) * 31, 31, this.f37239b)) * 31;
        jl9 jl9Var = this.f37241d;
        return iHashCode + (jl9Var == null ? 0 : jl9Var.hashCode());
    }

    public final String toString() {
        return "ContentCaptureEvent(id=" + this.f37238a + ", timestamp=" + this.f37239b + ", type=" + this.f37240c + ", structureCompat=" + this.f37241d + ")";
    }
}
