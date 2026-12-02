package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class eo4 extends so1 implements h32 {

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f8070p = AtomicIntegerFieldUpdater.newUpdater(eo4.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ long f8071q = t00.f33165a.objectFieldOffset(eo4.class.getDeclaredField("runningWorkers$volatile"));

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ h32 f8072k;

    /* JADX INFO: renamed from: l */
    public final so1 f8073l;

    /* JADX INFO: renamed from: m */
    public final int f8074m;

    /* JADX INFO: renamed from: n */
    public final gt4 f8075n;

    /* JADX INFO: renamed from: o */
    public final Object f8076o;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public eo4(so1 so1Var, int i) {
        h32 h32Var = so1Var instanceof h32 ? (h32) so1Var : null;
        this.f8072k = h32Var == null ? l02.f18883a : h32Var;
        this.f8073l = so1Var;
        this.f8074m = i;
        this.f8075n = new gt4();
        this.f8076o = new Object();
    }

    @Override // p000.h32
    /* JADX INFO: renamed from: H */
    public final void mo3039H(long j, t61 t61Var) {
        this.f8072k.mo3039H(j, t61Var);
    }

    @Override // p000.so1
    /* JADX INFO: renamed from: Y */
    public final void mo840Y(qo1 qo1Var, Runnable runnable) {
        Runnable runnableM3040c0;
        this.f8075n.m4294a(runnable);
        if (t00.f33165a.getIntVolatile(this, f8071q) >= this.f8074m || !m3041d0() || (runnableM3040c0 = m3040c0()) == null) {
            return;
        }
        try {
            jo7.m5789L(this.f8073l, this, new a93(this, runnableM3040c0, false, (byte) 3));
        } catch (Throwable th) {
            f8070p.decrementAndGet(this);
            throw th;
        }
    }

    @Override // p000.so1
    /* JADX INFO: renamed from: Z */
    public final void mo817Z(qo1 qo1Var, Runnable runnable) {
        Runnable runnableM3040c0;
        this.f8075n.m4294a(runnable);
        if (t00.f33165a.getIntVolatile(this, f8071q) >= this.f8074m || !m3041d0() || (runnableM3040c0 = m3040c0()) == null) {
            return;
        }
        try {
            this.f8073l.mo817Z(this, new a93(this, runnableM3040c0, false, (byte) 3));
        } catch (Throwable th) {
            f8070p.decrementAndGet(this);
            throw th;
        }
    }

    @Override // p000.so1
    /* JADX INFO: renamed from: b0 */
    public final so1 mo818b0(int i) {
        ds7.m2495n(i);
        return i >= this.f8074m ? this : super.mo818b0(i);
    }

    /* JADX INFO: renamed from: c0 */
    public final Runnable m3040c0() {
        while (true) {
            Runnable runnable = (Runnable) this.f8075n.m4297d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f8076o) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f8070p;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f8075n.m4296c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final boolean m3041d0() {
        synchronized (this.f8076o) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f8070p;
            if (t00.f33165a.getIntVolatile(this, f8071q) >= this.f8074m) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // p000.h32
    /* JADX INFO: renamed from: f */
    public final z92 mo3042f(long j, Runnable runnable, qo1 qo1Var) {
        return this.f8072k.mo3042f(j, runnable, qo1Var);
    }

    @Override // p000.so1
    public final String toString() {
        return this.f8073l + ".limitedParallelism(" + this.f8074m + ')';
    }
}
