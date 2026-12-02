package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bq9 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3138b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3139c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ long f3140d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ long f3141e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ long f3142f;

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ long f3143g;

    /* JADX INFO: renamed from: a */
    public final AtomicReferenceArray f3144a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    static {
        Unsafe unsafe = t00.f33165a;
        f3142f = unsafe.objectFieldOffset(bq9.class.getDeclaredField("lastScheduledTask$volatile"));
        f3138b = AtomicIntegerFieldUpdater.newUpdater(bq9.class, "producerIndex$volatile");
        f3143g = unsafe.objectFieldOffset(bq9.class.getDeclaredField("producerIndex$volatile"));
        f3141e = unsafe.objectFieldOffset(bq9.class.getDeclaredField("consumerIndex$volatile"));
        f3139c = AtomicIntegerFieldUpdater.newUpdater(bq9.class, "blockingTasksInBuffer$volatile");
        f3140d = unsafe.objectFieldOffset(bq9.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    /* JADX INFO: renamed from: a */
    public final tq8 m1304a(tq8 tq8Var) {
        if (m1305b() == 127) {
            return tq8Var;
        }
        if (tq8Var.f34548j) {
            f3139c.incrementAndGet(this);
        }
        int intVolatile = t00.f33165a.getIntVolatile(this, f3143g) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.f3144a;
            if (atomicReferenceArray.get(intVolatile) == null) {
                atomicReferenceArray.lazySet(intVolatile, tq8Var);
                f3138b.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m1305b() {
        return t00.f33165a.getIntVolatile(this, f3143g) - t00.f33165a.getIntVolatile(this, f3141e);
    }

    /* JADX INFO: renamed from: c */
    public final tq8 m1306c() {
        tq8 tq8Var;
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f3141e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, f3143g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            bq9 bq9Var = this;
            if (unsafe.compareAndSwapInt(bq9Var, j, intVolatile, intVolatile + 1) && (tq8Var = (tq8) bq9Var.f3144a.getAndSet(i, null)) != null) {
                if (tq8Var.f34548j) {
                    f3139c.decrementAndGet(bq9Var);
                }
                return tq8Var;
            }
            this = bq9Var;
        }
    }

    /* JADX INFO: renamed from: d */
    public final tq8 m1307d(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.f3144a;
        tq8 tq8Var = (tq8) atomicReferenceArray.get(i2);
        if (tq8Var != null && tq8Var.f34548j == z) {
            while (!atomicReferenceArray.compareAndSet(i2, tq8Var, null)) {
                if (atomicReferenceArray.get(i2) != tq8Var) {
                }
            }
            if (z) {
                f3139c.decrementAndGet(this);
            }
            return tq8Var;
        }
        return null;
    }
}
