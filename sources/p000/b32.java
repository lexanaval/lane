package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b32 extends so1 {

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ long f2000m = t00.f33165a.objectFieldOffset(b32.class.getDeclaredField("l"));

    /* JADX INFO: renamed from: k */
    public final so1 f2001k;

    /* JADX INFO: renamed from: l */
    public volatile /* synthetic */ int f2002l = 1;

    public b32(so1 so1Var) {
        this.f2001k = so1Var;
    }

    @Override // p000.so1
    /* JADX INFO: renamed from: Y */
    public final void mo840Y(qo1 qo1Var, Runnable runnable) {
        m842c0().mo840Y(qo1Var, runnable);
    }

    @Override // p000.so1
    /* JADX INFO: renamed from: Z */
    public final void mo817Z(qo1 qo1Var, Runnable runnable) {
        m842c0().mo817Z(qo1Var, runnable);
    }

    @Override // p000.so1
    /* JADX INFO: renamed from: a0 */
    public final boolean mo841a0(qo1 qo1Var) {
        return m842c0().mo841a0(qo1Var);
    }

    @Override // p000.so1
    /* JADX INFO: renamed from: b0 */
    public final so1 mo818b0(int i) {
        return m842c0().mo818b0(i);
    }

    /* JADX INFO: renamed from: c0 */
    public final so1 m842c0() {
        return t00.f33165a.getIntVolatile(this, f2000m) == 1 ? p92.f26969b : this.f2001k;
    }

    @Override // p000.so1
    public final String toString() {
        return "DeferredDispatchCoroutineDispatcher(delegate=" + this.f2001k + ")";
    }
}
