package p000;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gc5 extends dc5 implements ScheduledExecutorService {

    /* JADX INFO: renamed from: j */
    public final ScheduledExecutorService f10850j;

    public gc5(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.f10850j = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        h99 h99Var = new h99(Executors.callable(runnable, null));
        return new ec5(h99Var, this.f10850j.schedule(h99Var, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        fc5 fc5Var = new fc5(runnable);
        return new ec5(fc5Var, this.f10850j.scheduleAtFixedRate(fc5Var, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        fc5 fc5Var = new fc5(runnable);
        return new ec5(fc5Var, this.f10850j.scheduleWithFixedDelay(fc5Var, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        h99 h99Var = new h99(callable);
        return new ec5(h99Var, this.f10850j.schedule(h99Var, j, timeUnit));
    }
}
