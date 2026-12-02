package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class om5 extends AbstractC0152e0 implements p34 {

    /* JADX INFO: renamed from: j */
    public static final om5 f25906j = new om5(ko3.f18367w);

    @Override // p000.p34
    /* JADX INFO: renamed from: K */
    public final ep3 mo872K() {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // p000.p34
    /* JADX INFO: renamed from: S */
    public final z92 mo878S(y73 y73Var) {
        return qm5.f28993i;
    }

    @Override // p000.p34
    /* JADX INFO: renamed from: g */
    public final boolean mo892g() {
        return true;
    }

    @Override // p000.p34
    public final boolean isCancelled() {
        return false;
    }

    @Override // p000.p34
    /* JADX INFO: renamed from: l */
    public final z92 mo900l(boolean z, boolean z2, y73 y73Var) {
        return qm5.f28993i;
    }

    @Override // p000.p34
    /* JADX INFO: renamed from: p */
    public final h91 mo904p(b44 b44Var) {
        return qm5.f28993i;
    }

    @Override // p000.p34
    public final boolean start() {
        return false;
    }

    @Override // p000.p34
    /* JADX INFO: renamed from: t */
    public final Object mo906t(nn1 nn1Var) {
        throw new UnsupportedOperationException("This job is always active");
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // p000.p34
    /* JADX INFO: renamed from: w */
    public final CancellationException mo907w() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // p000.p34
    /* JADX INFO: renamed from: i */
    public final void mo895i(CancellationException cancellationException) {
    }
}
