package p000;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cc5 implements Executor {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ Executor f4068i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ xy2 f4069j;

    public cc5(Executor executor, xy2 xy2Var) {
        this.f4068i = executor;
        this.f4069j = xy2Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        try {
            this.f4068i.execute(runnable);
        } catch (RejectedExecutionException e) {
            this.f4069j.m10854l(e);
        }
    }
}
