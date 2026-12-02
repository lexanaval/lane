package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ee8 extends ug8 {

    /* JADX INFO: renamed from: c */
    public o16 f7596c;

    /* JADX INFO: renamed from: d */
    public int f7597d;

    public ee8(long j, o16 o16Var) {
        super(j);
        this.f7596c = o16Var;
    }

    @Override // p000.ug8
    /* JADX INFO: renamed from: a */
    public final void mo2575a(ug8 ug8Var) {
        ug8Var.getClass();
        ee8 ee8Var = (ee8) ug8Var;
        synchronized (z14.f42700j) {
            this.f7596c = ee8Var.f7596c;
            this.f7597d = ee8Var.f7597d;
        }
    }

    @Override // p000.ug8
    /* JADX INFO: renamed from: b */
    public final ug8 mo2576b() {
        return new ee8(sd8.m9761h().mo2857g(), this.f7596c);
    }

    @Override // p000.ug8
    /* JADX INFO: renamed from: c */
    public final ug8 mo2888c(long j) {
        return new ee8(j, this.f7596c);
    }
}
