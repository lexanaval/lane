package p000;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f79 implements Executor {

    /* JADX INFO: renamed from: i */
    public final Executor f8947i;

    /* JADX INFO: renamed from: j */
    public final ArrayDeque f8948j;

    /* JADX INFO: renamed from: k */
    public Runnable f8949k;

    /* JADX INFO: renamed from: l */
    public final Object f8950l;

    public f79(Executor executor) {
        executor.getClass();
        this.f8947i = executor;
        this.f8948j = new ArrayDeque();
        this.f8950l = new Object();
    }

    /* JADX INFO: renamed from: a */
    public final void m3319a() {
        synchronized (this.f8950l) {
            Object objPoll = this.f8948j.poll();
            Runnable runnable = (Runnable) objPoll;
            this.f8949k = runnable;
            if (objPoll != null) {
                this.f8947i.execute(runnable);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.f8950l) {
            this.f8948j.offer(new e79(runnable, this, (byte) 0));
            if (this.f8949k == null) {
                m3319a();
            }
        }
    }
}
