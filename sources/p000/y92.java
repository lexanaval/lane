package p000;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y92 implements z92 {

    /* JADX INFO: renamed from: i */
    public final ScheduledFuture f41545i;

    public y92(ScheduledFuture scheduledFuture) {
        this.f41545i = scheduledFuture;
    }

    @Override // p000.z92
    /* JADX INFO: renamed from: a */
    public final void mo1627a() {
        this.f41545i.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.f41545i + ']';
    }
}
