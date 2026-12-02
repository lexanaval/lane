package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k25 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f17175i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ p25 f17176j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ l25 f17177k;

    public /* synthetic */ k25(p25 p25Var, l25 l25Var, byte b) {
        this.f17175i = b;
        this.f17176j = p25Var;
        this.f17177k = l25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17175i) {
            case 0:
                p25 p25Var = this.f17176j;
                l25 l25Var = this.f17177k;
                p25Var.f26686q = l25Var;
                if (p25Var.f26687r) {
                    p25Var.m10853k(l25Var);
                }
                p25Var.mo2098a(new k25(p25Var, l25Var, (byte) 1), new ExecutorC0060bj(p25Var, (byte) 2));
                break;
            default:
                p25 p25Var2 = this.f17176j;
                l25 l25Var2 = this.f17177k;
                if (p25Var2.f36339i instanceof C0335j0) {
                    l25Var2.m6505a();
                }
                break;
        }
    }
}
