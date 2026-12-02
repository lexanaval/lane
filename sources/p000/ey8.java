package p000;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ey8 extends s34 {

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ long f8597o = t00.f33165a.objectFieldOffset(ey8.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ int _state$volatile;

    /* JADX INFO: renamed from: m */
    public final Thread f8598m = Thread.currentThread();

    /* JADX INFO: renamed from: n */
    public z92 f8599n;

    /* JADX INFO: renamed from: p */
    public static void m3206p(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // p000.s34
    /* JADX INFO: renamed from: m */
    public final boolean mo995m() {
        return true;
    }

    @Override // p000.s34
    /* JADX INFO: renamed from: n */
    public final void mo996n(Throwable th) {
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f8597o;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1 || intVolatile == 2 || intVolatile == 3) {
                    return;
                }
                m3206p(intVolatile);
                throw null;
            }
            ey8 ey8Var = this;
            if (unsafe.compareAndSwapInt(ey8Var, f8597o, intVolatile, 2)) {
                ey8Var.f8598m.interrupt();
                unsafe.putIntVolatile(ey8Var, j, 3);
                return;
            }
            this = ey8Var;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m3207o() {
        ey8 ey8Var;
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f8597o;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == 0) {
                ey8Var = this;
                if (unsafe.compareAndSwapInt(ey8Var, j, intVolatile, 1)) {
                    z92 z92Var = ey8Var.f8599n;
                    if (z92Var != null) {
                        z92Var.mo1627a();
                        return;
                    }
                    return;
                }
            } else {
                if (intVolatile != 2) {
                    if (intVolatile == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        m3206p(intVolatile);
                        throw null;
                    }
                }
                ey8Var = this;
            }
            this = ey8Var;
        }
    }
}
