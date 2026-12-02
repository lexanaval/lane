package p000;

import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yr2 extends xr2 implements h32 {

    /* JADX INFO: renamed from: k */
    public final Executor f42274k;

    public yr2(Executor executor) {
        Method method;
        this.f42274k = executor;
        Method method2 = vj1.f37161a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor == null || (method = vj1.f37161a) == null) {
                return;
            }
            method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
        } catch (Throwable unused) {
        }
    }

    @Override // p000.h32
    /* JADX INFO: renamed from: H */
    public final void mo3039H(long j, t61 t61Var) {
        Executor executor = this.f42274k;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            a93 a93Var = new a93(this, t61Var, (byte) 8);
            qo1 qo1Var = t61Var.f33424m;
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(a93Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                b04.m773k(qo1Var, e72.m2807a("The task was rejected", e));
            }
        }
        if (scheduledFutureSchedule != null) {
            t61Var.m10091y(new i61(scheduledFutureSchedule, (byte) 0));
        } else {
            k02.f17098s.mo3039H(j, t61Var);
        }
    }

    @Override // p000.so1
    /* JADX INFO: renamed from: Y */
    public final void mo840Y(qo1 qo1Var, Runnable runnable) {
        try {
            this.f42274k.execute(runnable);
        } catch (RejectedExecutionException e) {
            b04.m773k(qo1Var, e72.m2807a("The task was rejected", e));
            f22 f22Var = p92.f26968a;
            b12.f1947k.mo840Y(qo1Var, runnable);
        }
    }

    @Override // p000.xr2
    /* JADX INFO: renamed from: c0 */
    public final Executor mo819c0() {
        return this.f42274k;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f42274k;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof yr2) && ((yr2) obj).f42274k == this.f42274k;
    }

    @Override // p000.h32
    /* JADX INFO: renamed from: f */
    public final z92 mo3042f(long j, Runnable runnable, qo1 qo1Var) {
        Executor executor = this.f42274k;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                b04.m773k(qo1Var, e72.m2807a("The task was rejected", e));
            }
        }
        return scheduledFutureSchedule != null ? new y92(scheduledFutureSchedule) : k02.f17098s.mo3042f(j, runnable, qo1Var);
    }

    public final int hashCode() {
        return System.identityHashCode(this.f42274k);
    }

    @Override // p000.so1
    public final String toString() {
        return this.f42274k.toString();
    }
}
