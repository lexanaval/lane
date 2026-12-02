package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class si9 implements oi9 {

    /* JADX INFO: renamed from: i */
    public final int f32381i;

    /* JADX INFO: renamed from: j */
    public final ni9 f32382j;

    /* JADX INFO: renamed from: k */
    public final long f32383k;

    /* JADX INFO: renamed from: l */
    public final long f32384l;

    public si9(int i, ni9 ni9Var, long j) {
        this.f32381i = i;
        this.f32382j = ni9Var;
        if (i < 1) {
            fr2.m3618q("Iterations count can't be less than 1");
            throw null;
        }
        this.f32383k = ((long) (ni9Var.mo7584t() + ni9Var.mo7583r())) * 1000000;
        this.f32384l = j * 1000000;
    }

    /* JADX INFO: renamed from: b */
    public final long m9832b(long j) {
        long j2 = j + this.f32384l;
        if (j2 <= 0) {
            return 0L;
        }
        long j3 = this.f32383k;
        return j2 - (Math.min(j2 / j3, ((long) this.f32381i) - 1) * j3);
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC0476mt m9833c(long j, AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3) {
        long j2 = this.f32384l;
        long j3 = j + j2;
        long j4 = this.f32383k;
        return j3 > j4 ? mo1729h(j4 - j2, abstractC0476mt, abstractC0476mt2, abstractC0476mt3) : abstractC0476mt2;
    }

    @Override // p000.li9
    /* JADX INFO: renamed from: d */
    public final long mo1728d(AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3) {
        return (((long) this.f32381i) * this.f32383k) - this.f32384l;
    }

    @Override // p000.li9
    /* JADX INFO: renamed from: h */
    public final AbstractC0476mt mo1729h(long j, AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3) {
        return this.f32382j.mo1729h(m9832b(j), abstractC0476mt, abstractC0476mt2, m9833c(j, abstractC0476mt, abstractC0476mt3, abstractC0476mt2));
    }

    @Override // p000.li9
    /* JADX INFO: renamed from: u */
    public final AbstractC0476mt mo1730u(long j, AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3) {
        return this.f32382j.mo1730u(m9832b(j), abstractC0476mt, abstractC0476mt2, m9833c(j, abstractC0476mt, abstractC0476mt3, abstractC0476mt2));
    }
}
