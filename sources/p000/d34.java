package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d34 extends s34 {

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ long f5430n = t00.f33165a.objectFieldOffset(d34.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile;

    /* JADX INFO: renamed from: m */
    public final y73 f5431m;

    public d34(y73 y73Var) {
        this.f5431m = y73Var;
    }

    @Override // p000.s34
    /* JADX INFO: renamed from: m */
    public final boolean mo995m() {
        return true;
    }

    @Override // p000.s34
    /* JADX INFO: renamed from: n */
    public final void mo996n(Throwable th) {
        if (t00.f33165a.compareAndSwapInt(this, f5430n, 0, 1)) {
            this.f5431m.mo37c(th);
        }
    }
}
