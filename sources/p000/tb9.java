package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tb9 extends so1 {

    /* JADX INFO: renamed from: k */
    public static final tb9 f33658k = new tb9();

    @Override // p000.so1
    /* JADX INFO: renamed from: Y */
    public final void mo840Y(qo1 qo1Var, Runnable runnable) {
        dr9 dr9Var = (dr9) qo1Var.mo89O(dr9.f6603k);
        if (dr9Var != null) {
            dr9Var.f6604j = true;
        } else {
            px7.m8575l("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
    }

    @Override // p000.so1
    /* JADX INFO: renamed from: b0 */
    public final so1 mo818b0(int i) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // p000.so1
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
