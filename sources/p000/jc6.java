package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jc6 {

    /* JADX INFO: renamed from: a */
    public final ox5 f16010a;

    /* JADX INFO: renamed from: b */
    public final lx5 f16011b;

    /* JADX INFO: renamed from: c */
    public final int f16012c;

    /* JADX INFO: renamed from: d */
    public final boolean f16013d;

    public jc6(ox5 ox5Var, lx5 lx5Var, int i, boolean z) {
        lx5Var.getClass();
        this.f16010a = ox5Var;
        this.f16011b = lx5Var;
        this.f16012c = i;
        this.f16013d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jc6)) {
            return false;
        }
        jc6 jc6Var = (jc6) obj;
        return z14.m12812k(this.f16010a, jc6Var.f16010a) && z14.m12812k(this.f16011b, jc6Var.f16011b) && this.f16012c == jc6Var.f16012c && this.f16013d == jc6Var.f16013d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f16013d) + tc5.m10160c(this.f16012c, (this.f16011b.hashCode() + (this.f16010a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "PlayerArtworkNeighbor(identity=" + this.f16010a + ", painter=" + this.f16011b + ", queueIndex=" + this.f16012c + ", loaded=" + this.f16013d + ")";
    }
}
