package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ud8 extends ug8 {

    /* JADX INFO: renamed from: c */
    public float f35518c;

    public ud8(long j, float f) {
        super(j);
        this.f35518c = f;
    }

    @Override // p000.ug8
    /* JADX INFO: renamed from: a */
    public final void mo2575a(ug8 ug8Var) {
        ug8Var.getClass();
        this.f35518c = ((ud8) ug8Var).f35518c;
    }

    @Override // p000.ug8
    /* JADX INFO: renamed from: b */
    public final ug8 mo2576b() {
        return mo2888c(sd8.m9761h().mo2857g());
    }

    @Override // p000.ug8
    /* JADX INFO: renamed from: c */
    public final ug8 mo2888c(long j) {
        return new ud8(j, this.f35518c);
    }
}
