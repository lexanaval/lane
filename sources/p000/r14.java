package p000;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r14 extends AbstractOwnableSynchronizer implements Runnable {

    /* JADX INFO: renamed from: i */
    public final g99 f29729i;

    public r14(g99 g99Var) {
        this.f29729i = g99Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m9123a(Thread thread) {
        setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.f29729i.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
    }
}
