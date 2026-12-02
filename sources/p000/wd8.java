package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wd8 extends ug8 {

    /* JADX INFO: renamed from: c */
    public long f38600c;

    public wd8(long j, long j2) {
        super(j);
        this.f38600c = j2;
    }

    @Override // p000.ug8
    /* JADX INFO: renamed from: a */
    public final void mo2575a(ug8 ug8Var) {
        ug8Var.getClass();
        this.f38600c = ((wd8) ug8Var).f38600c;
    }

    @Override // p000.ug8
    /* JADX INFO: renamed from: b */
    public final ug8 mo2576b() {
        return mo2888c(sd8.m9761h().mo2857g());
    }

    @Override // p000.ug8
    /* JADX INFO: renamed from: c */
    public final ug8 mo2888c(long j) {
        return new wd8(j, this.f38600c);
    }
}
