package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lb8 extends qa4 implements y73 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f19505j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f19506k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f19507l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ u15 f19508m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ l36 f19509n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb8(mb8 mb8Var, long j, int i, int i2, u15 u15Var, l36 l36Var) {
        super(1);
        this.f19505j = j;
        this.f19506k = i;
        this.f19507l = i2;
        this.f19508m = u15Var;
        this.f19509n = l36Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        k36 k36Var = (k36) obj;
        long j = (((long) this.f19506k) << 32) | (((long) this.f19507l) & 4294967295L);
        ce4 layoutDirection = this.f19508m.getLayoutDirection();
        long j2 = this.f19505j;
        float f = (((int) (j >> 32)) - ((int) (j2 >> 32))) / 2.0f;
        float f2 = (((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L))) / 2.0f;
        float f3 = layoutDirection == ce4.f4130i ? -1.0f : (-1.0f) * (-1.0f);
        k36.m5997i(k36Var, this.f19509n, (((long) Math.round((f3 + 1.0f) * f)) << 32) | (((long) Math.round((1.0f - 1.0f) * f2)) & 4294967295L));
        return dc9.f5870a;
    }
}
