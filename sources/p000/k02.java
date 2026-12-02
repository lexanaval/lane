package p000;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k02 extends lr2 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: s */
    public static final k02 f17098s;

    /* JADX INFO: renamed from: t */
    public static final long f17099t;

    static {
        Long l;
        k02 k02Var = new k02();
        f17098s = k02Var;
        k02Var.m4261e0(false);
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        f17099t = TimeUnit.MILLISECONDS.toNanos(l.longValue());
    }

    @Override // p000.h32
    /* JADX INFO: renamed from: f */
    public final z92 mo3042f(long j, Runnable runnable, qo1 qo1Var) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 >= 4611686018427387903L) {
            return qm5.f28993i;
        }
        long jNanoTime = System.nanoTime();
        ir2 ir2Var = new ir2(j2 + jNanoTime, runnable);
        m6985n0(jNanoTime, ir2Var);
        return ir2Var;
    }

    @Override // p000.lr2
    /* JADX INFO: renamed from: h0 */
    public final void mo5911h0(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.mo5911h0(runnable);
    }

    @Override // p000.lr2
    /* JADX INFO: renamed from: k0 */
    public final Thread mo3205k0() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(f17098s.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // p000.lr2
    /* JADX INFO: renamed from: m0 */
    public final void mo5912m0(long j, jr2 jr2Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    /* JADX INFO: renamed from: o0 */
    public final synchronized void m5913o0() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            Unsafe unsafe = t00.f33165a;
            unsafe.putObjectVolatile(this, lr2.f20262q, (Object) null);
            unsafe.putObjectVolatile(this, lr2.f20260o, (Object) null);
            notifyAll();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        zx8.f44065a.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    _thread = null;
                    m5913o0();
                    if (m6984l0()) {
                        return;
                    }
                } else {
                    debugStatus = 1;
                    notifyAll();
                    long j = Long.MAX_VALUE;
                    while (true) {
                        Thread.interrupted();
                        long jMo4262f0 = mo4262f0();
                        if (jMo4262f0 == Long.MAX_VALUE) {
                            long jNanoTime = System.nanoTime();
                            if (j == Long.MAX_VALUE) {
                                j = f17099t + jNanoTime;
                            }
                            long j2 = j - jNanoTime;
                            if (j2 <= 0) {
                                _thread = null;
                                m5913o0();
                                if (!m6984l0()) {
                                    break;
                                } else {
                                    return;
                                }
                            }
                            if (jMo4262f0 > j2) {
                                jMo4262f0 = j2;
                            }
                        } else {
                            j = Long.MAX_VALUE;
                        }
                        if (jMo4262f0 > 0) {
                            int i2 = debugStatus;
                            if (i2 == 2 || i2 == 3) {
                                _thread = null;
                                m5913o0();
                                if (!m6984l0()) {
                                    break;
                                } else {
                                    return;
                                }
                            }
                            LockSupport.parkNanos(this, jMo4262f0);
                        }
                    }
                }
            }
            mo3205k0();
        } catch (Throwable th) {
            _thread = null;
            m5913o0();
            if (!m6984l0()) {
                mo3205k0();
            }
            throw th;
        }
    }

    @Override // p000.lr2, p000.gr2
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // p000.so1
    public final String toString() {
        return "DefaultExecutor";
    }
}
