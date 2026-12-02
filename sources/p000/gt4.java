package p000;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class gt4 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ long f11789a = t00.f33165a.objectFieldOffset(gt4.class.getDeclaredField("_cur$volatile"));
    private volatile /* synthetic */ Object _cur$volatile = new it4(8, false);

    /* JADX INFO: renamed from: a */
    public final boolean m4294a(Runnable runnable) {
        gt4 gt4Var;
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f11789a;
            it4 it4Var = (it4) unsafe.getObjectVolatile(this, j);
            int iM5270a = it4Var.m5270a(runnable);
            if (iM5270a == 0) {
                return true;
            }
            if (iM5270a == 1) {
                it4 it4VarM5272c = it4Var.m5272c();
                while (true) {
                    Unsafe unsafe2 = t00.f33165a;
                    gt4Var = this;
                    if (unsafe2.compareAndSwapObject(gt4Var, f11789a, it4Var, it4VarM5272c) || unsafe2.getObjectVolatile(gt4Var, j) != it4Var) {
                        break;
                    }
                    this = gt4Var;
                }
            } else {
                if (iM5270a == 2) {
                    return false;
                }
                gt4Var = this;
            }
            this = gt4Var;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4295b() {
        gt4 gt4Var;
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f11789a;
            it4 it4Var = (it4) unsafe.getObjectVolatile(this, j);
            if (it4Var.m5271b()) {
                return;
            }
            it4 it4VarM5272c = it4Var.m5272c();
            while (true) {
                gt4Var = this;
                if (t00.f33165a.compareAndSwapObject(gt4Var, f11789a, it4Var, it4VarM5272c) || t00.f33165a.getObjectVolatile(gt4Var, j) != it4Var) {
                    break;
                } else {
                    this = gt4Var;
                }
            }
            this = gt4Var;
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m4296c() {
        it4 it4Var = (it4) t00.f33165a.getObjectVolatile(this, f11789a);
        it4Var.getClass();
        long longVolatile = t00.f33165a.getLongVolatile(it4Var, it4.f15153g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    /* JADX INFO: renamed from: d */
    public final Object m4297d() {
        gt4 gt4Var;
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f11789a;
            it4 it4Var = (it4) unsafe.getObjectVolatile(this, j);
            Object objM5273d = it4Var.m5273d();
            if (objM5273d != it4.f15151e) {
                return objM5273d;
            }
            it4 it4VarM5272c = it4Var.m5272c();
            while (true) {
                gt4Var = this;
                if (t00.f33165a.compareAndSwapObject(gt4Var, f11789a, it4Var, it4VarM5272c) || t00.f33165a.getObjectVolatile(gt4Var, j) != it4Var) {
                    break;
                }
                this = gt4Var;
            }
            this = gt4Var;
        }
    }
}
