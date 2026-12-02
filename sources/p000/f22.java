package p000;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f22 extends xr2 {

    /* JADX INFO: renamed from: l */
    public static final f22 f8739l;

    /* JADX INFO: renamed from: k */
    public yo1 f8740k;

    static {
        int i = ar8.f1573c;
        int i2 = ar8.f1574d;
        long j = ar8.f1575e;
        String str = ar8.f1571a;
        f22 f22Var = new f22();
        f22Var.f8740k = new yo1(i, i2, j, str);
        f8739l = f22Var;
    }

    @Override // p000.so1
    /* JADX INFO: renamed from: Y */
    public final void mo840Y(qo1 qo1Var, Runnable runnable) {
        yo1.m12686i(this.f8740k, runnable, 6);
    }

    @Override // p000.so1
    /* JADX INFO: renamed from: Z */
    public final void mo817Z(qo1 qo1Var, Runnable runnable) {
        yo1.m12686i(this.f8740k, runnable, 2);
    }

    @Override // p000.so1
    /* JADX INFO: renamed from: b0 */
    public final so1 mo818b0(int i) {
        ds7.m2495n(i);
        return i >= ar8.f1573c ? this : super.mo818b0(i);
    }

    @Override // p000.xr2
    /* JADX INFO: renamed from: c0 */
    public final Executor mo819c0() {
        return this.f8740k;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // p000.so1
    public final String toString() {
        return "Dispatchers.Default";
    }
}
