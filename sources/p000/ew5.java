package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class ew5 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final float f8498i;

    /* JADX INFO: renamed from: j */
    public final float f8499j;

    /* JADX INFO: renamed from: k */
    public final float f8500k;

    /* JADX INFO: renamed from: l */
    public final float f8501l;

    public ew5(float f, float f2, float f3, float f4) {
        this.f8498i = f;
        this.f8499j = f2;
        this.f8500k = f3;
        this.f8501l = f4;
        boolean z = true;
        boolean z2 = (f >= 0.0f || Float.isNaN(f)) & (f2 >= 0.0f || Float.isNaN(f2)) & (f3 >= 0.0f || Float.isNaN(f3));
        if (f4 < 0.0f && !Float.isNaN(f4)) {
            z = false;
        }
        if (!z2 || !z) {
            qy3.m9032a("Padding must be non-negative");
        }
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        fw5 fw5Var = new fw5();
        fw5Var.f10158w = this.f8498i;
        fw5Var.f10159x = this.f8499j;
        fw5Var.f10160y = this.f8500k;
        fw5Var.f10161z = this.f8501l;
        fw5Var.f10157A = true;
        return fw5Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        fw5 fw5Var = (fw5) nb5Var;
        fw5Var.f10158w = this.f8498i;
        fw5Var.f10159x = this.f8499j;
        fw5Var.f10160y = this.f8500k;
        fw5Var.f10161z = this.f8501l;
        fw5Var.f10157A = true;
    }

    public final boolean equals(Object obj) {
        ew5 ew5Var = obj instanceof ew5 ? (ew5) obj : null;
        return ew5Var != null && gb2.m3991c(this.f8498i, ew5Var.f8498i) && gb2.m3991c(this.f8499j, ew5Var.f8499j) && gb2.m3991c(this.f8500k, ew5Var.f8500k) && gb2.m3991c(this.f8501l, ew5Var.f8501l);
    }

    public final int hashCode() {
        return ((Float.hashCode(this.f8501l) + ml1.m7213a(this.f8500k, ml1.m7213a(this.f8499j, Float.hashCode(this.f8498i) * 31, 31), 31)) * 31) + 1231;
    }
}
