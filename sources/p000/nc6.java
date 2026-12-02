package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nc6 {

    /* JADX INFO: renamed from: a */
    public final lx5 f23654a;

    /* JADX INFO: renamed from: b */
    public final float f23655b;

    public nc6(lx5 lx5Var, float f) {
        lx5Var.getClass();
        this.f23654a = lx5Var;
        this.f23655b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nc6)) {
            return false;
        }
        nc6 nc6Var = (nc6) obj;
        return z14.m12812k(this.f23654a, nc6Var.f23654a) && Float.compare(this.f23655b, nc6Var.f23655b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f23655b) + (this.f23654a.hashCode() * 31);
    }

    public final String toString() {
        return "PlayerArtworkPaint(painter=" + this.f23654a + ", alpha=" + this.f23655b + ")";
    }

    public /* synthetic */ nc6(lx5 lx5Var) {
        this(lx5Var, 1.0f);
    }
}
