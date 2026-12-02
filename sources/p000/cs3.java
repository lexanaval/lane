package p000;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cs3 implements up4 {

    /* JADX INFO: renamed from: j */
    public static final cs3 f5035j = new cs3(null);

    /* JADX INFO: renamed from: k */
    public static final bj4 f5036k = new bj4(cs3.class);

    /* JADX INFO: renamed from: i */
    public final Object f5037i;

    public cs3(Object obj) {
        this.f5037i = obj;
    }

    @Override // p000.up4
    /* JADX INFO: renamed from: a */
    public final void mo2098a(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            f5036k.m1188a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.f5037i;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.f5037i + "]]";
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f5037i;
    }
}
