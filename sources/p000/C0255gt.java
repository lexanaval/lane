package p000;

/* JADX INFO: renamed from: gt */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0255gt implements jg8 {

    /* JADX INFO: renamed from: i */
    public final l99 f11762i;

    /* JADX INFO: renamed from: j */
    public final ky5 f11763j;

    /* JADX INFO: renamed from: k */
    public AbstractC0476mt f11764k;

    /* JADX INFO: renamed from: l */
    public long f11765l;

    /* JADX INFO: renamed from: m */
    public long f11766m;

    /* JADX INFO: renamed from: n */
    public boolean f11767n;

    public C0255gt(l99 l99Var, Object obj, AbstractC0476mt abstractC0476mt, long j, long j2, boolean z) {
        AbstractC0476mt abstractC0476mtM11379o;
        this.f11762i = l99Var;
        this.f11763j = i15.m4847q(obj);
        if (abstractC0476mt != null) {
            abstractC0476mtM11379o = C0823w5.m11379o(abstractC0476mt);
        } else {
            abstractC0476mtM11379o = (AbstractC0476mt) l99Var.f19430a.mo37c(obj);
            abstractC0476mtM11379o.mo4704d();
        }
        this.f11764k = abstractC0476mtM11379o;
        this.f11765l = j;
        this.f11766m = j2;
        this.f11767n = z;
    }

    /* JADX INFO: renamed from: a */
    public final Object m4292a() {
        return this.f11762i.f19431b.mo37c(this.f11764k);
    }

    @Override // p000.jg8
    public final Object getValue() {
        return this.f11763j.getValue();
    }

    public final String toString() {
        return "AnimationState(value=" + this.f11763j.getValue() + ", velocity=" + m4292a() + ", isRunning=" + this.f11767n + ", lastFrameTimeNanos=" + this.f11765l + ", finishedTimeNanos=" + this.f11766m + ")";
    }

    public /* synthetic */ C0255gt(l99 l99Var, Object obj, AbstractC0476mt abstractC0476mt, int i) {
        this(l99Var, obj, (i & 4) != 0 ? null : abstractC0476mt, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }
}
