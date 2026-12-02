package p000;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e61 implements up4 {

    /* JADX INFO: renamed from: i */
    public final WeakReference f7184i;

    /* JADX INFO: renamed from: j */
    public final d61 f7185j = new d61(this);

    public e61(c61 c61Var) {
        this.f7184i = new WeakReference(c61Var);
    }

    @Override // p000.up4
    /* JADX INFO: renamed from: a */
    public final void mo2098a(Runnable runnable, Executor executor) {
        this.f7185j.mo2098a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        c61 c61Var = (c61) this.f7184i.get();
        boolean zCancel = this.f7185j.cancel(z);
        if (zCancel && c61Var != null) {
            c61Var.f3752a = null;
            c61Var.f3753b = null;
            c61Var.f3754c.m10000j(null);
        }
        return zCancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f7185j.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f7185j.f33206i instanceof C0448m1;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f7185j.isDone();
    }

    public final String toString() {
        return this.f7185j.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f7185j.get(j, timeUnit);
    }
}
