package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hr2 extends jr2 {

    /* JADX INFO: renamed from: k */
    public final t61 f13246k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ lr2 f13247l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr2(lr2 lr2Var, long j, t61 t61Var) {
        super(j);
        this.f13247l = lr2Var;
        this.f13246k = t61Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f13246k.m10079F(this.f13247l);
    }

    @Override // p000.jr2
    public final String toString() {
        return super.toString() + this.f13246k;
    }
}
