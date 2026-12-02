package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wo1 extends Thread {

    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f39024q = AtomicIntegerFieldUpdater.newUpdater(wo1.class, "workerCtl$volatile");

    /* JADX INFO: renamed from: r */
    public static final /* synthetic */ long f39025r = t00.f33165a.objectFieldOffset(wo1.class.getDeclaredField("workerCtl$volatile"));

    /* JADX INFO: renamed from: i */
    public final bq9 f39026i;
    private volatile int indexInArray;

    /* JADX INFO: renamed from: j */
    public final ck7 f39027j;

    /* JADX INFO: renamed from: k */
    public xo1 f39028k;

    /* JADX INFO: renamed from: l */
    public long f39029l;

    /* JADX INFO: renamed from: m */
    public long f39030m;

    /* JADX INFO: renamed from: n */
    public int f39031n;
    private volatile Object nextParkedWorker;

    /* JADX INFO: renamed from: o */
    public boolean f39032o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ yo1 f39033p;
    private volatile /* synthetic */ int workerCtl$volatile;

    public wo1(yo1 yo1Var, int i) {
        this.f39033p = yo1Var;
        setDaemon(true);
        setContextClassLoader(yo1.class.getClassLoader());
        this.f39026i = new bq9();
        this.f39027j = new ck7();
        this.f39028k = xo1.f40686l;
        this.nextParkedWorker = yo1.f42124q;
        int iNanoTime = (int) System.nanoTime();
        this.f39031n = iNanoTime == 0 ? 42 : iNanoTime;
        m11599f(i);
    }

    /* JADX INFO: renamed from: a */
    public final tq8 m11594a(boolean z) {
        tq8 tq8VarM11598e;
        tq8 tq8VarM11598e2;
        long j;
        Unsafe unsafe;
        xo1 xo1Var = this.f39028k;
        yo1 yo1Var = this.f39033p;
        tq8 tq8Var = null;
        bq9 bq9Var = this.f39026i;
        xo1 xo1Var2 = xo1.f40683i;
        if (xo1Var != xo1Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = yo1.f42123p;
            do {
                j = atomicLongFieldUpdater.get(yo1Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    bq9Var.getClass();
                    long j2 = bq9.f3142f;
                    loop1: while (true) {
                        Unsafe unsafe2 = t00.f33165a;
                        tq8 tq8Var2 = (tq8) unsafe2.getObjectVolatile(bq9Var, j2);
                        if (tq8Var2 == null || !tq8Var2.f34548j) {
                            int intVolatile = unsafe2.getIntVolatile(bq9Var, bq9.f3141e);
                            int intVolatile2 = unsafe2.getIntVolatile(bq9Var, bq9.f3143g);
                            while (intVolatile != intVolatile2 && t00.f33165a.getIntVolatile(bq9Var, bq9.f3140d) != 0) {
                                intVolatile2--;
                                tq8 tq8VarM1307d = bq9Var.m1307d(intVolatile2, true);
                                if (tq8VarM1307d != null) {
                                    tq8Var = tq8VarM1307d;
                                    break;
                                }
                            }
                            break;
                        }
                        do {
                            unsafe = t00.f33165a;
                            if (unsafe.compareAndSwapObject(bq9Var, bq9.f3142f, tq8Var2, (Object) null)) {
                                tq8Var = tq8Var2;
                                break loop1;
                            }
                        } while (unsafe.getObjectVolatile(bq9Var, j2) == tq8Var2);
                    }
                    if (tq8Var != null) {
                        return tq8Var;
                    }
                    tq8 tq8Var3 = (tq8) yo1Var.f42133n.m4297d();
                    return tq8Var3 == null ? m11602i(1) : tq8Var3;
                }
            } while (!yo1.f42123p.compareAndSet(yo1Var, j, j - 4398046511104L));
            this.f39028k = xo1Var2;
        }
        if (z) {
            boolean z2 = m11597d(yo1Var.f42128i << 1) == 0;
            if (z2 && (tq8VarM11598e2 = m11598e()) != null) {
                return tq8VarM11598e2;
            }
            bq9Var.getClass();
            tq8 tq8VarM1306c = (tq8) t00.f33165a.getAndSetObject(bq9Var, bq9.f3142f, (Object) null);
            if (tq8VarM1306c == null) {
                tq8VarM1306c = bq9Var.m1306c();
            }
            if (tq8VarM1306c != null) {
                return tq8VarM1306c;
            }
            if (!z2 && (tq8VarM11598e = m11598e()) != null) {
                return tq8VarM11598e;
            }
        } else {
            tq8 tq8VarM11598e3 = m11598e();
            if (tq8VarM11598e3 != null) {
                return tq8VarM11598e3;
            }
        }
        return m11602i(3);
    }

    /* JADX INFO: renamed from: b */
    public final int m11595b() {
        return this.indexInArray;
    }

    /* JADX INFO: renamed from: c */
    public final Object m11596c() {
        return this.nextParkedWorker;
    }

    /* JADX INFO: renamed from: d */
    public final int m11597d(int i) {
        int i2 = this.f39031n;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.f39031n = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i5 & i6 : (i5 & Integer.MAX_VALUE) % i;
    }

    /* JADX INFO: renamed from: e */
    public final tq8 m11598e() {
        int iM11597d = m11597d(2);
        yo1 yo1Var = this.f39033p;
        tb3 tb3Var = yo1Var.f42133n;
        tb3 tb3Var2 = yo1Var.f42132m;
        if (iM11597d == 0) {
            tq8 tq8Var = (tq8) tb3Var2.m4297d();
            return tq8Var != null ? tq8Var : (tq8) tb3Var.m4297d();
        }
        tq8 tq8Var2 = (tq8) tb3Var.m4297d();
        return tq8Var2 != null ? tq8Var2 : (tq8) tb3Var2.m4297d();
    }

    /* JADX INFO: renamed from: f */
    public final void m11599f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f39033p.f42131l);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    /* JADX INFO: renamed from: g */
    public final void m11600g(Object obj) {
        this.nextParkedWorker = obj;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m11601h(xo1 xo1Var) {
        xo1 xo1Var2 = this.f39028k;
        boolean z = xo1Var2 == xo1.f40683i;
        if (z) {
            yo1.f42123p.addAndGet(this.f39033p, 4398046511104L);
        }
        if (xo1Var2 != xo1Var) {
            this.f39028k = xo1Var;
        }
        return z;
    }

    /* JADX INFO: renamed from: i */
    public final tq8 m11602i(int i) {
        int i2;
        long j;
        tq8 tq8VarM1306c;
        long j2;
        long j3;
        Unsafe unsafe;
        AtomicLongFieldUpdater atomicLongFieldUpdater = yo1.f42123p;
        yo1 yo1Var = this.f39033p;
        int i3 = (int) (atomicLongFieldUpdater.get(yo1Var) & 2097151);
        tq8 tq8Var = null;
        if (i3 < 2) {
            return null;
        }
        int iM11597d = m11597d(i3);
        int i4 = 0;
        long jMin = Long.MAX_VALUE;
        while (i4 < i3) {
            iM11597d++;
            if (iM11597d > i3) {
                iM11597d = 1;
            }
            wo1 wo1Var = (wo1) yo1Var.f42134o.m12245b(iM11597d);
            if (wo1Var == null || wo1Var == this) {
                i2 = i3;
            } else {
                bq9 bq9Var = wo1Var.f39026i;
                bq9Var.getClass();
                if (i != 3) {
                    boolean z = i == 1;
                    Unsafe unsafe2 = t00.f33165a;
                    j = 0;
                    int intVolatile = unsafe2.getIntVolatile(bq9Var, bq9.f3141e);
                    int intVolatile2 = unsafe2.getIntVolatile(bq9Var, bq9.f3143g);
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i3;
                                if (t00.f33165a.getIntVolatile(bq9Var, bq9.f3140d) == 0) {
                                }
                            } else {
                                i2 = i3;
                            }
                            int i5 = intVolatile + 1;
                            tq8 tq8VarM1307d = bq9Var.m1307d(intVolatile, z);
                            if (tq8VarM1307d != null) {
                                tq8VarM1306c = tq8VarM1307d;
                                break;
                            }
                            intVolatile = i5;
                            i3 = i2;
                        } else {
                            i2 = i3;
                        }
                        tq8VarM1306c = tq8Var;
                        break;
                    }
                } else {
                    tq8VarM1306c = bq9Var.m1306c();
                    i2 = i3;
                    j = 0;
                }
                ck7 ck7Var = this.f39027j;
                if (tq8VarM1306c == null) {
                    j2 = -1;
                    long j4 = bq9.f3142f;
                    while (true) {
                        tq8 tq8Var2 = (tq8) t00.f33165a.getObjectVolatile(bq9Var, j4);
                        if (tq8Var2 != null) {
                            if (((tq8Var2.f34548j ? 1 : 2) & i) != 0) {
                                ar8.f1576f.getClass();
                                bq9 bq9Var2 = bq9Var;
                                long jNanoTime = System.nanoTime() - tq8Var2.f34547i;
                                long j5 = ar8.f1572b;
                                if (jNanoTime < j5) {
                                    j3 = j5 - jNanoTime;
                                    break;
                                }
                                do {
                                    unsafe = t00.f33165a;
                                    if (unsafe.compareAndSwapObject(bq9Var2, bq9.f3142f, tq8Var2, (Object) null)) {
                                        ck7Var.f4584i = tq8Var2;
                                        j3 = -1;
                                        break;
                                    }
                                } while (unsafe.getObjectVolatile(bq9Var2, j4) == tq8Var2);
                                bq9Var = bq9Var2;
                            }
                        }
                        j3 = -2;
                        break;
                    }
                } else {
                    ck7Var.f4584i = tq8VarM1306c;
                    j3 = -1;
                    j2 = -1;
                }
                if (j3 == j2) {
                    tq8 tq8Var3 = (tq8) ck7Var.f4584i;
                    ck7Var.f4584i = null;
                    return tq8Var3;
                }
                if (j3 > j) {
                    jMin = Math.min(jMin, j3);
                }
            }
            i4++;
            i3 = i2;
            tq8Var = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.f39030m = jMin;
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x011e A[DONT_GENERATE] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        loop0: while (true) {
            boolean z = false;
            while (true) {
                if (!this.f39033p.isTerminated()) {
                    xo1 xo1Var = this.f39028k;
                    xo1 xo1Var2 = xo1.f40687m;
                    if (xo1Var == xo1Var2) {
                        break loop0;
                    }
                    tq8 tq8VarM11594a = m11594a(this.f39032o);
                    long j = 0;
                    if (tq8VarM11594a != null) {
                        this.f39030m = 0L;
                        yo1 yo1Var = this.f39033p;
                        this.f39029l = 0L;
                        if (this.f39028k == xo1.f40685k) {
                            this.f39028k = xo1.f40684j;
                        }
                        if (!tq8VarM11594a.f34548j) {
                            try {
                                tq8VarM11594a.run();
                                break;
                            } catch (Throwable th) {
                                Thread threadCurrentThread = Thread.currentThread();
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                                break;
                            }
                        }
                        if (m11601h(xo1.f40684j) && !yo1Var.m12691p() && !yo1Var.m12690l(t00.f33165a.getLongVolatile(yo1Var, yo1.f42126s))) {
                            yo1Var.m12691p();
                        }
                        try {
                            tq8VarM11594a.run();
                        } catch (Throwable th2) {
                            Thread threadCurrentThread2 = Thread.currentThread();
                            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                        }
                        yo1.f42123p.addAndGet(yo1Var, -2097152L);
                        if (this.f39028k == xo1Var2) {
                            break;
                        }
                        this.f39028k = xo1.f40686l;
                        break;
                    }
                    this.f39032o = false;
                    if (this.f39030m == 0) {
                        Object obj = this.nextParkedWorker;
                        jl9 jl9Var = yo1.f42124q;
                        if (obj != jl9Var) {
                            t00.f33165a.putIntVolatile(this, f39025r, -1);
                            while (this.nextParkedWorker != yo1.f42124q) {
                                Unsafe unsafe = t00.f33165a;
                                long j2 = f39025r;
                                if (unsafe.getIntVolatile(this, j2) == -1 && !this.f39033p.isTerminated()) {
                                    xo1 xo1Var3 = this.f39028k;
                                    xo1 xo1Var4 = xo1.f40687m;
                                    if (xo1Var3 == xo1Var4) {
                                        break;
                                    }
                                    m11601h(xo1.f40685k);
                                    Thread.interrupted();
                                    if (this.f39029l == j) {
                                        this.f39029l = System.nanoTime() + this.f39033p.f42130k;
                                    }
                                    LockSupport.parkNanos(this.f39033p.f42130k);
                                    if (System.nanoTime() - this.f39029l >= j) {
                                        this.f39029l = j;
                                        yo1 yo1Var2 = this.f39033p;
                                        synchronized (yo1Var2.f42134o) {
                                            if (!yo1Var2.isTerminated()) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater = yo1.f42123p;
                                                if (((int) (atomicLongFieldUpdater.get(yo1Var2) & 2097151)) > yo1Var2.f42128i && unsafe.compareAndSwapInt(this, j2, -1, 1)) {
                                                    int i = this.indexInArray;
                                                    m11599f(0);
                                                    yo1Var2.m12689j(this, i, 0);
                                                    int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(yo1Var2) & 2097151);
                                                    if (andDecrement != i) {
                                                        Object objM12245b = yo1Var2.f42134o.m12245b(andDecrement);
                                                        objM12245b.getClass();
                                                        wo1 wo1Var = (wo1) objM12245b;
                                                        yo1Var2.f42134o.m12246c(i, wo1Var);
                                                        wo1Var.m11599f(i);
                                                        yo1Var2.m12689j(wo1Var, andDecrement, i);
                                                    }
                                                    yo1Var2.f42134o.m12246c(andDecrement, null);
                                                    this.f39028k = xo1Var4;
                                                }
                                            }
                                        }
                                    }
                                    j = 0;
                                } else {
                                    break;
                                }
                            }
                        } else {
                            yo1 yo1Var3 = this.f39033p;
                            if (this.nextParkedWorker == jl9Var) {
                                while (true) {
                                    Unsafe unsafe2 = t00.f33165a;
                                    long j3 = yo1.f42127t;
                                    long longVolatile = unsafe2.getLongVolatile(yo1Var3, j3);
                                    int i2 = this.indexInArray;
                                    this.nextParkedWorker = yo1Var3.f42134o.m12245b((int) (longVolatile & 2097151));
                                    yo1 yo1Var4 = yo1Var3;
                                    if (!unsafe2.compareAndSwapLong(yo1Var4, j3, longVolatile, ((longVolatile + 2097152) & (-2097152)) | ((long) i2))) {
                                        yo1Var3 = yo1Var4;
                                    }
                                }
                            }
                        }
                    } else {
                        if (z) {
                            m11601h(xo1.f40685k);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f39030m);
                            this.f39030m = 0L;
                            break;
                        }
                        z = true;
                    }
                } else {
                    break loop0;
                }
            }
        }
        m11601h(xo1.f40687m);
    }
}
