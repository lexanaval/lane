package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class s38 {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ AtomicLongFieldUpdater f31518k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ AtomicLongFieldUpdater f31519l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f31520m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ long f31521n;

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ long f31522o;

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ long f31523p;
    private volatile /* synthetic */ int _availablePermits$volatile;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;

    /* JADX INFO: renamed from: i */
    public final int f31524i;

    /* JADX INFO: renamed from: j */
    public final C0867xc f31525j;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = t00.f33165a;
        f31522o = unsafe.objectFieldOffset(s38.class.getDeclaredField("head$volatile"));
        f31518k = AtomicLongFieldUpdater.newUpdater(s38.class, "deqIdx$volatile");
        f31523p = unsafe.objectFieldOffset(s38.class.getDeclaredField("tail$volatile"));
        f31519l = AtomicLongFieldUpdater.newUpdater(s38.class, "enqIdx$volatile");
        f31520m = AtomicIntegerFieldUpdater.newUpdater(s38.class, "_availablePermits$volatile");
        f31521n = unsafe.objectFieldOffset(s38.class.getDeclaredField("_availablePermits$volatile"));
    }

    public s38(int i) {
        this.f31524i = i;
        if (i <= 0) {
            fr2.m3611j(ov6.m8185m(i, "Semaphore should have at least 1 permit, but had "));
            throw null;
        }
        if (i < 0) {
            fr2.m3611j(ov6.m8185m(i, "The number of acquired permits should be in 0.."));
            throw null;
        }
        v38 v38Var = new v38(0L, null, 2);
        this.head$volatile = v38Var;
        this.tail$volatile = v38Var;
        this._availablePermits$volatile = i;
        this.f31525j = new C0867xc((Object) this, (byte) 28);
    }

    /* JADX INFO: renamed from: a */
    public final Object m9574a(pn1 pn1Var) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int andDecrement;
        int i;
        do {
            atomicIntegerFieldUpdater = f31520m;
            andDecrement = atomicIntegerFieldUpdater.getAndDecrement(this);
            i = this.f31524i;
        } while (andDecrement > i);
        dc9 dc9Var = dc9.f5870a;
        if (andDecrement <= 0) {
            t61 t61VarM739C = b04.m739C(iz1.m5335C(pn1Var));
            try {
                if (!m9575b(t61VarM739C)) {
                    while (true) {
                        int andDecrement2 = atomicIntegerFieldUpdater.getAndDecrement(this);
                        if (andDecrement2 <= i) {
                            if (andDecrement2 > 0) {
                                t61VarM739C.mo9635r(dc9Var, this.f31525j);
                                break;
                            }
                            if (m9575b(t61VarM739C)) {
                                break;
                            }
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

    /* JADX INFO: renamed from: b */
    public final boolean m9575b(yk9 yk9Var) {
        Object objM12588r;
        Unsafe unsafe;
        s38 s38Var = this;
        Unsafe unsafe2 = t00.f33165a;
        long j = f31523p;
        v38 v38Var = (v38) unsafe2.getObjectVolatile(s38Var, j);
        long andIncrement = f31519l.getAndIncrement(s38Var);
        q38 q38Var = q38.f28307p;
        long j2 = andIncrement / ((long) u38.f35063f);
        loop0: while (true) {
            objM12588r = yb4.m12588r(v38Var, j2, q38Var);
            if (cp4.m2000G(objM12588r)) {
                break;
            }
            y18 y18VarM1998E = cp4.m1998E(objM12588r);
            while (true) {
                y18 y18Var = (y18) t00.f33165a.getObjectVolatile(s38Var, j);
                if (y18Var.f41187l >= y18VarM1998E.f41187l) {
                    s38Var = this;
                    break loop0;
                }
                if (!y18VarM1998E.m12396j()) {
                    break;
                }
                do {
                    unsafe = t00.f33165a;
                    s38Var = this;
                    if (unsafe.compareAndSwapObject(s38Var, f31523p, y18Var, y18VarM1998E)) {
                        if (!y18Var.m12394f()) {
                            break loop0;
                        }
                        y18Var.m11572e();
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(s38Var, j) == y18Var);
                if (y18VarM1998E.m12394f()) {
                    y18VarM1998E.m11572e();
                }
            }
            s38Var = this;
        }
        v38 v38Var2 = (v38) cp4.m1998E(objM12588r);
        AtomicReferenceArray atomicReferenceArray = v38Var2.f36507o;
        int i = (int) (andIncrement % ((long) u38.f35063f));
        while (!atomicReferenceArray.compareAndSet(i, null, yk9Var)) {
            if (atomicReferenceArray.get(i) != null) {
                jl9 jl9Var = u38.f35059b;
                jl9 jl9Var2 = u38.f35060c;
                while (!atomicReferenceArray.compareAndSet(i, jl9Var, jl9Var2)) {
                    if (atomicReferenceArray.get(i) != jl9Var) {
                        return false;
                    }
                }
                ((s61) yk9Var).mo9635r(dc9.f5870a, s38Var.f31525j);
                return true;
            }
        }
        yk9Var.mo3287b(v38Var2, i);
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m9576c() {
        Unsafe unsafe;
        long j;
        int intVolatile;
        int i;
        Object objM12588r;
        boolean zM3294j;
        Unsafe unsafe2;
        do {
            int andIncrement = f31520m.getAndIncrement(this);
            int i2 = this.f31524i;
            if (andIncrement >= i2) {
                do {
                    unsafe = t00.f33165a;
                    j = f31521n;
                    intVolatile = unsafe.getIntVolatile(this, j);
                    i = this.f31524i;
                    if (intVolatile <= i) {
                        break;
                    }
                } while (!unsafe.compareAndSwapInt(this, j, intVolatile, i));
                b85.m945o(i2, "The number of released permits cannot be greater than ");
                return;
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe3 = t00.f33165a;
            long j2 = f31522o;
            v38 v38Var = (v38) unsafe3.getObjectVolatile(this, j2);
            long andIncrement2 = f31518k.getAndIncrement(this);
            long j3 = andIncrement2 / ((long) u38.f35063f);
            r38 r38Var = r38.f29922p;
            while (true) {
                objM12588r = yb4.m12588r(v38Var, j3, r38Var);
                if (cp4.m2000G(objM12588r)) {
                    break;
                }
                y18 y18VarM1998E = cp4.m1998E(objM12588r);
                while (true) {
                    y18 y18Var = (y18) t00.f33165a.getObjectVolatile(this, j2);
                    if (y18Var.f41187l >= y18VarM1998E.f41187l) {
                        break;
                    }
                    if (y18VarM1998E.m12396j()) {
                        do {
                            unsafe2 = t00.f33165a;
                            if (unsafe2.compareAndSwapObject(this, f31522o, y18Var, y18VarM1998E)) {
                                if (!y18Var.m12394f()) {
                                    break;
                                }
                                y18Var.m11572e();
                                break;
                            }
                        } while (unsafe2.getObjectVolatile(this, j2) == y18Var);
                        if (y18VarM1998E.m12394f()) {
                            y18VarM1998E.m11572e();
                        }
                    }
                }
            }
            v38 v38Var2 = (v38) cp4.m1998E(objM12588r);
            AtomicReferenceArray atomicReferenceArray = v38Var2.f36507o;
            v38Var2.m11569b();
            zM3294j = false;
            if (v38Var2.f41187l <= j3) {
                int i3 = (int) (andIncrement2 % ((long) u38.f35063f));
                Object andSet = atomicReferenceArray.getAndSet(i3, u38.f35059b);
                if (andSet == null) {
                    int i4 = u38.f35058a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= i4) {
                            jl9 jl9Var = u38.f35059b;
                            jl9 jl9Var2 = u38.f35061d;
                            do {
                                if (atomicReferenceArray.compareAndSet(i3, jl9Var, jl9Var2)) {
                                    zM3294j = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i3) == jl9Var);
                            zM3294j = !zM3294j;
                            break;
                        }
                        if (atomicReferenceArray.get(i3) == u38.f35060c) {
                            zM3294j = true;
                            break;
                        }
                        i5++;
                    }
                } else if (andSet != u38.f35062e) {
                    boolean z = andSet instanceof s61;
                    dc9 dc9Var = dc9.f5870a;
                    if (z) {
                        s61 s61Var = (s61) andSet;
                        jl9 jl9VarMo9634n = s61Var.mo9634n(dc9Var, this.f31525j);
                        if (jl9VarMo9634n != null) {
                            s61Var.mo9636z(jl9VarMo9634n);
                            zM3294j = true;
                            break;
                            break;
                        }
                    } else {
                        if (!(andSet instanceof f28)) {
                            fr2.m3619r(ov6.m8186n(andSet, "unexpected: "));
                            return;
                        }
                        zM3294j = ((f28) andSet).m3294j(this, dc9Var);
                    }
                }
            }
        } while (!zM3294j);
    }
}
