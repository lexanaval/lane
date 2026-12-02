package p000;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yo1 implements Executor, Closeable {

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ AtomicLongFieldUpdater f42123p;

    /* JADX INFO: renamed from: q */
    public static final jl9 f42124q;

    /* JADX INFO: renamed from: r */
    public static final /* synthetic */ long f42125r;

    /* JADX INFO: renamed from: s */
    public static final /* synthetic */ long f42126s;

    /* JADX INFO: renamed from: t */
    public static final /* synthetic */ long f42127t;
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;

    /* JADX INFO: renamed from: i */
    public final int f42128i;

    /* JADX INFO: renamed from: j */
    public final int f42129j;

    /* JADX INFO: renamed from: k */
    public final long f42130k;

    /* JADX INFO: renamed from: l */
    public final String f42131l;

    /* JADX INFO: renamed from: m */
    public final tb3 f42132m;

    /* JADX INFO: renamed from: n */
    public final tb3 f42133n;

    /* JADX INFO: renamed from: o */
    public final xn7 f42134o;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    static {
        Unsafe unsafe = t00.f33165a;
        f42127t = unsafe.objectFieldOffset(yo1.class.getDeclaredField("parkedWorkersStack$volatile"));
        f42123p = AtomicLongFieldUpdater.newUpdater(yo1.class, "controlState$volatile");
        f42126s = unsafe.objectFieldOffset(yo1.class.getDeclaredField("controlState$volatile"));
        f42125r = unsafe.objectFieldOffset(yo1.class.getDeclaredField("_isTerminated$volatile"));
        f42124q = new jl9("NOT_IN_STACK", (byte) 23);
    }

    public yo1(int i, int i2, long j, String str) {
        this.f42128i = i;
        this.f42129j = i2;
        this.f42130k = j;
        this.f42131l = str;
        if (i < 1) {
            fr2.m3611j(tc5.m10168k(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            fr2.m3611j(tc5.m10167j(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            fr2.m3611j(tc5.m10168k(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            fr2.m3611j(ml1.m7222j(j, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.f42132m = new tb3();
        this.f42133n = new tb3();
        this.f42134o = new xn7((i + 1) << 1);
        this.controlState$volatile = ((long) i) << 42;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m12686i(yo1 yo1Var, Runnable runnable, int i) {
        yo1Var.m12688g(runnable, false, (i & 4) == 0);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x008b  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int longVolatile;
        tq8 tq8VarM11594a;
        Unsafe unsafe = t00.f33165a;
        if (unsafe.compareAndSwapInt(this, f42125r, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            wo1 wo1Var = threadCurrentThread instanceof wo1 ? (wo1) threadCurrentThread : null;
            if (wo1Var == null || wo1Var.f39033p != this) {
                wo1Var = null;
            }
            synchronized (this.f42134o) {
                longVolatile = (int) (unsafe.getLongVolatile(this, f42126s) & 2097151);
            }
            if (1 <= longVolatile) {
                int i = 1;
                while (true) {
                    Object objM12245b = this.f42134o.m12245b(i);
                    objM12245b.getClass();
                    wo1 wo1Var2 = (wo1) objM12245b;
                    if (wo1Var2 != wo1Var) {
                        while (wo1Var2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(wo1Var2);
                            wo1Var2.join(10000L);
                        }
                        bq9 bq9Var = wo1Var2.f39026i;
                        tb3 tb3Var = this.f42133n;
                        bq9Var.getClass();
                        tq8 tq8Var = (tq8) t00.f33165a.getAndSetObject(bq9Var, bq9.f3142f, (Object) null);
                        if (tq8Var != null) {
                            tb3Var.m4294a(tq8Var);
                        }
                        while (true) {
                            tq8 tq8VarM1306c = bq9Var.m1306c();
                            if (tq8VarM1306c == null) {
                                break;
                            } else {
                                tb3Var.m4294a(tq8VarM1306c);
                            }
                        }
                    }
                    if (i == longVolatile) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            this.f42133n.m4295b();
            this.f42132m.m4295b();
            while (true) {
                if (wo1Var != null) {
                    tq8VarM11594a = wo1Var.m11594a(true);
                    if (tq8VarM11594a == null) {
                        tq8VarM11594a = (tq8) this.f42132m.m4297d();
                        if (tq8VarM11594a == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    tq8VarM11594a = (tq8) this.f42132m.m4297d();
                    if (tq8VarM11594a == null && (tq8VarM11594a = (tq8) this.f42133n.m4297d()) == null) {
                        break;
                    }
                }
                try {
                    tq8VarM11594a.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (wo1Var != null) {
                wo1Var.m11601h(xo1.f40687m);
            }
            Unsafe unsafe2 = t00.f33165a;
            unsafe2.putLongVolatile(this, f42127t, 0L);
            unsafe2.putLongVolatile(this, f42126s, 0L);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        m12686i(this, runnable, 6);
    }

    /* JADX INFO: renamed from: f */
    public final int m12687f() {
        synchronized (this.f42134o) {
            if (isTerminated()) {
                return -1;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater = f42123p;
            Unsafe unsafe = t00.f33165a;
            long j = f42126s;
            long longVolatile = unsafe.getLongVolatile(this, j);
            int i = (int) (longVolatile & 2097151);
            int i2 = i - ((int) ((longVolatile & 4398044413952L) >> 21));
            if (i2 < 0) {
                i2 = 0;
            }
            if (i2 >= this.f42128i || i >= this.f42129j) {
                return 0;
            }
            int longVolatile2 = ((int) (unsafe.getLongVolatile(this, j) & 2097151)) + 1;
            if (longVolatile2 <= 0 || this.f42134o.m12245b(longVolatile2) != null) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            wo1 wo1Var = new wo1(this, longVolatile2);
            this.f42134o.m12246c(longVolatile2, wo1Var);
            if (longVolatile2 != ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int i3 = i2 + 1;
            wo1Var.start();
            return i3;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m12688g(Runnable runnable, boolean z, boolean z2) {
        tq8 xq8Var;
        xo1 xo1Var;
        ar8.f1576f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof tq8) {
            xq8Var = (tq8) runnable;
            xq8Var.f34547i = jNanoTime;
            xq8Var.f34548j = z;
        } else {
            xq8Var = new xq8(runnable, jNanoTime, z);
        }
        boolean z3 = xq8Var.f34548j;
        long jAddAndGet = z3 ? f42123p.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        wo1 wo1Var = threadCurrentThread instanceof wo1 ? (wo1) threadCurrentThread : null;
        if (wo1Var == null || wo1Var.f39033p != this) {
            wo1Var = null;
        }
        if (wo1Var != null && (xo1Var = wo1Var.f39028k) != xo1.f40687m && (xq8Var.f34548j || xo1Var != xo1.f40684j)) {
            wo1Var.f39032o = true;
            bq9 bq9Var = wo1Var.f39026i;
            if (z2) {
                xq8Var = bq9Var.m1304a(xq8Var);
            } else {
                bq9Var.getClass();
                tq8 tq8Var = (tq8) t00.f33165a.getAndSetObject(bq9Var, bq9.f3142f, xq8Var);
                xq8Var = tq8Var == null ? null : bq9Var.m1304a(tq8Var);
            }
        }
        if (xq8Var != null) {
            if (!(xq8Var.f34548j ? this.f42133n.m4294a(xq8Var) : this.f42132m.m4294a(xq8Var))) {
                throw new RejectedExecutionException(ov6.m8187o(new StringBuilder(), this.f42131l, " was terminated"));
            }
        }
        if (z3) {
            if (m12691p() || m12690l(jAddAndGet)) {
                return;
            }
            m12691p();
            return;
        }
        if (m12691p() || m12690l(t00.f33165a.getLongVolatile(this, f42126s))) {
            return;
        }
        m12691p();
    }

    public final boolean isTerminated() {
        return t00.f33165a.getIntVolatile(this, f42125r) == 1;
    }

    /* JADX INFO: renamed from: j */
    public final void m12689j(wo1 wo1Var, int i, int i2) {
        while (true) {
            long longVolatile = t00.f33165a.getLongVolatile(this, f42127t);
            int i3 = (int) (2097151 & longVolatile);
            long j = (2097152 + longVolatile) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object objM11596c = wo1Var.m11596c();
                    while (true) {
                        if (objM11596c == f42124q) {
                            i3 = -1;
                            break;
                        }
                        if (objM11596c == null) {
                            i3 = 0;
                            break;
                        }
                        wo1 wo1Var2 = (wo1) objM11596c;
                        int iM11595b = wo1Var2.m11595b();
                        if (iM11595b != 0) {
                            i3 = iM11595b;
                            break;
                        }
                        objM11596c = wo1Var2.m11596c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                yo1 yo1Var = this;
                if (t00.f33165a.compareAndSwapLong(yo1Var, f42127t, longVolatile, j | ((long) i3))) {
                    return;
                } else {
                    this = yo1Var;
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m12690l(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.f42128i;
        if (i < i2) {
            int iM12687f = m12687f();
            if (iM12687f == 1 && i2 > 1) {
                m12687f();
            }
            if (iM12687f > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m12691p() {
        yo1 yo1Var;
        jl9 jl9Var;
        int iM11595b;
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f42127t;
            long longVolatile = unsafe.getLongVolatile(this, j);
            wo1 wo1Var = (wo1) this.f42134o.m12245b((int) (2097151 & longVolatile));
            if (wo1Var == null) {
                wo1Var = null;
                yo1Var = this;
            } else {
                long j2 = (2097152 + longVolatile) & (-2097152);
                Object objM11596c = wo1Var.m11596c();
                while (true) {
                    jl9Var = f42124q;
                    if (objM11596c == jl9Var) {
                        iM11595b = -1;
                        break;
                    }
                    if (objM11596c == null) {
                        iM11595b = 0;
                        break;
                    }
                    wo1 wo1Var2 = (wo1) objM11596c;
                    iM11595b = wo1Var2.m11595b();
                    if (iM11595b != 0) {
                        break;
                    }
                    objM11596c = wo1Var2.m11596c();
                    unsafe = unsafe;
                    this = this;
                }
                if (iM11595b >= 0) {
                    yo1 yo1Var2 = this;
                    boolean zCompareAndSwapLong = unsafe.compareAndSwapLong(yo1Var2, j, longVolatile, j2 | ((long) iM11595b));
                    yo1Var = yo1Var2;
                    if (zCompareAndSwapLong) {
                        wo1Var.m11600g(jl9Var);
                    }
                    this = yo1Var;
                } else {
                    continue;
                }
            }
            if (wo1Var == null) {
                return false;
            }
            if (wo1.f39024q.compareAndSet(wo1Var, -1, 0)) {
                LockSupport.unpark(wo1Var);
                return true;
            }
            this = yo1Var;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        xn7 xn7Var = this.f42134o;
        int iM12244a = xn7Var.m12244a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < iM12244a; i6++) {
            wo1 wo1Var = (wo1) xn7Var.m12245b(i6);
            if (wo1Var != null) {
                bq9 bq9Var = wo1Var.f39026i;
                bq9Var.getClass();
                Object objectVolatile = t00.f33165a.getObjectVolatile(bq9Var, bq9.f3142f);
                int iM1305b = bq9Var.m1305b();
                if (objectVolatile != null) {
                    iM1305b++;
                }
                int iOrdinal = wo1Var.f39028k.ordinal();
                if (iOrdinal == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iM1305b);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iOrdinal == 1) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iM1305b);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iOrdinal == 2) {
                    i3++;
                } else if (iOrdinal == 3) {
                    i4++;
                    if (iM1305b > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(iM1305b);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (iOrdinal != 4) {
                        fr2.m3615n();
                        return null;
                    }
                    i5++;
                }
            }
        }
        long longVolatile = t00.f33165a.getLongVolatile(this, f42126s);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f42131l);
        sb4.append('@');
        sb4.append(iz1.m5334B(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.f42128i;
        sb4.append(i7);
        sb4.append(", max = ");
        sb4.append(this.f42129j);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i);
        sb4.append(", blocking = ");
        sb4.append(i2);
        sb4.append(", parked = ");
        sb4.append(i3);
        sb4.append(", dormant = ");
        sb4.append(i4);
        sb4.append(", terminated = ");
        sb4.append(i5);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.f42132m.m4296c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f42133n.m4296c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & longVolatile));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & longVolatile) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i7 - ((int) ((longVolatile & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
