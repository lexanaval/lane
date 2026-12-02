package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e80 implements h80 {

    /* JADX INFO: renamed from: a */
    public final lx5 f7299a;

    /* JADX INFO: renamed from: b */
    public final cr2 f7300b;

    public e80(lx5 lx5Var, cr2 cr2Var) {
        this.f7299a = lx5Var;
        this.f7300b = cr2Var;
    }

    @Override // p000.h80
    /* JADX INFO: renamed from: a */
    public final lx5 mo2273a() {
        return this.f7299a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e80)) {
            return false;
        }
        e80 e80Var = (e80) obj;
        return z14.m12812k(this.f7299a, e80Var.f7299a) && this.f7300b.equals(e80Var.f7300b);
    }

    public final int hashCode() {
        lx5 lx5Var = this.f7299a;
        return this.f7300b.hashCode() + ((lx5Var == null ? 0 : lx5Var.hashCode()) * 31);
    }

    public final String toString() {
        return "Error(painter=" + this.f7299a + ", result=" + this.f7300b + ")";
    }
}
