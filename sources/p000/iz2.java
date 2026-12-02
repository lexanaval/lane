package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class iz2 {

    /* JADX INFO: renamed from: a */
    public final mz2 f15401a;

    /* JADX INFO: renamed from: b */
    public final ViewTreeObserverOnGlobalLayoutListenerC0429lj f15402b;

    /* JADX INFO: renamed from: c */
    public final ye5 f15403c;

    /* JADX INFO: renamed from: d */
    public final ye5 f15404d;

    /* JADX INFO: renamed from: e */
    public boolean f15405e;

    public iz2(mz2 mz2Var, ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj) {
        this.f15401a = mz2Var;
        this.f15402b = viewTreeObserverOnGlobalLayoutListenerC0429lj;
        ye5 ye5Var = hx7.f13446a;
        this.f15403c = new ye5();
        this.f15404d = new ye5();
    }

    /* JADX INFO: renamed from: a */
    public final void m5382a() {
        if (this.f15405e) {
            return;
        }
        e60 e60Var = new e60(0, this, iz2.class, "invalidateNodes", "invalidateNodes()V", 0, (byte) 29);
        pe5 pe5Var = this.f15402b.f19906y0;
        if (!pe5Var.m8397e(e60Var)) {
            pe5Var.m8393a(e60Var);
        }
        this.f15405e = true;
    }
}
