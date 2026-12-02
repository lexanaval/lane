package p000;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b12 extends xr2 implements Executor {

    /* JADX INFO: renamed from: k */
    public static final b12 f1947k = new b12();

    /* JADX INFO: renamed from: l */
    public static final so1 f1948l;

    static {
        jc9 jc9Var = jc9.f16054k;
        int i = yp8.f42209a;
        if (64 >= i) {
            i = 64;
        }
        f1948l = jc9Var.mo818b0(lq4.m6963x(i, "kotlinx.coroutines.io.parallelism", 12));
    }

    @Override // p000.so1
    /* JADX INFO: renamed from: Z */
    public final void mo817Z(qo1 qo1Var, Runnable runnable) {
        f1948l.mo817Z(qo1Var, runnable);
    }

    @Override // p000.so1
    /* JADX INFO: renamed from: b0 */
    public final so1 mo818b0(int i) {
        return jc9.f16054k.mo818b0(i);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        mo840Y(tn2.f34412i, runnable);
    }

    @Override // p000.so1
    public final String toString() {
        return "Dispatchers.IO";
    }

    @Override // p000.xr2
    /* JADX INFO: renamed from: c0 */
    public final Executor mo819c0() {
        return this;
    }
}
