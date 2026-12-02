package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xz6 {

    /* JADX INFO: renamed from: a */
    public final t07 f41086a;

    /* JADX INFO: renamed from: b */
    public final long f41087b;

    public xz6(long j, t07 t07Var) {
        this.f41086a = t07Var;
        this.f41087b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xz6)) {
            return false;
        }
        xz6 xz6Var = (xz6) obj;
        return this.f41086a.equals(xz6Var.f41086a) && this.f41087b == xz6Var.f41087b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f41087b) + (this.f41086a.hashCode() * 31);
    }

    public final String toString() {
        return "Target(owner=" + this.f41086a + ", generation=" + this.f41087b + ")";
    }
}
