package p000;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dy0 extends AbstractC0116d0 {

    /* JADX INFO: renamed from: m */
    public final Thread f6887m;

    /* JADX INFO: renamed from: n */
    public final gr2 f6888n;

    public dy0(qo1 qo1Var, Thread thread, gr2 gr2Var) {
        super(qo1Var, true);
        this.f6887m = thread;
        this.f6888n = gr2Var;
    }

    @Override // p000.b44
    /* JADX INFO: renamed from: h */
    public final void mo893h(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.f6887m;
        if (z14.m12812k(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
