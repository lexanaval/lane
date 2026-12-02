package p000;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lr2 extends gr2 implements h32 {

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ long f20260o;

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ long f20261p;

    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ long f20262q;

    /* JADX INFO: renamed from: r */
    public static final /* synthetic */ int f20263r = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = t00.f33165a;
        f20262q = unsafe.objectFieldOffset(lr2.class.getDeclaredField("_queue$volatile"));
        f20260o = unsafe.objectFieldOffset(lr2.class.getDeclaredField("_delayed$volatile"));
        f20261p = unsafe.objectFieldOffset(lr2.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override // p000.h32
    /* JADX INFO: renamed from: H */
    public final void mo3039H(long j, t61 t61Var) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            hr2 hr2Var = new hr2(this, j2 + jNanoTime, t61Var);
            m6985n0(jNanoTime, hr2Var);
            t61Var.m10091y(new i61(hr2Var, (byte) 2));
        }
    }

    @Override // p000.so1
    /* JADX INFO: renamed from: Y */
    public final void mo840Y(qo1 qo1Var, Runnable runnable) {
        mo5911h0(runnable);
    }

    @Override // p000.gr2
    /* JADX INFO: renamed from: f0 */
    public final long mo4262f0() {
        Unsafe unsafe;
        lr2 lr2Var;
        Unsafe unsafe2;
        Runnable runnable;
        jr2 jr2Var;
        jl9 jl9Var = x11.f39562k;
        long j = f20262q;
        if (!m4263g0()) {
            m6982i0();
            loop0: while (true) {
                unsafe = t00.f33165a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile == null) {
                    lr2Var = this;
                } else if (objectVolatile instanceof it4) {
                    it4 it4Var = (it4) objectVolatile;
                    Object objM5273d = it4Var.m5273d();
                    if (objM5273d != it4.f15151e) {
                        Runnable runnable2 = (Runnable) objM5273d;
                        lr2Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    it4 it4VarM5272c = it4Var.m5272c();
                    while (true) {
                        Unsafe unsafe3 = t00.f33165a;
                        lr2Var = this;
                        if (unsafe3.compareAndSwapObject(lr2Var, f20262q, objectVolatile, it4VarM5272c) || unsafe3.getObjectVolatile(lr2Var, j) != objectVolatile) {
                            break;
                        }
                        this = lr2Var;
                    }
                    this = lr2Var;
                } else {
                    lr2Var = this;
                    if (objectVolatile != jl9Var) {
                        do {
                            unsafe2 = t00.f33165a;
                            if (unsafe2.compareAndSwapObject(lr2Var, f20262q, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(lr2Var, j) == objectVolatile);
                        this = lr2Var;
                    }
                }
                unsafe2 = unsafe;
                runnable = null;
                break;
            }
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            g00 g00Var = lr2Var.f11676m;
            if (((g00Var == null || g00Var.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(lr2Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof it4) {
                        long longVolatile = unsafe2.getLongVolatile((it4) objectVolatile2, it4.f15153g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == jl9Var) {
                        return Long.MAX_VALUE;
                    }
                }
                kr2 kr2Var = (kr2) unsafe.getObjectVolatile(lr2Var, f20260o);
                if (kr2Var != null) {
                    synchronized (kr2Var) {
                        jr2[] jr2VarArr = kr2Var.f5278a;
                        jr2Var = jr2VarArr != null ? jr2VarArr[0] : null;
                    }
                    if (jr2Var != null) {
                        long jNanoTime = jr2Var.f16702i - System.nanoTime();
                        if (jNanoTime >= 0) {
                            return jNanoTime;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    /* JADX INFO: renamed from: h0 */
    public void mo5911h0(Runnable runnable) {
        m6982i0();
        if (!m6983j0(runnable)) {
            k02.f17098s.mo5911h0(runnable);
            return;
        }
        Thread threadMo3205k0 = mo3205k0();
        if (Thread.currentThread() != threadMo3205k0) {
            LockSupport.unpark(threadMo3205k0);
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final void m6982i0() {
        jr2 jr2VarM2172c;
        kr2 kr2Var = (kr2) t00.f33165a.getObjectVolatile(this, f20260o);
        if (kr2Var == null || kr2Var.m2171b() == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (kr2Var) {
                jr2[] jr2VarArr = kr2Var.f5278a;
                jr2VarM2172c = null;
                jr2 jr2Var = jr2VarArr != null ? jr2VarArr[0] : null;
                if (jr2Var != null) {
                    if (jNanoTime - jr2Var.f16702i >= 0 ? m6983j0(jr2Var) : false) {
                        jr2VarM2172c = kr2Var.m2172c(0);
                    }
                }
            }
        } while (jr2VarM2172c != null);
    }

    /* JADX INFO: renamed from: j0 */
    public final boolean m6983j0(Runnable runnable) {
        Unsafe unsafe;
        Unsafe unsafe2;
        Unsafe unsafe3;
        while (true) {
            Unsafe unsafe4 = t00.f33165a;
            long j = f20262q;
            Object objectVolatile = unsafe4.getObjectVolatile(this, j);
            if (unsafe4.getIntVolatile(this, f20261p) == 1) {
                return false;
            }
            if (objectVolatile == null) {
                do {
                    unsafe = t00.f33165a;
                    if (unsafe.compareAndSwapObject(this, f20262q, (Object) null, runnable)) {
                        return true;
                    }
                } while (unsafe.getObjectVolatile(this, j) == null);
            } else if (objectVolatile instanceof it4) {
                it4 it4Var = (it4) objectVolatile;
                int iM5270a = it4Var.m5270a(runnable);
                if (iM5270a == 0) {
                    return true;
                }
                if (iM5270a == 1) {
                    it4 it4VarM5272c = it4Var.m5272c();
                    do {
                        unsafe2 = t00.f33165a;
                        if (unsafe2.compareAndSwapObject(this, f20262q, objectVolatile, it4VarM5272c)) {
                            break;
                        }
                    } while (unsafe2.getObjectVolatile(this, j) == objectVolatile);
                } else if (iM5270a == 2) {
                    return false;
                }
            } else {
                if (objectVolatile == x11.f39562k) {
                    return false;
                }
                it4 it4Var2 = new it4(8, true);
                it4Var2.m5270a((Runnable) objectVolatile);
                it4Var2.m5270a(runnable);
                do {
                    unsafe3 = t00.f33165a;
                    if (unsafe3.compareAndSwapObject(this, f20262q, objectVolatile, it4Var2)) {
                        return true;
                    }
                } while (unsafe3.getObjectVolatile(this, j) == objectVolatile);
            }
        }
    }

    /* JADX INFO: renamed from: k0 */
    public abstract Thread mo3205k0();

    /* JADX INFO: renamed from: l0 */
    public final boolean m6984l0() {
        g00 g00Var = this.f11676m;
        if (g00Var != null ? g00Var.isEmpty() : true) {
            Unsafe unsafe = t00.f33165a;
            kr2 kr2Var = (kr2) unsafe.getObjectVolatile(this, f20260o);
            if (kr2Var != null && kr2Var.m2171b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, f20262q);
            if (objectVolatile != null) {
                if (objectVolatile instanceof it4) {
                    long longVolatile = unsafe.getLongVolatile((it4) objectVolatile, it4.f15153g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == x11.f39562k) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: m0 */
    public void mo5912m0(long j, jr2 jr2Var) {
        k02.f17098s.m6985n0(j, jr2Var);
    }

    /* JADX INFO: renamed from: n0 */
    public final void m6985n0(long j, jr2 jr2Var) {
        lr2 lr2Var;
        int iM5836c;
        Unsafe unsafe;
        Thread threadMo3205k0;
        long j2 = f20260o;
        Unsafe unsafe2 = t00.f33165a;
        if (unsafe2.getIntVolatile(this, f20261p) == 1) {
            lr2Var = this;
            iM5836c = 1;
        } else {
            kr2 kr2Var = (kr2) unsafe2.getObjectVolatile(this, j2);
            if (kr2Var == null) {
                kr2 kr2Var2 = new kr2();
                kr2Var2.f18504c = j;
                while (true) {
                    unsafe = t00.f33165a;
                    lr2Var = this;
                    if (unsafe.compareAndSwapObject(lr2Var, f20260o, (Object) null, kr2Var2) || unsafe.getObjectVolatile(lr2Var, j2) != null) {
                        break;
                    } else {
                        this = lr2Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(lr2Var, j2);
                objectVolatile.getClass();
                kr2Var = (kr2) objectVolatile;
                unsafe2 = unsafe;
            } else {
                lr2Var = this;
            }
            iM5836c = jr2Var.m5836c(j, kr2Var, lr2Var);
        }
        if (iM5836c != 0) {
            if (iM5836c == 1) {
                lr2Var.mo5912m0(j, jr2Var);
                return;
            } else {
                if (iM5836c != 2) {
                    fr2.m3619r("unexpected result");
                    return;
                }
                return;
            }
        }
        kr2 kr2Var3 = (kr2) unsafe2.getObjectVolatile(lr2Var, j2);
        jr2 jr2Var2 = null;
        if (kr2Var3 != null) {
            synchronized (kr2Var3) {
                jr2[] jr2VarArr = kr2Var3.f5278a;
                jr2Var2 = jr2VarArr != null ? jr2VarArr[0] : null;
            }
        }
        if (jr2Var2 != jr2Var || Thread.currentThread() == (threadMo3205k0 = lr2Var.mo3205k0())) {
            return;
        }
        LockSupport.unpark(threadMo3205k0);
    }

    @Override // p000.gr2
    public void shutdown() {
        jl9 jl9Var;
        Unsafe unsafe;
        jr2 jr2VarM2172c;
        zx8.f44065a.set(null);
        t00.f33165a.putIntVolatile(this, f20261p, 1);
        jl9 jl9Var2 = x11.f39562k;
        long j = f20262q;
        loop0: while (true) {
            Object objectVolatile = t00.f33165a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                jl9Var = jl9Var2;
                if (!(objectVolatile instanceof it4)) {
                    if (objectVolatile == jl9Var) {
                        break;
                    }
                    it4 it4Var = new it4(8, true);
                    it4Var.m5270a((Runnable) objectVolatile);
                    do {
                        unsafe = t00.f33165a;
                        if (unsafe.compareAndSwapObject(this, f20262q, objectVolatile, it4Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    jl9Var2 = jl9Var;
                } else {
                    ((it4) objectVolatile).m5271b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = t00.f33165a;
                    jl9Var = jl9Var2;
                    if (!unsafe2.compareAndSwapObject(this, f20262q, (Object) null, jl9Var2)) {
                        if (unsafe2.getObjectVolatile(this, j) != null) {
                            break;
                        } else {
                            jl9Var2 = jl9Var;
                        }
                    } else {
                        break loop0;
                    }
                }
                jl9Var2 = jl9Var;
            }
        }
        while (mo4262f0() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            kr2 kr2Var = (kr2) t00.f33165a.getObjectVolatile(this, f20260o);
            if (kr2Var == null) {
                return;
            }
            synchronized (kr2Var) {
                jr2VarM2172c = kr2Var.m2171b() > 0 ? kr2Var.m2172c(0) : null;
            }
            if (jr2VarM2172c == null) {
                return;
            } else {
                mo5912m0(jNanoTime, jr2VarM2172c);
            }
        }
    }
}
