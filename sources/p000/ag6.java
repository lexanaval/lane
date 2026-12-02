package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ag6 {

    /* JADX INFO: renamed from: a */
    public final lx5 f742a;

    /* JADX INFO: renamed from: b */
    public final boolean f743b;

    public ag6(lx5 lx5Var, boolean z) {
        lx5Var.getClass();
        this.f742a = lx5Var;
        this.f743b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ag6)) {
            return false;
        }
        ag6 ag6Var = (ag6) obj;
        return z14.m12812k(this.f742a, ag6Var.f742a) && this.f743b == ag6Var.f743b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f743b) + (this.f742a.hashCode() * 31);
    }

    public final String toString() {
        return "PlayerNeighborPoster(painter=" + this.f742a + ", loaded=" + this.f743b + ")";
    }
}
