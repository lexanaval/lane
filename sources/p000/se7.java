package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class se7 implements kg8, ex2, y83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ mg8 f32186i;
    private final p34 job;

    public se7(mg8 mg8Var, xf8 xf8Var) {
        this.f32186i = mg8Var;
        this.job = xf8Var;
    }

    @Override // p000.ex2
    /* JADX INFO: renamed from: a */
    public final Object mo418a(fx2 fx2Var, nn1 nn1Var) {
        this.f32186i.mo418a(fx2Var, nn1Var);
        return ap1.f1423i;
    }

    @Override // p000.y83
    /* JADX INFO: renamed from: b */
    public final ex2 mo2841b(qo1 qo1Var, int i, v01 v01Var) {
        return (((i < 0 || i >= 2) && i != -2) || v01Var != v01.f36343j) ? iz1.m5376z(this, qo1Var, i, v01Var) : this;
    }

    @Override // p000.kg8
    public final Object getValue() {
        return this.f32186i.getValue();
    }
}
