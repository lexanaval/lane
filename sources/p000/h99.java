package p000;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h99 extends xy2 implements RunnableFuture {

    /* JADX INFO: renamed from: p */
    public volatile g99 f12435p;

    public h99(Callable callable) {
        this.f12435p = new g99(this, callable);
    }

    @Override // p000.AbstractC0781v0
    /* JADX INFO: renamed from: c */
    public final void mo831c() {
        g99 g99Var;
        Object obj = this.f36339i;
        if ((obj instanceof C0335j0) && ((C0335j0) obj).f15450a && (g99Var = this.f12435p) != null) {
            f61 f61Var = g99.f10746m;
            f61 f61Var2 = g99.f10745l;
            Runnable runnable = (Runnable) g99Var.get();
            if (runnable instanceof Thread) {
                r14 r14Var = new r14(g99Var);
                r14Var.m9123a(Thread.currentThread());
                if (g99Var.compareAndSet(runnable, r14Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                        if (((Runnable) g99Var.getAndSet(f61Var2)) == f61Var) {
                            LockSupport.unpark((Thread) runnable);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) g99Var.getAndSet(f61Var2)) == f61Var) {
                            LockSupport.unpark((Thread) runnable);
                        }
                        throw th;
                    }
                }
            }
        }
        this.f12435p = null;
    }

    @Override // p000.AbstractC0781v0
    /* JADX INFO: renamed from: i */
    public final String mo832i() {
        g99 g99Var = this.f12435p;
        if (g99Var == null) {
            return super.mo832i();
        }
        return "task=[" + g99Var + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        g99 g99Var = this.f12435p;
        if (g99Var != null) {
            g99Var.run();
        }
        this.f12435p = null;
    }
}
