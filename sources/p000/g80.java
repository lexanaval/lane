package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g80 implements h80 {

    /* JADX INFO: renamed from: a */
    public final lx5 f10690a;

    /* JADX INFO: renamed from: b */
    public final wn8 f10691b;

    public g80(lx5 lx5Var, wn8 wn8Var) {
        this.f10690a = lx5Var;
        this.f10691b = wn8Var;
    }

    @Override // p000.h80
    /* JADX INFO: renamed from: a */
    public final lx5 mo2273a() {
        return this.f10690a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g80)) {
            return false;
        }
        g80 g80Var = (g80) obj;
        return this.f10690a.equals(g80Var.f10690a) && this.f10691b.equals(g80Var.f10691b);
    }

    public final int hashCode() {
        return this.f10691b.hashCode() + (this.f10690a.hashCode() * 31);
    }

    public final String toString() {
        return "Success(painter=" + this.f10690a + ", result=" + this.f10691b + ")";
    }
}
