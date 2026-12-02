package p000;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g91 extends s34 {

    /* JADX INFO: renamed from: m */
    public final t61 f10723m;

    public g91(t61 t61Var) {
        this.f10723m = t61Var;
    }

    @Override // p000.s34
    /* JADX INFO: renamed from: m */
    public final boolean mo995m() {
        return true;
    }

    @Override // p000.s34
    /* JADX INFO: renamed from: n */
    public final void mo996n(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        b44 b44VarM9571l = m9571l();
        t61 t61Var = this.f10723m;
        Throwable thMo10054s = t61Var.mo10054s(b44VarM9571l);
        if (t61Var.m10076A()) {
            j92 j92Var = (j92) t61Var.f33423l;
            long j = j92.f15913p;
            loop0: while (true) {
                Object objectVolatile = t00.f33165a.getObjectVolatile(j92Var, j);
                jl9 jl9Var = jo7.f16537k;
                if (z14.m12812k(objectVolatile, jl9Var)) {
                    do {
                        unsafe = t00.f33165a;
                        if (unsafe.compareAndSwapObject(j92Var, j92.f15913p, jl9Var, thMo10054s)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(j92Var, j) == jl9Var);
                } else {
                    if (objectVolatile instanceof Throwable) {
                        return;
                    }
                    do {
                        unsafe2 = t00.f33165a;
                        if (unsafe2.compareAndSwapObject(j92Var, j92.f15913p, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(j92Var, j) == objectVolatile);
                }
            }
        }
        t61Var.mo9633a(thMo10054s);
        if (t61Var.m10076A()) {
            return;
        }
        t61Var.m10084o();
    }
}
