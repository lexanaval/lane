package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gr2 extends so1 {

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ int f11673n = 0;

    /* JADX INFO: renamed from: k */
    public long f11674k;

    /* JADX INFO: renamed from: l */
    public boolean f11675l;

    /* JADX INFO: renamed from: m */
    public g00 f11676m;

    @Override // p000.so1
    /* JADX INFO: renamed from: b0 */
    public final so1 mo818b0(int i) {
        ds7.m2495n(i);
        return this;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m4259c0(boolean z) {
        long j = this.f11674k - (z ? 4294967296L : 1L);
        this.f11674k = j;
        if (j > 0 || !this.f11675l) {
            return;
        }
        shutdown();
    }

    /* JADX INFO: renamed from: d0 */
    public final void m4260d0(l92 l92Var) {
        g00 g00Var = this.f11676m;
        if (g00Var == null) {
            g00Var = new g00();
            this.f11676m = g00Var;
        }
        g00Var.addLast(l92Var);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m4261e0(boolean z) {
        this.f11674k = (z ? 4294967296L : 1L) + this.f11674k;
        if (z) {
            return;
        }
        this.f11675l = true;
    }

    /* JADX INFO: renamed from: f0 */
    public abstract long mo4262f0();

    /* JADX INFO: renamed from: g0 */
    public final boolean m4263g0() {
        l92 l92Var;
        g00 g00Var = this.f11676m;
        if (g00Var == null || (l92Var = (l92) g00Var.m3885o()) == null) {
            return false;
        }
        l92Var.run();
        return true;
    }

    public abstract void shutdown();
}
