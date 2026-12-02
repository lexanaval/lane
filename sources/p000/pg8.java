package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pg8 extends ug8 {

    /* JADX INFO: renamed from: c */
    public AbstractC0336j1 f27264c;

    /* JADX INFO: renamed from: d */
    public int f27265d;

    /* JADX INFO: renamed from: e */
    public int f27266e;

    public pg8(long j, AbstractC0336j1 abstractC0336j1) {
        super(j);
        this.f27264c = abstractC0336j1;
    }

    @Override // p000.ug8
    /* JADX INFO: renamed from: a */
    public final void mo2575a(ug8 ug8Var) {
        synchronized (C0863x8.f39940s) {
            ug8Var.getClass();
            this.f27264c = ((pg8) ug8Var).f27264c;
            this.f27265d = ((pg8) ug8Var).f27265d;
            this.f27266e = ((pg8) ug8Var).f27266e;
        }
    }

    @Override // p000.ug8
    /* JADX INFO: renamed from: b */
    public final ug8 mo2576b() {
        return mo2888c(sd8.m9761h().mo2857g());
    }

    @Override // p000.ug8
    /* JADX INFO: renamed from: c */
    public final ug8 mo2888c(long j) {
        return new pg8(j, this.f27264c);
    }
}
