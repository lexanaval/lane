package p000;

/* JADX INFO: renamed from: o0 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0521o0 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final AbstractC0781v0 f24618i;

    /* JADX INFO: renamed from: j */
    public final up4 f24619j;

    public RunnableC0521o0(AbstractC0781v0 abstractC0781v0, up4 up4Var) {
        this.f24618i = abstractC0781v0;
        this.f24619j = up4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f24618i.f36339i == this) {
            if (AbstractC0781v0.f36337n.mo7384l(this.f24618i, this, AbstractC0781v0.m10849h(this.f24619j))) {
                AbstractC0781v0.m10846e(this.f24618i, false);
            }
        }
    }
}
