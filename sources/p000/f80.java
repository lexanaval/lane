package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f80 implements h80 {

    /* JADX INFO: renamed from: a */
    public final lx5 f8964a;

    public f80(lx5 lx5Var) {
        this.f8964a = lx5Var;
    }

    @Override // p000.h80
    /* JADX INFO: renamed from: a */
    public final lx5 mo2273a() {
        return this.f8964a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f80) && z14.m12812k(this.f8964a, ((f80) obj).f8964a);
    }

    public final int hashCode() {
        lx5 lx5Var = this.f8964a;
        if (lx5Var == null) {
            return 0;
        }
        return lx5Var.hashCode();
    }

    public final String toString() {
        return "Loading(painter=" + this.f8964a + ")";
    }
}
