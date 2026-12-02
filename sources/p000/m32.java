package p000;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m32 implements s32 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f20770a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ r32 f20771b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f20772c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ TimeUnit f20773d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f20774e;

    public /* synthetic */ m32(r32 r32Var, Object obj, long j, TimeUnit timeUnit, byte b) {
        this.f20770a = b;
        this.f20771b = r32Var;
        this.f20774e = obj;
        this.f20772c = j;
        this.f20773d = timeUnit;
    }

    @Override // p000.s32
    /* JADX INFO: renamed from: a */
    public final ScheduledFuture mo7078a(final vk1 vk1Var) {
        byte b = this.f20770a;
        TimeUnit timeUnit = this.f20773d;
        long j = this.f20772c;
        Object obj = this.f20774e;
        final r32 r32Var = this.f20771b;
        switch (b) {
            case 0:
                return r32Var.f29877j.schedule(new p32(r32Var, (Runnable) obj, vk1Var, (byte) 1), j, timeUnit);
            default:
                final Callable callable = (Callable) obj;
                return r32Var.f29877j.schedule(new Callable() { // from class: q32
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return r32Var.f29876i.submit(new RunnableC0172ek(callable, vk1Var, (byte) 17));
                    }
                }, j, timeUnit);
        }
    }
}
