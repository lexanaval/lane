package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xf5 extends s38 implements vf5 {

    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f40240q = AtomicReferenceFieldUpdater.newUpdater(xf5.class, Object.class, "owner$volatile");

    /* JADX INFO: renamed from: r */
    public static final /* synthetic */ long f40241r = t00.f33165a.objectFieldOffset(xf5.class.getDeclaredField("owner$volatile"));
    private volatile /* synthetic */ Object owner$volatile;

    public xf5() {
        super(1);
        this.owner$volatile = e65.f7204q;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m12123d() {
        return Math.max(t00.f33165a.getIntVolatile(this, s38.f31521n), 0) == 0;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m12124e() {
        xf5 xf5Var;
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = s38.f31521n;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > this.f31524i) {
                while (true) {
                    Unsafe unsafe2 = t00.f33165a;
                    long j2 = s38.f31521n;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    int i = this.f31524i;
                    if (intVolatile2 <= i) {
                        xf5Var = this;
                        break;
                    }
                    xf5 xf5Var2 = this;
                    xf5Var = xf5Var2;
                    if (unsafe2.compareAndSwapInt(xf5Var2, j2, intVolatile2, i)) {
                        break;
                    }
                    this = xf5Var;
                }
            } else {
                xf5Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(xf5Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(xf5Var, f40241r, (Object) null);
                    return true;
                }
            }
            this = xf5Var;
        }
    }

    @Override // p000.vf5
    /* JADX INFO: renamed from: f */
    public final Object mo11012f(nn1 nn1Var) {
        boolean zM12124e = m12124e();
        dc9 dc9Var = dc9.f5870a;
        if (!zM12124e) {
            t61 t61VarM739C = b04.m739C(iz1.m5335C(nn1Var));
            try {
                wf5 wf5Var = new wf5(this, t61VarM739C);
                while (true) {
                    int andDecrement = s38.f31520m.getAndDecrement(this);
                    if (andDecrement <= this.f31524i) {
                        if (andDecrement > 0) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f40240q;
                            xf5 xf5Var = wf5Var.f38635j;
                            atomicReferenceFieldUpdater.set(xf5Var, null);
                            t61 t61Var = wf5Var.f38634i;
                            t61Var.m10078E(dc9Var, t61Var.f19413k, new C0867xc(new oy4(xf5Var, wf5Var, (byte) 4), (byte) 9));
                            break;
                        }
                        if (m9575b(wf5Var)) {
                            break;
                        }
                    }
                }
                Object objM10086t = t61VarM739C.m10086t();
                ap1 ap1Var = ap1.f1423i;
                if (objM10086t != ap1Var) {
                    objM10086t = dc9Var;
                }
                if (objM10086t == ap1Var) {
                    return objM10086t;
                }
            } catch (Throwable th) {
                t61VarM739C.m10077D();
                throw th;
            }
        }
        return dc9Var;
    }

    @Override // p000.vf5
    /* JADX INFO: renamed from: g */
    public final void mo11013g(Object obj) {
        while (this.m12123d()) {
            Unsafe unsafe = t00.f33165a;
            long j = f40241r;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            jl9 jl9Var = e65.f7204q;
            if (objectVolatile != jl9Var) {
                if (objectVolatile != obj && obj != null) {
                    b85.m941j("This mutex is locked by ", objectVolatile, ", but ", obj, " is expected");
                    return;
                }
                while (true) {
                    xf5 xf5Var = this;
                    if (t00.f33165a.compareAndSwapObject(xf5Var, f40241r, objectVolatile, jl9Var)) {
                        xf5Var.m9576c();
                        return;
                    } else {
                        if (t00.f33165a.getObjectVolatile(xf5Var, j) != objectVolatile) {
                            this = xf5Var;
                            break;
                        }
                        this = xf5Var;
                    }
                }
            }
        }
        fr2.m3619r("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + iz1.m5334B(this) + "[isLocked=" + m12123d() + ",owner=" + t00.f33165a.getObjectVolatile(this, f40241r) + ']';
    }
}
