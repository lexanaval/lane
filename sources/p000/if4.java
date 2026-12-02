package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class if4 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final float f14476i;

    /* JADX INFO: renamed from: j */
    public final boolean f14477j;

    public if4(float f, boolean z) {
        this.f14476i = f;
        this.f14477j = z;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        jf4 jf4Var = new jf4();
        jf4Var.f16157w = this.f14476i;
        jf4Var.f16158x = this.f14477j;
        return jf4Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        jf4 jf4Var = (jf4) nb5Var;
        jf4Var.f16157w = this.f14476i;
        jf4Var.f16158x = this.f14477j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if4 if4Var = obj instanceof if4 ? (if4) obj : null;
        return if4Var != null && this.f14476i == if4Var.f14476i && this.f14477j == if4Var.f14477j;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f14477j) + (Float.hashCode(this.f14476i) * 31);
    }
}
