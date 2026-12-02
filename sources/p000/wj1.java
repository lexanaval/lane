package p000;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wj1 {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ long f38833i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ long f38834j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f38835k = 0;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = t00.f33165a;
        f38833i = unsafe.objectFieldOffset(wj1.class.getDeclaredField("_next$volatile"));
        f38834j = unsafe.objectFieldOffset(wj1.class.getDeclaredField("_prev$volatile"));
    }

    public wj1(y18 y18Var) {
        this._prev$volatile = y18Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m11569b() {
        t00.f33165a.putObjectVolatile(this, f38834j, (Object) null);
    }

    /* JADX INFO: renamed from: c */
    public final wj1 m11570c() {
        Object objectVolatile = t00.f33165a.getObjectVolatile(this, f38833i);
        if (objectVolatile == yb4.f41632h) {
            return null;
        }
        return (wj1) objectVolatile;
    }

    /* JADX INFO: renamed from: d */
    public abstract boolean mo11571d();

    /* JADX INFO: renamed from: e */
    public final void m11572e() {
        wj1 wj1Var;
        Unsafe unsafe;
        if (m11570c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = t00.f33165a;
            long j = f38834j;
            wj1 wj1Var2 = (wj1) unsafe2.getObjectVolatile(this, j);
            while (wj1Var2 != null && wj1Var2.mo11571d()) {
                wj1Var2 = (wj1) t00.f33165a.getObjectVolatile(wj1Var2, j);
            }
            wj1 wj1VarM11570c = m11570c();
            wj1VarM11570c.getClass();
            do {
                wj1Var = wj1VarM11570c;
                if (!wj1Var.mo11571d()) {
                    break;
                } else {
                    wj1VarM11570c = wj1Var.m11570c();
                }
            } while (wj1VarM11570c != null);
            while (true) {
                Object objectVolatile = t00.f33165a.getObjectVolatile(wj1Var, j);
                wj1 wj1Var3 = ((wj1) objectVolatile) == null ? null : wj1Var2;
                while (true) {
                    unsafe = t00.f33165a;
                    if (unsafe.compareAndSwapObject(wj1Var, f38834j, objectVolatile, wj1Var3)) {
                        break;
                    } else if (unsafe.getObjectVolatile(wj1Var, j) != objectVolatile) {
                    }
                }
            }
            if (wj1Var2 != null) {
                unsafe.putObjectVolatile(wj1Var2, f38833i, wj1Var);
            }
            if (!wj1Var.mo11571d() || wj1Var.m11570c() == null) {
                if (wj1Var2 == null || !wj1Var2.mo11571d()) {
                    return;
                }
            }
        }
    }
}
