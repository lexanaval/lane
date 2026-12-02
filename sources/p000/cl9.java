package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cl9 {

    /* JADX INFO: renamed from: a */
    public final u80 f4632a;

    /* JADX INFO: renamed from: b */
    public final bc1 f4633b;

    public cl9(u80 u80Var, bc1 bc1Var) {
        this.f4632a = u80Var;
        this.f4633b = bc1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cl9)) {
            return false;
        }
        cl9 cl9Var = (cl9) obj;
        return this.f4632a.equals(cl9Var.f4632a) && z14.m12812k(this.f4633b, cl9Var.f4633b);
    }

    public final int hashCode() {
        int iHashCode = this.f4632a.hashCode() * 31;
        bc1 bc1Var = this.f4633b;
        return iHashCode + (bc1Var == null ? 0 : Long.hashCode(bc1Var.f2457a));
    }

    public final String toString() {
        return "WaveArtworkSample(artwork=" + this.f4632a + ", accent=" + this.f4633b + ")";
    }
}
