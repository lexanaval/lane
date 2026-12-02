package p000;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f48 implements Executor {

    /* JADX INFO: renamed from: n */
    public static final Logger f8806n = Logger.getLogger(f48.class.getName());

    /* JADX INFO: renamed from: i */
    public final Executor f8807i;

    /* JADX INFO: renamed from: j */
    public final ArrayDeque f8808j = new ArrayDeque();

    /* JADX INFO: renamed from: k */
    public int f8809k = 1;

    /* JADX INFO: renamed from: l */
    public long f8810l = 0;

    /* JADX INFO: renamed from: m */
    public final a93 f8811m = new a93(this);

    public f48(Executor executor) {
        tt4.m10387m(executor);
        this.f8807i = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        tt4.m10387m(runnable);
        synchronized (this.f8808j) {
            int i = this.f8809k;
            if (i == 4 || i == 3) {
                this.f8808j.add(runnable);
                return;
            }
            long j = this.f8810l;
            bv7 bv7Var = new bv7(runnable, (byte) 1);
            this.f8808j.add(bv7Var);
            this.f8809k = 2;
            try {
                this.f8807i.execute(this.f8811m);
                if (this.f8809k == 2) {
                    synchronized (this.f8808j) {
                        if (this.f8810l == j && this.f8809k == 2) {
                            this.f8809k = 3;
                        }
                    }
                }
            } catch (Error | RuntimeException e) {
                synchronized (this.f8808j) {
                    int i2 = this.f8809k;
                    boolean z = (i2 == 1 || i2 == 2) && this.f8808j.removeLastOccurrence(bv7Var);
                    if (!(e instanceof RejectedExecutionException) || z) {
                        throw e;
                    }
                }
            }
        }
    }

    public final String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f8807i + "}";
    }
}
