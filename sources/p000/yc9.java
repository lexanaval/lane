package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class yc9 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final float f41693i;

    /* JADX INFO: renamed from: j */
    public final float f41694j;

    public yc9(float f, float f2) {
        this.f41693i = f;
        this.f41694j = f2;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        zc9 zc9Var = new zc9();
        zc9Var.f43161w = this.f41693i;
        zc9Var.f43162x = this.f41694j;
        return zc9Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        zc9 zc9Var = (zc9) nb5Var;
        zc9Var.f43161w = this.f41693i;
        zc9Var.f43162x = this.f41694j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yc9)) {
            return false;
        }
        yc9 yc9Var = (yc9) obj;
        return gb2.m3991c(this.f41693i, yc9Var.f41693i) && gb2.m3991c(this.f41694j, yc9Var.f41694j);
    }

    public final int hashCode() {
        return Float.hashCode(this.f41694j) + (Float.hashCode(this.f41693i) * 31);
    }
}
