package p000;

import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ec5 implements ScheduledFuture, up4, Future {

    /* JADX INFO: renamed from: i */
    public final AbstractC0781v0 f7507i;

    /* JADX INFO: renamed from: j */
    public final ScheduledFuture f7508j;

    public ec5(AbstractC0781v0 abstractC0781v0, ScheduledFuture scheduledFuture) {
        this.f7507i = abstractC0781v0;
        this.f7508j = scheduledFuture;
    }

    @Override // p000.up4
    /* JADX INFO: renamed from: a */
    public final void mo2098a(Runnable runnable, Executor executor) {
        this.f7507i.mo2098a(runnable, executor);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m2881b(boolean z) {
        return this.f7507i.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        boolean zM2881b = m2881b(z);
        if (zM2881b) {
            this.f7508j.cancel(z);
        }
        return zM2881b;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f7508j.compareTo(delayed);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f7507i.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f7508j.getDelay(timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f7507i.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f7507i.isDone();
    }

    public final String toString() {
        return this.f7507i.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f7507i.get(j, timeUnit);
    }
}
