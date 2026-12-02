package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class nb8 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final float f23515i;

    /* JADX INFO: renamed from: j */
    public final float f23516j;

    /* JADX INFO: renamed from: k */
    public final float f23517k;

    /* JADX INFO: renamed from: l */
    public final float f23518l;

    /* JADX INFO: renamed from: m */
    public final boolean f23519m;

    public nb8(float f, float f2, float f3, float f4, boolean z, int i) {
        this((i & 1) != 0 ? Float.NaN : f, (i & 2) != 0 ? Float.NaN : f2, (i & 4) != 0 ? Float.NaN : f3, (i & 8) != 0 ? Float.NaN : f4, z);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        pb8 pb8Var = new pb8();
        pb8Var.f27085w = this.f23515i;
        pb8Var.f27086x = this.f23516j;
        pb8Var.f27087y = this.f23517k;
        pb8Var.f27088z = this.f23518l;
        pb8Var.f27084A = this.f23519m;
        return pb8Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        pb8 pb8Var = (pb8) nb5Var;
        pb8Var.f27085w = this.f23515i;
        pb8Var.f27086x = this.f23516j;
        pb8Var.f27087y = this.f23517k;
        pb8Var.f27088z = this.f23518l;
        pb8Var.f27084A = this.f23519m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nb8)) {
            return false;
        }
        nb8 nb8Var = (nb8) obj;
        return gb2.m3991c(this.f23515i, nb8Var.f23515i) && gb2.m3991c(this.f23516j, nb8Var.f23516j) && gb2.m3991c(this.f23517k, nb8Var.f23517k) && gb2.m3991c(this.f23518l, nb8Var.f23518l) && this.f23519m == nb8Var.f23519m;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f23519m) + ml1.m7213a(this.f23518l, ml1.m7213a(this.f23517k, ml1.m7213a(this.f23516j, Float.hashCode(this.f23515i) * 31, 31), 31), 31);
    }

    public nb8(float f, float f2, float f3, float f4, boolean z) {
        this.f23515i = f;
        this.f23516j = f2;
        this.f23517k = f3;
        this.f23518l = f4;
        this.f23519m = z;
    }
}
