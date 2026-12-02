package p000;

import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class it4 {

    /* JADX INFO: renamed from: e */
    public static final jl9 f15151e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ long f15152f;

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ long f15153g;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* JADX INFO: renamed from: a */
    public final int f15154a;

    /* JADX INFO: renamed from: b */
    public final boolean f15155b;

    /* JADX INFO: renamed from: c */
    public final int f15156c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AtomicReferenceArray f15157d;

    static {
        Unsafe unsafe = t00.f33165a;
        f15152f = unsafe.objectFieldOffset(it4.class.getDeclaredField("_next$volatile"));
        f15153g = unsafe.objectFieldOffset(it4.class.getDeclaredField("_state$volatile"));
        f15151e = new jl9("REMOVE_FROZEN", (byte) 23);
    }

    public it4(int i, boolean z) {
        this.f15154a = i;
        this.f15155b = z;
        int i2 = i - 1;
        this.f15156c = i2;
        this.f15157d = new AtomicReferenceArray(i);
        if (i2 > 1073741823) {
            fr2.m3619r("Check failed.");
            throw null;
        }
        if ((i & i2) == 0) {
            return;
        }
        fr2.m3619r("Check failed.");
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final int m5270a(Runnable runnable) {
        it4 it4Var = this;
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f15153g;
            long longVolatile = unsafe.getLongVolatile(it4Var, j);
            if ((3458764513820540928L & longVolatile) != 0) {
                return (longVolatile & 2305843009213693952L) != 0 ? 2 : 1;
            }
            int i = (int) (1073741823 & longVolatile);
            int i2 = (int) ((1152921503533105152L & longVolatile) >> 30);
            int i3 = it4Var.f15156c;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            boolean z = it4Var.f15155b;
            AtomicReferenceArray atomicReferenceArray = it4Var.f15157d;
            if (z || atomicReferenceArray.get(i2 & i3) == null) {
                if (unsafe.compareAndSwapLong(it4Var, f15153g, longVolatile, ((-1152921503533105153L) & longVolatile) | (((long) ((i2 + 1) & 1073741823)) << 30))) {
                    atomicReferenceArray.set(i3 & i2, runnable);
                    it4 it4VarM5272c = this;
                    while ((t00.f33165a.getLongVolatile(it4VarM5272c, j) & 1152921504606846976L) != 0) {
                        it4VarM5272c = it4VarM5272c.m5272c();
                        AtomicReferenceArray atomicReferenceArray2 = it4VarM5272c.f15157d;
                        int i4 = it4VarM5272c.f15156c & i2;
                        Object obj = atomicReferenceArray2.get(i4);
                        if ((obj instanceof ht4) && ((ht4) obj).f13304a == i2) {
                            atomicReferenceArray2.set(i4, runnable);
                        } else {
                            it4VarM5272c = null;
                        }
                        if (it4VarM5272c == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
                it4Var = this;
            } else {
                int i5 = it4Var.f15154a;
                if (i5 < 1024 || ((i2 - i) & 1073741823) > (i5 >> 1)) {
                    return 1;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5271b() {
        while (true) {
            long longVolatile = t00.f33165a.getLongVolatile(this, f15153g);
            if ((longVolatile & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & longVolatile) != 0) {
                return false;
            }
            it4 it4Var = this;
            if (t00.f33165a.compareAndSwapLong(it4Var, f15153g, longVolatile, longVolatile | 2305843009213693952L)) {
                return true;
            }
            this = it4Var;
        }
    }

    /* JADX INFO: renamed from: c */
    public final it4 m5272c() {
        Unsafe unsafe;
        long j;
        long longVolatile;
        long j2;
        Unsafe unsafe2;
        do {
            unsafe = t00.f33165a;
            j = f15153g;
            longVolatile = unsafe.getLongVolatile(this, j);
            if ((longVolatile & 1152921504606846976L) != 0) {
                j2 = longVolatile;
                break;
            }
            j2 = 1152921504606846976L | longVolatile;
        } while (!unsafe.compareAndSwapLong(this, j, longVolatile, j2));
        while (true) {
            Unsafe unsafe3 = t00.f33165a;
            long j3 = f15152f;
            it4 it4Var = (it4) unsafe3.getObjectVolatile(this, j3);
            if (it4Var == null) {
                it4 it4Var2 = new it4(this.f15154a << 1, this.f15155b);
                int i = (int) (1073741823 & j2);
                int i2 = (int) ((1152921503533105152L & j2) >> 30);
                while (true) {
                    int i3 = this.f15156c;
                    int i4 = i & i3;
                    if (i4 == (i3 & i2)) {
                        break;
                    }
                    Object ht4Var = this.f15157d.get(i4);
                    if (ht4Var == null) {
                        ht4Var = new ht4(i);
                    }
                    it4Var2.f15157d.set(it4Var2.f15156c & i, ht4Var);
                    i++;
                }
                t00.f33165a.putLongVolatile(it4Var2, f15153g, j2 & (-1152921504606846977L));
                do {
                    unsafe2 = t00.f33165a;
                    if (unsafe2.compareAndSwapObject(this, f15152f, (Object) null, it4Var2)) {
                        break;
                    }
                } while (unsafe2.getObjectVolatile(this, j3) == null);
            } else {
                return it4Var;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final Object m5273d() {
        it4 it4VarM5272c = this;
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f15153g;
            long longVolatile = unsafe.getLongVolatile(it4VarM5272c, j);
            if ((longVolatile & 1152921504606846976L) != 0) {
                return f15151e;
            }
            int i = (int) (longVolatile & 1073741823);
            int i2 = it4VarM5272c.f15156c;
            int i3 = ((int) ((1152921503533105152L & longVolatile) >> 30)) & i2;
            int i4 = i2 & i;
            if (i3 != i4) {
                AtomicReferenceArray atomicReferenceArray = it4VarM5272c.f15157d;
                Object obj = atomicReferenceArray.get(i4);
                boolean z = it4VarM5272c.f15155b;
                if (obj == null) {
                    if (z) {
                    }
                } else if (!(obj instanceof ht4)) {
                    long j2 = (i + 1) & 1073741823;
                    if (unsafe.compareAndSwapLong(it4VarM5272c, j, longVolatile, (longVolatile & (-1073741824)) | j2)) {
                        atomicReferenceArray.set(i4, null);
                        return obj;
                    }
                    it4VarM5272c = this;
                    if (z) {
                        while (true) {
                            Unsafe unsafe2 = t00.f33165a;
                            long j3 = f15153g;
                            long longVolatile2 = unsafe2.getLongVolatile(it4VarM5272c, j3);
                            int i5 = (int) (longVolatile2 & 1073741823);
                            if ((longVolatile2 & 1152921504606846976L) != 0) {
                                it4VarM5272c = it4VarM5272c.m5272c();
                            } else {
                                if (unsafe2.compareAndSwapLong(it4VarM5272c, j3, longVolatile2, (longVolatile2 & (-1073741824)) | j2)) {
                                    it4VarM5272c.f15157d.set(i5 & it4VarM5272c.f15156c, null);
                                    it4VarM5272c = null;
                                } else {
                                    continue;
                                }
                            }
                            if (it4VarM5272c == null) {
                                return obj;
                            }
                        }
                    }
                }
            }
            return null;
        }
    }
}
