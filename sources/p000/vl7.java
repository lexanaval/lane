package p000;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vl7 implements lr1 {

    /* JADX INFO: renamed from: a */
    public final AtomicReference f37251a = new AtomicReference();

    @Override // p000.lr1
    /* JADX INFO: renamed from: a */
    public final void mo6981a(Object obj) {
        fa3 fa3Var = (fa3) obj;
        fa3Var.getClass();
        lr1 lr1Var = (lr1) this.f37251a.get();
        if (lr1Var != null) {
            lr1Var.mo6981a(fa3Var);
        }
    }

    @Override // p000.lr1
    public final void onResult(Object obj) {
        ha3 ha3Var = (ha3) obj;
        ha3Var.getClass();
        lr1 lr1Var = (lr1) this.f37251a.get();
        if (lr1Var != null) {
            lr1Var.onResult(ha3Var);
        }
    }
}
