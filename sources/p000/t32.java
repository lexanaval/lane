package p000;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t32 extends AbstractC0708t1 implements ScheduledFuture {

    /* JADX INFO: renamed from: p */
    public final ScheduledFuture f33303p;

    public t32(s32 s32Var) {
        this.f33303p = s32Var.mo7078a(new vk1(this));
    }

    @Override // p000.AbstractC0708t1
    /* JADX INFO: renamed from: c */
    public final void mo9998c() {
        ScheduledFuture scheduledFuture = this.f33303p;
        Object obj = this.f33206i;
        scheduledFuture.cancel((obj instanceof C0448m1) && ((C0448m1) obj).f20657a);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f33303p.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f33303p.getDelay(timeUnit);
    }
}
