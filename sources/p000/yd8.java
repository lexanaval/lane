package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yd8 extends ug8 {

    /* JADX INFO: renamed from: c */
    public Object f41723c;

    public yd8(long j, Object obj) {
        super(j);
        this.f41723c = obj;
    }

    @Override // p000.ug8
    /* JADX INFO: renamed from: a */
    public final void mo2575a(ug8 ug8Var) {
        ug8Var.getClass();
        this.f41723c = ((yd8) ug8Var).f41723c;
    }

    @Override // p000.ug8
    /* JADX INFO: renamed from: b */
    public final ug8 mo2576b() {
        return new yd8(sd8.m9761h().mo2857g(), this.f41723c);
    }

    @Override // p000.ug8
    /* JADX INFO: renamed from: c */
    public final ug8 mo2888c(long j) {
        return new yd8(j, this.f41723c);
    }
}
