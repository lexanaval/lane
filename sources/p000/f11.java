package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class f11 implements u71 {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ AtomicLongFieldUpdater f8679k = AtomicLongFieldUpdater.newUpdater(f11.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ AtomicLongFieldUpdater f8680l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ AtomicLongFieldUpdater f8681m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ AtomicLongFieldUpdater f8682n;

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f8683o;

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f8684p;

    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ long f8685q;

    /* JADX INFO: renamed from: r */
    public static final /* synthetic */ long f8686r;

    /* JADX INFO: renamed from: s */
    public static final /* synthetic */ long f8687s;

    /* JADX INFO: renamed from: t */
    public static final /* synthetic */ long f8688t;

    /* JADX INFO: renamed from: u */
    public static final /* synthetic */ long f8689u;

    /* JADX INFO: renamed from: v */
    public static final /* synthetic */ long f8690v;

    /* JADX INFO: renamed from: w */
    public static final /* synthetic */ long f8691w;

    /* JADX INFO: renamed from: x */
    public static final /* synthetic */ long f8692x;

    /* JADX INFO: renamed from: y */
    public static final /* synthetic */ long f8693y;
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;

    /* JADX INFO: renamed from: i */
    public final int f8694i;

    /* JADX INFO: renamed from: j */
    public final C0867xc f8695j;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    static {
        Unsafe unsafe = t00.f33165a;
        f8693y = unsafe.objectFieldOffset(f11.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        f8680l = AtomicLongFieldUpdater.newUpdater(f11.class, "receivers$volatile");
        f8691w = unsafe.objectFieldOffset(f11.class.getDeclaredField("receivers$volatile"));
        f8681m = AtomicLongFieldUpdater.newUpdater(f11.class, "bufferEnd$volatile");
        f8686r = unsafe.objectFieldOffset(f11.class.getDeclaredField("bufferEnd$volatile"));
        f8682n = AtomicLongFieldUpdater.newUpdater(f11.class, "completedExpandBuffersAndPauseFlag$volatile");
        f8689u = unsafe.objectFieldOffset(f11.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        f8683o = AtomicReferenceFieldUpdater.newUpdater(f11.class, Object.class, "sendSegment$volatile");
        f8692x = unsafe.objectFieldOffset(f11.class.getDeclaredField("sendSegment$volatile"));
        f8684p = AtomicReferenceFieldUpdater.newUpdater(f11.class, Object.class, "receiveSegment$volatile");
        f8690v = unsafe.objectFieldOffset(f11.class.getDeclaredField("receiveSegment$volatile"));
        f8687s = unsafe.objectFieldOffset(f11.class.getDeclaredField("bufferEndSegment$volatile"));
        f8685q = unsafe.objectFieldOffset(f11.class.getDeclaredField("_closeCause$volatile"));
        f8688t = unsafe.objectFieldOffset(f11.class.getDeclaredField("closeHandler$volatile"));
    }

    public f11(int i, iz0 iz0Var) {
        this.f8694i = i;
        if (i < 0) {
            fr2.m3611j(tc5.m10168k(i, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        h81 h81Var = h11.f12017a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = m3261l();
        h81 h81Var2 = new h81(0L, null, this, 3);
        this.sendSegment$volatile = h81Var2;
        this.receiveSegment$volatile = h81Var2;
        if (m3236B()) {
            h81Var2 = h11.f12017a;
            h81Var2.getClass();
        }
        this.bufferEndSegment$volatile = h81Var2;
        this.f8695j = null;
        this._closeCause$volatile = h11.f12035s;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: F */
    public static Object m3233F(f11 f11Var, pn1 pn1Var) {
        d11 d11Var;
        h81 h81Var;
        if (pn1Var instanceof d11) {
            d11Var = (d11) pn1Var;
            int i = d11Var.f5340n;
            if ((i & Integer.MIN_VALUE) != 0) {
                d11Var.f5340n = i - Integer.MIN_VALUE;
            } else {
                d11Var = new d11(f11Var, pn1Var);
            }
        } else {
            d11Var = new d11(f11Var, pn1Var);
        }
        d11 d11Var2 = d11Var;
        Object obj = d11Var2.f5338l;
        int i2 = d11Var2.f5340n;
        if (i2 != 0) {
            if (i2 == 1) {
                yy4.m12769w(obj);
                return ((g81) obj).f10693a;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        h81 h81Var2 = (h81) t00.f33165a.getObjectVolatile(f11Var, f8690v);
        while (!f11Var.m3273y()) {
            long andIncrement = f8680l.getAndIncrement(f11Var);
            long j = h11.f12018b;
            long j2 = andIncrement / j;
            int i3 = (int) (andIncrement % j);
            if (h81Var2.f41187l != j2) {
                h81 h81VarM3259j = f11Var.m3259j(j2, h81Var2);
                if (h81VarM3259j != null) {
                    h81Var = h81VarM3259j;
                } else {
                    continue;
                }
            } else {
                h81Var = h81Var2;
            }
            f11 f11Var2 = f11Var;
            Object objM3246M = f11Var2.m3246M(h81Var, i3, andIncrement, null);
            if (objM3246M == h11.f12029m) {
                fr2.m3619r("unexpected");
                return null;
            }
            if (objM3246M != h11.f12031o) {
                if (objM3246M != h11.f12030n) {
                    h81Var.m11569b();
                    return objM3246M;
                }
                d11Var2.f5340n = 1;
                Object objM3240G = f11Var2.m3240G(h81Var, i3, andIncrement, d11Var2);
                ap1 ap1Var = ap1.f1423i;
                return objM3240G == ap1Var ? ap1Var : objM3240G;
            }
            if (andIncrement < f11Var2.m3269t()) {
                h81Var.m11569b();
            }
            f11Var = f11Var2;
            h81Var2 = h81Var;
        }
        return new e81(f11Var.m3263n());
    }

    /* JADX INFO: renamed from: A */
    public boolean mo3235A() {
        return false;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m3236B() {
        long jM3261l = m3261l();
        return jM3261l == 0 || jM3261l == Long.MAX_VALUE;
    }

    /* JADX INFO: renamed from: C */
    public final void m3237C(long j, h81 h81Var) {
        f11 f11Var;
        h81 h81Var2;
        h81 h81Var3;
        while (h81Var.f41187l < j && (h81Var3 = (h81) h81Var.m11570c()) != null) {
            h81Var = h81Var3;
        }
        while (true) {
            h81 h81Var4 = h81Var;
            while (h81Var4.mo11571d() && (h81Var2 = (h81) h81Var4.m11570c()) != null) {
                h81Var4 = h81Var2;
            }
            while (true) {
                Unsafe unsafe = t00.f33165a;
                long j2 = f8687s;
                y18 y18Var = (y18) unsafe.getObjectVolatile(this, j2);
                if (y18Var.f41187l >= h81Var4.f41187l) {
                    return;
                }
                if (!h81Var4.m12396j()) {
                    break;
                }
                while (true) {
                    Unsafe unsafe2 = t00.f33165a;
                    f11Var = this;
                    if (unsafe2.compareAndSwapObject(f11Var, f8687s, y18Var, h81Var4)) {
                        if (y18Var.m12394f()) {
                            y18Var.m11572e();
                            return;
                        }
                        return;
                    } else if (unsafe2.getObjectVolatile(f11Var, j2) != y18Var) {
                        break;
                    } else {
                        this = f11Var;
                    }
                }
                if (h81Var4.m12394f()) {
                    h81Var4.m11572e();
                }
                this = f11Var;
            }
            h81Var = h81Var4;
        }
    }

    /* JADX INFO: renamed from: D */
    public final Object m3238D(nn1 nn1Var, Object obj) {
        t61 t61Var = new t61(1, iz1.m5335C(nn1Var));
        t61Var.m10088v();
        t61Var.mo913k(new oq7(m3267r()));
        Object objM10086t = t61Var.m10086t();
        return objM10086t == ap1.f1423i ? objM10086t : dc9.f5870a;
    }

    /* JADX INFO: renamed from: E */
    public final void m3239E(Object obj, t61 t61Var) {
        t61Var.mo913k(new oq7(m3267r()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: G */
    public final Object m3240G(h81 h81Var, int i, long j, pn1 pn1Var) {
        e11 e11Var;
        g81 g81Var;
        h81 h81Var2;
        if (pn1Var instanceof e11) {
            e11Var = (e11) pn1Var;
            int i2 = e11Var.f7008n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e11Var.f7008n = i2 - Integer.MIN_VALUE;
            } else {
                e11Var = new e11(this, pn1Var);
            }
        } else {
            e11Var = new e11(this, pn1Var);
        }
        Object objM10086t = e11Var.f7006l;
        int i3 = e11Var.f7008n;
        if (i3 == 0) {
            yy4.m12769w(objM10086t);
            e11Var.f7008n = 1;
            t61 t61VarM739C = b04.m739C(iz1.m5335C(e11Var));
            try {
                rf7 rf7Var = new rf7(t61VarM739C);
                Object objM3246M = m3246M(h81Var, i, j, rf7Var);
                if (objM3246M != h11.f12029m) {
                    if (objM3246M == h11.f12031o) {
                        if (j < m3269t()) {
                            h81Var.m11569b();
                        }
                        h81 h81Var3 = (h81) t00.f33165a.getObjectVolatile(this, f8690v);
                        while (true) {
                            if (m3273y()) {
                                t61VarM739C.mo913k(new g81(new e81(m3263n())));
                                break;
                            }
                            long andIncrement = f8680l.getAndIncrement(this);
                            long j2 = h11.f12018b;
                            long j3 = andIncrement / j2;
                            int i4 = (int) (andIncrement % j2);
                            if (h81Var3.f41187l != j3) {
                                h81 h81VarM3259j = m3259j(j3, h81Var3);
                                if (h81VarM3259j != null) {
                                    h81Var2 = h81VarM3259j;
                                } else {
                                    continue;
                                }
                            } else {
                                h81Var2 = h81Var3;
                            }
                            Object objM3246M2 = m3246M(h81Var2, i4, andIncrement, rf7Var);
                            h81 h81Var4 = h81Var2;
                            if (objM3246M2 == h11.f12029m) {
                                rf7Var.mo3287b(h81Var4, i4);
                                break;
                            }
                            if (objM3246M2 == h11.f12031o) {
                                if (andIncrement < m3269t()) {
                                    h81Var4.m11569b();
                                }
                                h81Var3 = h81Var4;
                            } else {
                                if (objM3246M2 == h11.f12030n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                h81Var4.m11569b();
                                g81Var = new g81(objM3246M2);
                            }
                        }
                    } else {
                        h81Var.m11569b();
                        g81Var = new g81(objM3246M);
                    }
                    t61VarM739C.mo9635r(g81Var, null);
                    break;
                }
                rf7Var.mo3287b(h81Var, i);
                objM10086t = t61VarM739C.m10086t();
                ap1 ap1Var = ap1.f1423i;
                if (objM10086t == ap1Var) {
                    return ap1Var;
                }
            } catch (Throwable th) {
                t61VarM739C.m10077D();
                throw th;
            }
        } else {
            if (i3 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM10086t);
        }
        return ((g81) objM10086t).f10693a;
    }

    /* JADX INFO: renamed from: H */
    public final void m3241H(f28 f28Var) {
        h81 h81Var;
        h81 h81Var2 = (h81) t00.f33165a.getObjectVolatile(this, f8690v);
        while (!this.m3273y()) {
            long andIncrement = f8680l.getAndIncrement(this);
            long j = h11.f12018b;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (h81Var2.f41187l != j2) {
                h81 h81VarM3259j = this.m3259j(j2, h81Var2);
                if (h81VarM3259j != null) {
                    h81Var = h81VarM3259j;
                } else {
                    continue;
                }
            } else {
                h81Var = h81Var2;
            }
            Object objM3246M = this.m3246M(h81Var, i, andIncrement, f28Var);
            h81Var2 = h81Var;
            if (objM3246M == h11.f12029m) {
                f28 f28Var2 = f28Var != 0 ? f28Var : null;
                if (f28Var2 != null) {
                    f28Var2.f8761k = h81Var2;
                    f28Var2.f8762l = i;
                    return;
                }
                return;
            }
            if (objM3246M != h11.f12031o) {
                if (objM3246M == h11.f12030n) {
                    fr2.m3619r("unexpected");
                    return;
                } else {
                    h81Var2.m11569b();
                    f28Var.f8763m = objM3246M;
                    return;
                }
            }
            if (andIncrement < this.m3269t()) {
                h81Var2.m11569b();
            }
            this = this;
            f28Var = f28Var;
        }
        f28Var.f8763m = h11.f12028l;
    }

    /* JADX INFO: renamed from: I */
    public void mo3242I(f28 f28Var, Object obj) {
        h81 h81Var;
        h81 h81Var2 = (h81) t00.f33165a.getObjectVolatile(this, f8692x);
        while (true) {
            long andIncrement = f8679k.getAndIncrement(this);
            long j = andIncrement & 1152921504606846975L;
            boolean zM3272x = this.m3272x(andIncrement, false);
            int i = h11.f12018b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (h81Var2.f41187l != j3) {
                h81 h81VarM3260k = this.m3260k(j3, h81Var2);
                if (h81VarM3260k != null) {
                    h81Var = h81VarM3260k;
                } else if (zM3272x) {
                    f28Var.f8763m = h11.f12028l;
                    return;
                }
            } else {
                h81Var = h81Var2;
            }
            f11 f11Var = this;
            f28 f28Var2 = f28Var;
            Object obj2 = obj;
            int iM3247N = f11Var.m3247N(h81Var, i2, obj2, j, f28Var2, zM3272x);
            h81Var2 = h81Var;
            dc9 dc9Var = dc9.f5870a;
            if (iM3247N == 0) {
                h81Var2.m11569b();
                f28Var2.f8763m = dc9Var;
                return;
            }
            if (iM3247N == 1) {
                f28Var2.f8763m = dc9Var;
                return;
            }
            if (iM3247N == 2) {
                if (zM3272x) {
                    h81Var2.m12395i();
                    f28Var2.f8763m = h11.f12028l;
                    return;
                } else {
                    yk9 yk9Var = f28Var2 != null ? f28Var2 : null;
                    if (yk9Var != null) {
                        yk9Var.mo3287b(h81Var2, i2 + i);
                        return;
                    }
                    return;
                }
            }
            if (iM3247N == 3) {
                fr2.m3619r("unexpected");
                return;
            }
            if (iM3247N == 4) {
                if (j < f11Var.m3266q()) {
                    h81Var2.m11569b();
                }
                f28Var2.f8763m = h11.f12028l;
                return;
            } else {
                if (iM3247N == 5) {
                    h81Var2.m11569b();
                }
                this = f11Var;
                obj = obj2;
                f28Var = f28Var2;
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m3243J(yk9 yk9Var, boolean z) {
        if (yk9Var instanceof s61) {
            ((nn1) yk9Var).mo913k(new oq7(z ? m3265p() : m3267r()));
            return;
        }
        if (yk9Var instanceof rf7) {
            ((rf7) yk9Var).f30414i.mo913k(new g81(new e81(m3263n())));
            return;
        }
        if (!(yk9Var instanceof w01)) {
            if (yk9Var instanceof f28) {
                ((f28) yk9Var).m3294j(this, h11.f12028l);
                return;
            } else {
                fr2.m3613l(yk9Var, "Unexpected waiter: ");
                return;
            }
        }
        w01 w01Var = (w01) yk9Var;
        t61 t61Var = w01Var.f37891j;
        t61Var.getClass();
        w01Var.f37891j = null;
        w01Var.f37890i = h11.f12028l;
        Throwable thM3263n = w01Var.f37892k.m3263n();
        if (thM3263n == null) {
            t61Var.mo913k(Boolean.FALSE);
        } else {
            t61Var.mo913k(new oq7(thM3263n));
        }
    }

    /* JADX INFO: renamed from: K */
    public final boolean m3244K(Object obj, Object obj2) {
        if (obj instanceof f28) {
            return ((f28) obj).m3294j(this, obj2);
        }
        if (obj instanceof rf7) {
            t61 t61Var = ((rf7) obj).f30414i;
            g81 g81Var = new g81(obj2);
            h81 h81Var = h11.f12017a;
            jl9 jl9VarMo9634n = t61Var.mo9634n(g81Var, null);
            if (jl9VarMo9634n == null) {
                return false;
            }
            t61Var.mo9636z(jl9VarMo9634n);
            return true;
        }
        if (!(obj instanceof w01)) {
            if (!(obj instanceof s61)) {
                fr2.m3619r(ov6.m8186n(obj, "Unexpected receiver type: "));
                return false;
            }
            s61 s61Var = (s61) obj;
            h81 h81Var2 = h11.f12017a;
            jl9 jl9VarMo9634n2 = s61Var.mo9634n(obj2, null);
            if (jl9VarMo9634n2 == null) {
                return false;
            }
            s61Var.mo9636z(jl9VarMo9634n2);
            return true;
        }
        w01 w01Var = (w01) obj;
        t61 t61Var2 = w01Var.f37891j;
        t61Var2.getClass();
        w01Var.f37891j = null;
        w01Var.f37890i = obj2;
        Boolean bool = Boolean.TRUE;
        w01Var.f37892k.getClass();
        h81 h81Var3 = h11.f12017a;
        jl9 jl9VarMo9634n3 = t61Var2.mo9634n(bool, null);
        if (jl9VarMo9634n3 == null) {
            return false;
        }
        t61Var2.mo9636z(jl9VarMo9634n3);
        return true;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m3245L(Object obj, h81 h81Var, int i) {
        j99 j99Var;
        boolean z = obj instanceof s61;
        dc9 dc9Var = dc9.f5870a;
        if (z) {
            s61 s61Var = (s61) obj;
            h81 h81Var2 = h11.f12017a;
            jl9 jl9VarMo9634n = s61Var.mo9634n(dc9Var, null);
            if (jl9VarMo9634n == null) {
                return false;
            }
            s61Var.mo9636z(jl9VarMo9634n);
            return true;
        }
        if (!(obj instanceof f28)) {
            fr2.m3619r(ov6.m8186n(obj, "Unexpected waiter: "));
            return false;
        }
        int iM3295k = ((f28) obj).m3295k(this, dc9Var);
        j99 j99Var2 = j99.f15938i;
        j99 j99Var3 = j99.f15939j;
        if (iM3295k == 0) {
            j99Var = j99Var2;
        } else if (iM3295k == 1) {
            j99Var = j99Var3;
        } else if (iM3295k == 2) {
            j99Var = j99.f15940k;
        } else {
            if (iM3295k != 3) {
                b85.m945o(iM3295k, "Unexpected internal result: ");
                return false;
            }
            j99Var = j99.f15941l;
        }
        if (j99Var == j99Var3) {
            h81Var.m4440n(i, null);
        }
        return j99Var == j99Var2;
    }

    /* JADX INFO: renamed from: M */
    public final Object m3246M(h81 h81Var, int i, long j, Object obj) {
        Object objM4438l = h81Var.m4438l(i);
        AtomicReferenceArray atomicReferenceArray = h81Var.f12348p;
        long j2 = f8693y;
        if (objM4438l == null) {
            if (j >= (t00.f33165a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return h11.f12030n;
                }
                if (h81Var.m4437k(i, objM4438l, obj)) {
                    m3257h();
                    return h11.f12029m;
                }
            }
        } else if (objM4438l == h11.f12020d && h81Var.m4437k(i, objM4438l, h11.f12025i)) {
            m3257h();
            Object obj2 = atomicReferenceArray.get(i << 1);
            h81Var.m4440n(i, null);
            return obj2;
        }
        while (true) {
            Object objM4438l2 = h81Var.m4438l(i);
            if (objM4438l2 == null || objM4438l2 == h11.f12021e) {
                if (j < (t00.f33165a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                    if (h81Var.m4437k(i, objM4438l2, h11.f12024h)) {
                        m3257h();
                        return h11.f12031o;
                    }
                } else {
                    if (obj == null) {
                        return h11.f12030n;
                    }
                    if (h81Var.m4437k(i, objM4438l2, obj)) {
                        m3257h();
                        return h11.f12029m;
                    }
                }
            } else if (objM4438l2 != h11.f12020d) {
                jl9 jl9Var = h11.f12026j;
                if (objM4438l2 == jl9Var) {
                    return h11.f12031o;
                }
                if (objM4438l2 == h11.f12024h) {
                    return h11.f12031o;
                }
                if (objM4438l2 == h11.f12028l) {
                    m3257h();
                    return h11.f12031o;
                }
                if (objM4438l2 != h11.f12023g && h81Var.m4437k(i, objM4438l2, h11.f12022f)) {
                    boolean z = objM4438l2 instanceof zk9;
                    if (z) {
                        objM4438l2 = ((zk9) objM4438l2).f43514a;
                    }
                    if (m3245L(objM4438l2, h81Var, i)) {
                        h81Var.m4441o(i, h11.f12025i);
                        m3257h();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        h81Var.m4440n(i, null);
                        return obj3;
                    }
                    h81Var.m4441o(i, jl9Var);
                    h81Var.m12395i();
                    if (z) {
                        m3257h();
                    }
                    return h11.f12031o;
                }
            } else if (h81Var.m4437k(i, objM4438l2, h11.f12025i)) {
                m3257h();
                Object obj4 = atomicReferenceArray.get(i << 1);
                h81Var.m4440n(i, null);
                return obj4;
            }
        }
    }

    /* JADX INFO: renamed from: N */
    public final int m3247N(h81 h81Var, int i, Object obj, long j, Object obj2, boolean z) {
        h81Var.m4440n(i, obj);
        if (z) {
            return m3248O(h81Var, i, obj, j, obj2, z);
        }
        Object objM4438l = h81Var.m4438l(i);
        if (objM4438l == null) {
            if (m3250a(j)) {
                if (h81Var.m4437k(i, null, h11.f12020d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (h81Var.m4437k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (objM4438l instanceof yk9) {
            h81Var.m4440n(i, null);
            if (m3244K(objM4438l, obj)) {
                h81Var.m4441o(i, h11.f12025i);
                return 0;
            }
            jl9 jl9Var = h11.f12027k;
            if (h81Var.f12348p.getAndSet((i << 1) + 1, jl9Var) == jl9Var) {
                return 5;
            }
            h81Var.m4439m(i, true);
            return 5;
        }
        return m3248O(h81Var, i, obj, j, obj2, z);
    }

    /* JADX INFO: renamed from: O */
    public final int m3248O(h81 h81Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object objM4438l = h81Var.m4438l(i);
            if (objM4438l == null) {
                if (!m3250a(j) || z) {
                    if (z) {
                        if (h81Var.m4437k(i, null, h11.f12026j)) {
                            h81Var.m12395i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (h81Var.m4437k(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (h81Var.m4437k(i, null, h11.f12020d)) {
                    break;
                }
            } else {
                if (objM4438l != h11.f12021e) {
                    jl9 jl9Var = h11.f12027k;
                    if (objM4438l == jl9Var) {
                        h81Var.m4440n(i, null);
                        return 5;
                    }
                    if (objM4438l == h11.f12024h) {
                        h81Var.m4440n(i, null);
                        return 5;
                    }
                    if (objM4438l == h11.f12028l) {
                        h81Var.m4440n(i, null);
                        m3274z();
                        return 4;
                    }
                    h81Var.m4440n(i, null);
                    if (objM4438l instanceof zk9) {
                        objM4438l = ((zk9) objM4438l).f43514a;
                    }
                    if (m3244K(objM4438l, obj)) {
                        h81Var.m4441o(i, h11.f12025i);
                        return 0;
                    }
                    if (h81Var.f12348p.getAndSet((i << 1) + 1, jl9Var) != jl9Var) {
                        h81Var.m4439m(i, true);
                    }
                    return 5;
                }
                if (h81Var.m4437k(i, objM4438l, h11.f12020d)) {
                    break;
                }
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: P */
    public final void m3249P(long j) {
        f11 f11Var = this;
        if (f11Var.m3236B()) {
            return;
        }
        while (f11Var.m3261l() <= j) {
            f11Var = this;
        }
        int i = h11.f12019c;
        int i2 = 0;
        while (true) {
            long j2 = f8689u;
            if (i2 < i) {
                long jM3261l = f11Var.m3261l();
                if (jM3261l == (t00.f33165a.getLongVolatile(f11Var, j2) & 4611686018427387903L) && jM3261l == f11Var.m3261l()) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    Unsafe unsafe = t00.f33165a;
                    long longVolatile = unsafe.getLongVolatile(f11Var, j2);
                    if (unsafe.compareAndSwapLong(f11Var, f8689u, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                        break;
                    } else {
                        f11Var = this;
                    }
                }
                while (true) {
                    long jM3261l2 = f11Var.m3261l();
                    Unsafe unsafe2 = t00.f33165a;
                    long longVolatile2 = unsafe2.getLongVolatile(f11Var, j2);
                    long j3 = longVolatile2 & 4611686018427387903L;
                    boolean z = (longVolatile2 & 4611686018427387904L) != 0;
                    if (jM3261l2 == j3 && jM3261l2 == f11Var.m3261l()) {
                        break;
                    }
                    if (z) {
                        f11Var = this;
                    } else {
                        f11Var = this;
                        unsafe2.compareAndSwapLong(f11Var, f8689u, longVolatile2, j3 + 4611686018427387904L);
                    }
                }
                while (true) {
                    Unsafe unsafe3 = t00.f33165a;
                    long longVolatile3 = unsafe3.getLongVolatile(f11Var, j2);
                    if (unsafe3.compareAndSwapLong(f11Var, f8689u, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                        return;
                    } else {
                        f11Var = this;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3250a(long j) {
        return j < m3261l() || j < m3266q() + ((long) this.f8694i);
    }

    /* JADX WARN: Code duplicated, block: B:82:0x014f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0152 A[RETURN] */
    @Override // p000.x38
    /* JADX INFO: renamed from: b */
    public Object mo3251b(nn1 nn1Var, Object obj) {
        dc9 dc9Var;
        ap1 ap1Var;
        Object objM10086t;
        ap1 ap1Var2;
        int i;
        f11 f11Var = this;
        Unsafe unsafe = t00.f33165a;
        long j = f8692x;
        h81 h81Var = (h81) unsafe.getObjectVolatile(f11Var, j);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f8679k;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(f11Var);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zM3272x = f11Var.m3272x(andIncrement, false);
            int i2 = h11.f12018b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            long j5 = h81Var.f41187l;
            ap1 ap1Var3 = ap1.f1423i;
            dc9Var = dc9.f5870a;
            if (j5 != j4) {
                h81 h81VarM3260k = f11Var.m3260k(j4, h81Var);
                if (h81VarM3260k != null) {
                    h81Var = h81VarM3260k;
                } else if (zM3272x) {
                    Object objM3238D = m3238D(nn1Var, obj);
                    if (objM3238D == ap1Var3) {
                        return objM3238D;
                    }
                }
            }
            int iM3247N = f11Var.m3247N(h81Var, i3, obj, j2, null, zM3272x);
            if (iM3247N == 0) {
                h81Var.m11569b();
                return dc9Var;
            }
            if (iM3247N != 1) {
                if (iM3247N == 2) {
                    if (!zM3272x) {
                        break;
                    }
                    h81Var.m12395i();
                    Object objM3238D2 = m3238D(nn1Var, obj);
                    if (objM3238D2 == ap1Var3) {
                        return objM3238D2;
                    }
                } else if (iM3247N == 3) {
                    t61 t61VarM739C = b04.m739C(iz1.m5335C(nn1Var));
                    try {
                        int iM3247N2 = m3247N(h81Var, i3, obj, j2, t61VarM739C, false);
                        if (iM3247N2 != 0) {
                            if (iM3247N2 == 1) {
                                ap1Var = ap1Var3;
                                t61VarM739C.mo913k(dc9Var);
                            } else if (iM3247N2 != 2) {
                                if (iM3247N2 != 4) {
                                    String str = "unexpected";
                                    if (iM3247N2 != 5) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    h81Var.m11569b();
                                    h81 h81Var2 = (h81) t00.f33165a.getObjectVolatile(this, j);
                                    while (true) {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                        long j6 = andIncrement2 & 1152921504606846975L;
                                        boolean zM3272x2 = m3272x(andIncrement2, false);
                                        int i4 = h11.f12018b;
                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
                                        long j7 = i4;
                                        ap1Var = ap1Var3;
                                        long j8 = j6 / j7;
                                        int i5 = (int) (j6 % j7);
                                        if (h81Var2.f41187l != j8) {
                                            h81 h81VarM3260k2 = m3260k(j8, h81Var2);
                                            if (h81VarM3260k2 != null) {
                                                i = i5;
                                                h81Var2 = h81VarM3260k2;
                                            } else if (!zM3272x2) {
                                                atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                                ap1Var3 = ap1Var;
                                            }
                                        } else {
                                            i = i5;
                                        }
                                        int iM3247N3 = m3247N(h81Var2, i, obj, j6, t61VarM739C, zM3272x2);
                                        if (iM3247N3 == 0) {
                                            h81Var2.m11569b();
                                        } else if (iM3247N3 != 1) {
                                            if (iM3247N3 == 2) {
                                                if (!zM3272x2) {
                                                    t61VarM739C.mo3287b(h81Var2, i + i4);
                                                    break;
                                                }
                                                h81Var2.m12395i();
                                            } else {
                                                if (iM3247N3 == 3) {
                                                    throw new IllegalStateException(str);
                                                }
                                                if (iM3247N3 != 4) {
                                                    if (iM3247N3 == 5) {
                                                        h81Var2.m11569b();
                                                    }
                                                    str = str;
                                                    atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                                    ap1Var3 = ap1Var;
                                                } else if (j6 < m3266q()) {
                                                    h81Var2.m11569b();
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    ap1Var = ap1Var3;
                                    if (j2 < m3266q()) {
                                        h81Var.m11569b();
                                    }
                                }
                                m3239E(obj, t61VarM739C);
                                break;
                            } else {
                                ap1Var = ap1Var3;
                                t61VarM739C.mo3287b(h81Var, i3 + i2);
                            }
                            objM10086t = t61VarM739C.m10086t();
                            ap1Var2 = ap1Var;
                            if (objM10086t != ap1Var2) {
                                objM10086t = dc9Var;
                            }
                            if (objM10086t == ap1Var2) {
                                return objM10086t;
                            }
                        } else {
                            ap1Var = ap1Var3;
                            h81Var.m11569b();
                        }
                        t61VarM739C.mo913k(dc9Var);
                        objM10086t = t61VarM739C.m10086t();
                        ap1Var2 = ap1Var;
                        if (objM10086t != ap1Var2) {
                            objM10086t = dc9Var;
                        }
                        if (objM10086t == ap1Var2) {
                            return objM10086t;
                        }
                    } catch (Throwable th) {
                        t61VarM739C.m10077D();
                        throw th;
                    }
                } else if (iM3247N != 4) {
                    if (iM3247N == 5) {
                        h81Var.m11569b();
                    }
                    f11Var = this;
                } else {
                    if (j2 < m3266q()) {
                        h81Var.m11569b();
                    }
                    Object objM3238D3 = m3238D(nn1Var, obj);
                    if (objM3238D3 == ap1Var3) {
                        return objM3238D3;
                    }
                }
            } else {
                break;
            }
        }
        return dc9Var;
    }

    @Override // p000.x38
    /* JADX INFO: renamed from: c */
    public final boolean mo3252c(Throwable th) {
        return m3254e(th, false);
    }

    @Override // p000.x38
    /* JADX INFO: renamed from: d */
    public Object mo3253d(Object obj) {
        f11 f11Var = this;
        Unsafe unsafe = t00.f33165a;
        long longVolatile = unsafe.getLongVolatile(f11Var, f8693y);
        long j = 1152921504606846975L;
        boolean z = f11Var.m3272x(longVolatile, false) ? false : !f11Var.m3250a(longVolatile & 1152921504606846975L);
        f81 f81Var = g81.f10692b;
        if (z) {
            return f81Var;
        }
        Object obj2 = h11.f12026j;
        h81 h81Var = (h81) unsafe.getObjectVolatile(f11Var, f8692x);
        while (true) {
            long andIncrement = f8679k.getAndIncrement(f11Var);
            long j2 = andIncrement & j;
            boolean zM3272x = f11Var.m3272x(andIncrement, false);
            int i = h11.f12018b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (h81Var.f41187l != j4) {
                h81 h81VarM3260k = f11Var.m3260k(j4, h81Var);
                if (h81VarM3260k != null) {
                    h81Var = h81VarM3260k;
                } else {
                    if (zM3272x) {
                        return new e81(f11Var.m3267r());
                    }
                    j = 1152921504606846975L;
                }
            }
            int iM3247N = f11Var.m3247N(h81Var, i2, obj, j2, obj2, zM3272x);
            dc9 dc9Var = dc9.f5870a;
            if (iM3247N == 0) {
                h81Var.m11569b();
                return dc9Var;
            }
            if (iM3247N == 1) {
                return dc9Var;
            }
            if (iM3247N == 2) {
                if (zM3272x) {
                    h81Var.m12395i();
                    return new e81(m3267r());
                }
                yk9 yk9Var = obj2 instanceof yk9 ? (yk9) obj2 : null;
                if (yk9Var != null) {
                    yk9Var.mo3287b(h81Var, i2 + i);
                }
                h81Var.m12395i();
                return f81Var;
            }
            if (iM3247N == 3) {
                fr2.m3619r("unexpected");
                return null;
            }
            if (iM3247N == 4) {
                if (j2 < m3266q()) {
                    h81Var.m11569b();
                }
                return new e81(m3267r());
            }
            if (iM3247N == 5) {
                h81Var.m11569b();
            }
            j = 1152921504606846975L;
            f11Var = this;
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3254e(Throwable th, boolean z) {
        boolean z2;
        Unsafe unsafe;
        long j;
        long longVolatile;
        long j2;
        Object objectVolatile;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j3;
        long longVolatile2;
        Unsafe unsafe4;
        long j4;
        long longVolatile3;
        if (z) {
            do {
                unsafe4 = t00.f33165a;
                j4 = f8693y;
                longVolatile3 = unsafe4.getLongVolatile(this, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                h81 h81Var = h11.f12017a;
            } while (!unsafe4.compareAndSwapLong(this, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L));
        }
        jl9 jl9Var = h11.f12035s;
        while (true) {
            Unsafe unsafe5 = t00.f33165a;
            long j5 = f8685q;
            if (unsafe5.compareAndSwapObject(this, j5, jl9Var, th)) {
                z2 = true;
                break;
            }
            if (unsafe5.getObjectVolatile(this, j5) != jl9Var) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = t00.f33165a;
                j3 = f8693y;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = t00.f33165a;
                j = f8693y;
                longVolatile = unsafe.getLongVolatile(this, j);
                int i = (int) (longVolatile >> 60);
                if (i == 0) {
                    j2 = (longVolatile & 1152921504606846975L) + 2305843009213693952L;
                } else {
                    if (i != 1) {
                        break;
                    }
                    j2 = (longVolatile & 1152921504606846975L) + 3458764513820540928L;
                }
            } while (!unsafe.compareAndSwapLong(this, j, longVolatile, j2));
        }
        m3274z();
        if (z2) {
            loop3: while (true) {
                Unsafe unsafe6 = t00.f33165a;
                long j6 = f8688t;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                jl9 jl9Var2 = objectVolatile == null ? h11.f12033q : h11.f12034r;
                do {
                    unsafe2 = t00.f33165a;
                    if (unsafe2.compareAndSwapObject(this, f8688t, objectVolatile, jl9Var2)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                o99.m7877w(1, objectVolatile);
                ((y73) objectVolatile).mo37c(m3263n());
                return z2;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: f */
    public final h81 m3255f(long j) {
        wj1 wj1Var;
        long j2;
        Unsafe unsafe;
        long j3;
        Unsafe unsafe2 = t00.f33165a;
        Object objectVolatile = unsafe2.getObjectVolatile(this, f8687s);
        h81 h81Var = (h81) unsafe2.getObjectVolatile(this, f8692x);
        if (h81Var.f41187l > ((h81) objectVolatile).f41187l) {
            objectVolatile = h81Var;
        }
        h81 h81Var2 = (h81) unsafe2.getObjectVolatile(this, f8690v);
        if (h81Var2.f41187l > ((h81) objectVolatile).f41187l) {
            objectVolatile = h81Var2;
        }
        wj1 wj1Var2 = (wj1) objectVolatile;
        loop0: while (true) {
            wj1Var = wj1Var2;
            while (true) {
                int i = wj1.f38835k;
                wj1Var.getClass();
                Object objectVolatile2 = t00.f33165a.getObjectVolatile(wj1Var, wj1.f38833i);
                jl9 jl9Var = yb4.f41632h;
                if (objectVolatile2 == jl9Var) {
                    break loop0;
                }
                wj1Var2 = (wj1) objectVolatile2;
                if (wj1Var2 == null) {
                    do {
                        unsafe = t00.f33165a;
                        j3 = wj1.f38833i;
                        if (unsafe.compareAndSwapObject(wj1Var, j3, (Object) null, jl9Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(wj1Var, j3) == null);
                }
            }
        }
        h81 h81Var3 = (h81) wj1Var;
        if (mo3235A()) {
            h81 h81Var4 = h81Var3;
            loop3: while (true) {
                int i2 = h11.f12018b - 1;
                while (true) {
                    if (-1 < i2) {
                        j2 = (h81Var4.f41187l * ((long) h11.f12018b)) + ((long) i2);
                        if (j2 >= m3266q()) {
                            while (true) {
                                Object objM4438l = h81Var4.m4438l(i2);
                                if (objM4438l != null && objM4438l != h11.f12021e) {
                                    if (objM4438l != h11.f12020d) {
                                        break;
                                    }
                                    break loop3;
                                }
                                if (h81Var4.m4437k(i2, objM4438l, h11.f12028l)) {
                                    h81Var4.m12395i();
                                    break;
                                }
                            }
                            i2--;
                        }
                    } else {
                        h81Var4 = (h81) ((wj1) t00.f33165a.getObjectVolatile(h81Var4, wj1.f38834j));
                        if (h81Var4 == null) {
                        }
                    }
                    j2 = -1;
                    break;
                }
            }
            if (j2 != -1) {
                m3256g(j2);
            }
        }
        Object objM356y = null;
        loop6: for (h81 h81Var5 = h81Var3; h81Var5 != null; h81Var5 = (h81) ((wj1) t00.f33165a.getObjectVolatile(h81Var5, wj1.f38834j))) {
            for (int i3 = h11.f12018b - 1; -1 < i3; i3--) {
                if ((h81Var5.f41187l * ((long) h11.f12018b)) + ((long) i3) < j) {
                    break loop6;
                }
                while (true) {
                    Object objM4438l2 = h81Var5.m4438l(i3);
                    if (objM4438l2 != null && objM4438l2 != h11.f12021e) {
                        if (!(objM4438l2 instanceof zk9)) {
                            if (!(objM4438l2 instanceof yk9)) {
                                break;
                            }
                            if (h81Var5.m4437k(i3, objM4438l2, h11.f12028l)) {
                                objM356y = AbstractC0021ak.m356y(objM356y, objM4438l2);
                                h81Var5.m4439m(i3, true);
                                break;
                            }
                        } else {
                            if (h81Var5.m4437k(i3, objM4438l2, h11.f12028l)) {
                                objM356y = AbstractC0021ak.m356y(objM356y, ((zk9) objM4438l2).f43514a);
                                h81Var5.m4439m(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (h81Var5.m4437k(i3, objM4438l2, h11.f12028l)) {
                            h81Var5.m12395i();
                            break;
                        }
                    }
                }
            }
        }
        if (objM356y != null) {
            if (!(objM356y instanceof ArrayList)) {
                m3243J((yk9) objM356y, true);
                return h81Var3;
            }
            ArrayList arrayList = (ArrayList) objM356y;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                m3243J((yk9) arrayList.get(size), true);
            }
        }
        return h81Var3;
    }

    /* JADX INFO: renamed from: g */
    public final void m3256g(long j) {
        h81 h81Var = (h81) t00.f33165a.getObjectVolatile(this, f8690v);
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j2 = f8691w;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(((long) this.f8694i) + longVolatile, this.m3261l())) {
                return;
            }
            this = this;
            if (unsafe.compareAndSwapLong(this, j2, longVolatile, 1 + longVolatile)) {
                long j3 = h11.f12018b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (h81Var.f41187l != j4) {
                    h81 h81VarM3259j = this.m3259j(j4, h81Var);
                    if (h81VarM3259j != null) {
                        h81Var = h81VarM3259j;
                    }
                }
                h81 h81Var2 = h81Var;
                if (this.m3246M(h81Var2, i, longVolatile, null) != h11.f12031o || longVolatile < this.m3269t()) {
                    h81Var2.m11569b();
                }
                h81Var = h81Var2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m3257h() {
        Object objM12588r;
        Unsafe unsafe;
        if (m3236B()) {
            return;
        }
        Unsafe unsafe2 = t00.f33165a;
        long j = f8687s;
        h81 h81Var = (h81) unsafe2.getObjectVolatile(this, j);
        while (true) {
            long andIncrement = f8681m.getAndIncrement(this);
            long j2 = andIncrement / ((long) h11.f12018b);
            if (m3269t() <= andIncrement) {
                if (h81Var.f41187l < j2 && h81Var.m11570c() != null) {
                    m3237C(j2, h81Var);
                }
                m3270u(1L);
                return;
            }
            if (h81Var.f41187l != j2) {
                g11 g11Var = g11.f10340p;
                while (true) {
                    objM12588r = yb4.m12588r(h81Var, j2, g11Var);
                    if (cp4.m2000G(objM12588r)) {
                        break;
                    }
                    y18 y18VarM1998E = cp4.m1998E(objM12588r);
                    while (true) {
                        y18 y18Var = (y18) t00.f33165a.getObjectVolatile(this, j);
                        if (y18Var.f41187l >= y18VarM1998E.f41187l) {
                            break;
                        }
                        if (y18VarM1998E.m12396j()) {
                            do {
                                unsafe = t00.f33165a;
                                if (unsafe.compareAndSwapObject(this, f8687s, y18Var, y18VarM1998E)) {
                                    if (!y18Var.m12394f()) {
                                        break;
                                    }
                                    y18Var.m11572e();
                                    break;
                                }
                            } while (unsafe.getObjectVolatile(this, j) == y18Var);
                            if (y18VarM1998E.m12394f()) {
                                y18VarM1998E.m11572e();
                            }
                        }
                    }
                }
                h81 h81Var2 = null;
                if (cp4.m2000G(objM12588r)) {
                    m3274z();
                    m3237C(j2, h81Var);
                    m3270u(1L);
                } else {
                    h81 h81Var3 = (h81) cp4.m1998E(objM12588r);
                    long j3 = h81Var3.f41187l;
                    if (j3 > j2) {
                        long j4 = ((long) h11.f12018b) * j3;
                        if (t00.f33165a.compareAndSwapLong(this, f8686r, 1 + andIncrement, j4)) {
                            m3270u(j4 - andIncrement);
                        } else {
                            m3270u(1L);
                        }
                    } else {
                        h81Var2 = h81Var3;
                    }
                }
                if (h81Var2 != null) {
                    h81Var = h81Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % ((long) h11.f12018b));
            Object objM4438l = h81Var.m4438l(i);
            boolean z = objM4438l instanceof yk9;
            long j5 = f8691w;
            if (!z || andIncrement < t00.f33165a.getLongVolatile(this, j5) || !h81Var.m4437k(i, objM4438l, h11.f12023g)) {
                while (true) {
                    Object objM4438l2 = h81Var.m4438l(i);
                    if (objM4438l2 instanceof yk9) {
                        if (andIncrement < t00.f33165a.getLongVolatile(this, j5)) {
                            if (h81Var.m4437k(i, objM4438l2, new zk9((yk9) objM4438l2))) {
                                m3270u(1L);
                                return;
                            }
                        } else if (h81Var.m4437k(i, objM4438l2, h11.f12023g)) {
                            if (!m3245L(objM4438l2, h81Var, i)) {
                                h81Var.m4441o(i, h11.f12026j);
                                h81Var.m12395i();
                                break;
                            } else {
                                h81Var.m4441o(i, h11.f12020d);
                                m3270u(1L);
                                return;
                            }
                        }
                    } else {
                        if (objM4438l2 == h11.f12026j) {
                            break;
                        }
                        if (objM4438l2 == null) {
                            if (h81Var.m4437k(i, objM4438l2, h11.f12021e)) {
                                m3270u(1L);
                                return;
                            }
                        } else if (objM4438l2 == h11.f12020d || objM4438l2 == h11.f12024h || objM4438l2 == h11.f12025i || objM4438l2 == h11.f12027k || objM4438l2 == h11.f12028l) {
                            m3270u(1L);
                            return;
                        } else if (objM4438l2 != h11.f12022f) {
                            fr2.m3619r(ov6.m8186n(objM4438l2, "Unexpected cell state: "));
                            return;
                        }
                    }
                }
                m3270u(1L);
            } else if (m3245L(objM4438l, h81Var, i)) {
                h81Var.m4441o(i, h11.f12020d);
                m3270u(1L);
                return;
            } else {
                h81Var.m4441o(i, h11.f12026j);
                h81Var.m12395i();
                m3270u(1L);
            }
        }
    }

    @Override // p000.u71
    /* JADX INFO: renamed from: i */
    public final void mo3258i(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        m3254e(cancellationException, true);
    }

    @Override // p000.u71
    public final w01 iterator() {
        return new w01(this);
    }

    /* JADX INFO: renamed from: j */
    public final h81 m3259j(long j, h81 h81Var) {
        Object objM12588r;
        h81 h81Var2;
        Unsafe unsafe;
        long j2;
        long longVolatile;
        Unsafe unsafe2;
        h81 h81Var3 = h11.f12017a;
        g11 g11Var = g11.f10340p;
        loop0: while (true) {
            objM12588r = yb4.m12588r(h81Var, j, g11Var);
            if (cp4.m2000G(objM12588r)) {
                break;
            }
            y18 y18VarM1998E = cp4.m1998E(objM12588r);
            while (true) {
                Unsafe unsafe3 = t00.f33165a;
                long j3 = f8690v;
                y18 y18Var = (y18) unsafe3.getObjectVolatile(this, j3);
                if (y18Var.f41187l >= y18VarM1998E.f41187l) {
                    break loop0;
                }
                if (y18VarM1998E.m12396j()) {
                    do {
                        unsafe2 = t00.f33165a;
                        if (unsafe2.compareAndSwapObject(this, f8690v, y18Var, y18VarM1998E)) {
                            if (!y18Var.m12394f()) {
                                break loop0;
                            }
                            y18Var.m11572e();
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(this, j3) == y18Var);
                    if (y18VarM1998E.m12394f()) {
                        y18VarM1998E.m11572e();
                    }
                }
            }
        }
        if (cp4.m2000G(objM12588r)) {
            m3274z();
            if (h81Var.f41187l * ((long) h11.f12018b) < m3269t()) {
                h81Var.m11569b();
                return null;
            }
        } else {
            h81 h81Var4 = (h81) cp4.m1998E(objM12588r);
            long j4 = h81Var4.f41187l;
            if (m3236B() || j > m3261l() / ((long) h11.f12018b)) {
                h81Var2 = h81Var4;
                break;
            }
            loop3: while (true) {
                Unsafe unsafe4 = t00.f33165a;
                long j5 = f8687s;
                y18 y18Var2 = (y18) unsafe4.getObjectVolatile(this, j5);
                if (y18Var2.f41187l >= j4 || !h81Var4.m12396j()) {
                    h81Var2 = h81Var4;
                    break;
                }
                while (true) {
                    Unsafe unsafe5 = t00.f33165a;
                    h81Var2 = h81Var4;
                    if (unsafe5.compareAndSwapObject(this, f8687s, y18Var2, h81Var4)) {
                        if (!y18Var2.m12394f()) {
                            break loop3;
                        }
                        y18Var2.m11572e();
                        break loop3;
                    }
                    if (unsafe5.getObjectVolatile(this, j5) != y18Var2) {
                        break;
                    }
                    h81Var4 = h81Var2;
                }
                if (h81Var2.m12394f()) {
                    h81Var2.m11572e();
                }
                h81Var4 = h81Var2;
            }
            if (j4 <= j) {
                return h81Var2;
            }
            long j6 = j4 * ((long) h11.f12018b);
            do {
                unsafe = t00.f33165a;
                j2 = f8691w;
                longVolatile = unsafe.getLongVolatile(this, j2);
                if (longVolatile >= j6) {
                    break;
                }
            } while (!unsafe.compareAndSwapLong(this, j2, longVolatile, j6));
            if (j4 * ((long) h11.f12018b) < m3269t()) {
                h81Var2.m11569b();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final h81 m3260k(long j, h81 h81Var) {
        Object objM12588r;
        h81 h81Var2;
        long j2;
        Unsafe unsafe;
        f11 f11Var = this;
        h81 h81Var3 = h11.f12017a;
        g11 g11Var = g11.f10340p;
        loop0: while (true) {
            objM12588r = yb4.m12588r(h81Var, j, g11Var);
            if (cp4.m2000G(objM12588r)) {
                break;
            }
            y18 y18VarM1998E = cp4.m1998E(objM12588r);
            while (true) {
                Unsafe unsafe2 = t00.f33165a;
                long j3 = f8692x;
                y18 y18Var = (y18) unsafe2.getObjectVolatile(f11Var, j3);
                if (y18Var.f41187l >= y18VarM1998E.f41187l) {
                    break loop0;
                }
                if (y18VarM1998E.m12396j()) {
                    do {
                        unsafe = t00.f33165a;
                        if (unsafe.compareAndSwapObject(f11Var, f8692x, y18Var, y18VarM1998E)) {
                            if (!y18Var.m12394f()) {
                                break loop0;
                            }
                            y18Var.m11572e();
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(f11Var, j3) == y18Var);
                    if (y18VarM1998E.m12394f()) {
                        y18VarM1998E.m11572e();
                    }
                }
            }
        }
        h81 h81Var4 = null;
        if (cp4.m2000G(objM12588r)) {
            f11Var.m3274z();
            if (h81Var.f41187l * ((long) h11.f12018b) >= f11Var.m3266q()) {
                return null;
            }
            h81Var.m11569b();
            return null;
        }
        h81 h81Var5 = (h81) cp4.m1998E(objM12588r);
        long j4 = h81Var5.f41187l;
        if (j4 <= j) {
            return h81Var5;
        }
        long j5 = j4 * ((long) h11.f12018b);
        while (true) {
            Unsafe unsafe3 = t00.f33165a;
            long j6 = f8693y;
            long longVolatile = unsafe3.getLongVolatile(f11Var, j6);
            long j7 = 1152921504606846975L & longVolatile;
            if (j7 >= j5) {
                h81Var2 = h81Var4;
                j2 = j4;
                break;
            }
            h81Var2 = h81Var4;
            j2 = j4;
            if (unsafe3.compareAndSwapLong(f11Var, j6, longVolatile, j7 + (((long) ((int) (longVolatile >> 60))) << 60))) {
                break;
            }
            f11Var = this;
            h81Var4 = h81Var2;
            j4 = j2;
        }
        if (j2 * ((long) h11.f12018b) >= m3266q()) {
            return h81Var2;
        }
        h81Var5.m11569b();
        return h81Var2;
    }

    /* JADX INFO: renamed from: l */
    public final long m3261l() {
        return t00.f33165a.getLongVolatile(this, f8686r);
    }

    @Override // p000.u71
    /* JADX INFO: renamed from: m */
    public final s58 mo3262m() {
        z01 z01Var = z01.f42560p;
        o99.m7877w(3, z01Var);
        a11 a11Var = a11.f29p;
        o99.m7877w(3, a11Var);
        return new s58(this, z01Var, a11Var, this.f8695j, (byte) 20);
    }

    /* JADX INFO: renamed from: n */
    public final Throwable m3263n() {
        return (Throwable) t00.f33165a.getObjectVolatile(this, f8685q);
    }

    @Override // p000.u71
    /* JADX INFO: renamed from: o */
    public final Object mo3264o() {
        h81 h81Var;
        Unsafe unsafe = t00.f33165a;
        long longVolatile = unsafe.getLongVolatile(this, f8691w);
        long longVolatile2 = unsafe.getLongVolatile(this, f8693y);
        if (m3272x(longVolatile2, true)) {
            return new e81(m3263n());
        }
        long j = longVolatile2 & 1152921504606846975L;
        f81 f81Var = g81.f10692b;
        if (longVolatile >= j) {
            return f81Var;
        }
        Object obj = h11.f12027k;
        h81 h81Var2 = (h81) unsafe.getObjectVolatile(this, f8690v);
        while (!this.m3273y()) {
            long andIncrement = f8680l.getAndIncrement(this);
            long j2 = h11.f12018b;
            long j3 = andIncrement / j2;
            int i = (int) (andIncrement % j2);
            if (h81Var2.f41187l != j3) {
                h81 h81VarM3259j = this.m3259j(j3, h81Var2);
                if (h81VarM3259j != null) {
                    h81Var = h81VarM3259j;
                } else {
                    continue;
                }
            } else {
                h81Var = h81Var2;
            }
            f11 f11Var = this;
            Object objM3246M = f11Var.m3246M(h81Var, i, andIncrement, obj);
            h81Var2 = h81Var;
            if (objM3246M == h11.f12029m) {
                yk9 yk9Var = obj instanceof yk9 ? (yk9) obj : null;
                if (yk9Var != null) {
                    yk9Var.mo3287b(h81Var2, i);
                }
                f11Var.m3249P(andIncrement);
                h81Var2.m12395i();
                return f81Var;
            }
            if (objM3246M != h11.f12031o) {
                if (objM3246M != h11.f12030n) {
                    h81Var2.m11569b();
                    return objM3246M;
                }
                fr2.m3619r("unexpected");
                return null;
            }
            if (andIncrement < f11Var.m3269t()) {
                h81Var2.m11569b();
            }
            this = f11Var;
        }
        return new e81(this.m3263n());
    }

    /* JADX INFO: renamed from: p */
    public final Throwable m3265p() {
        Throwable thM3263n = m3263n();
        return thM3263n == null ? new hb1("Channel was closed") : thM3263n;
    }

    /* JADX INFO: renamed from: q */
    public final long m3266q() {
        return t00.f33165a.getLongVolatile(this, f8691w);
    }

    /* JADX INFO: renamed from: r */
    public final Throwable m3267r() {
        Throwable thM3263n = m3263n();
        return thM3263n == null ? new ia1("Channel was closed", (byte) 1) : thM3263n;
    }

    @Override // p000.u71
    /* JADX INFO: renamed from: s */
    public final Object mo3268s(nn1 nn1Var) {
        h81 h81Var;
        Throwable th;
        h81 h81Var2;
        Unsafe unsafe = t00.f33165a;
        long j = f8690v;
        h81 h81Var3 = (h81) unsafe.getObjectVolatile(this, j);
        while (!this.m3273y()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f8680l;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j2 = h11.f12018b;
            long j3 = andIncrement / j2;
            int i = (int) (andIncrement % j2);
            if (h81Var3.f41187l != j3) {
                h81 h81VarM3259j = this.m3259j(j3, h81Var3);
                if (h81VarM3259j != null) {
                    h81Var = h81VarM3259j;
                } else {
                    continue;
                }
            } else {
                h81Var = h81Var3;
            }
            f11 f11Var = this;
            Object objM3246M = f11Var.m3246M(h81Var, i, andIncrement, null);
            jl9 jl9Var = h11.f12029m;
            if (objM3246M == jl9Var) {
                fr2.m3619r("unexpected");
                return null;
            }
            jl9 jl9Var2 = h11.f12031o;
            if (objM3246M == jl9Var2) {
                if (andIncrement < f11Var.m3269t()) {
                    h81Var.m11569b();
                }
                this = f11Var;
                h81Var3 = h81Var;
            } else {
                if (objM3246M != h11.f12030n) {
                    h81Var.m11569b();
                    return objM3246M;
                }
                t61 t61VarM739C = b04.m739C(iz1.m5335C(nn1Var));
                try {
                    Object objM3246M2 = f11Var.m3246M(h81Var, i, andIncrement, t61VarM739C);
                    if (objM3246M2 != jl9Var) {
                        if (objM3246M2 == jl9Var2) {
                            if (andIncrement < f11Var.m3269t()) {
                                h81Var.m11569b();
                            }
                            h81 h81Var4 = (h81) t00.f33165a.getObjectVolatile(f11Var, j);
                            while (true) {
                                if (f11Var.m3273y()) {
                                    t61VarM739C.mo913k(new oq7(f11Var.m3265p()));
                                    break;
                                }
                                t61 t61Var = t61VarM739C;
                                try {
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(f11Var);
                                    long j4 = h11.f12018b;
                                    long j5 = andIncrement2 / j4;
                                    int i2 = (int) (andIncrement2 % j4);
                                    if (h81Var4.f41187l != j5) {
                                        try {
                                            h81 h81VarM3259j2 = f11Var.m3259j(j5, h81Var4);
                                            if (h81VarM3259j2 == null) {
                                                t61VarM739C = t61Var;
                                            } else {
                                                h81Var2 = h81VarM3259j2;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            t61VarM739C = t61Var;
                                            t61VarM739C.m10077D();
                                            throw th;
                                        }
                                    } else {
                                        h81Var2 = h81Var4;
                                    }
                                    f11 f11Var2 = f11Var;
                                    objM3246M2 = f11Var2.m3246M(h81Var2, i2, andIncrement2, t61Var);
                                    f11Var = f11Var2;
                                    h81 h81Var5 = h81Var2;
                                    t61VarM739C = t61Var;
                                    if (objM3246M2 == h11.f12029m) {
                                        t61VarM739C.mo3287b(h81Var5, i2);
                                        break;
                                    }
                                    if (objM3246M2 == h11.f12031o) {
                                        if (andIncrement2 < f11Var.m3269t()) {
                                            h81Var5.m11569b();
                                        }
                                        h81Var4 = h81Var5;
                                    } else {
                                        if (objM3246M2 == h11.f12030n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        h81Var5.m11569b();
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    t61VarM739C = t61Var;
                                    th = th;
                                    t61VarM739C.m10077D();
                                    throw th;
                                }
                            }
                        } else {
                            h81Var.m11569b();
                        }
                        t61VarM739C.mo9635r(objM3246M2, null);
                        break;
                    }
                    t61VarM739C.mo3287b(h81Var, i);
                    return t61VarM739C.m10086t();
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }
        Throwable thM3265p = this.m3265p();
        int i3 = vf8.f37009a;
        throw thM3265p;
    }

    /* JADX INFO: renamed from: t */
    public final long m3269t() {
        return t00.f33165a.getLongVolatile(this, f8693y) & 1152921504606846975L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        Unsafe unsafe = t00.f33165a;
        int longVolatile = (int) (unsafe.getLongVolatile(this, f8693y) >> 60);
        if (longVolatile == 2) {
            sb.append("closed,");
        } else if (longVolatile == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.f8694i + ',');
        sb.append("data=[");
        int i = 0;
        List listM13005E = zl5.m13005E(unsafe.getObjectVolatile(this, f8690v), unsafe.getObjectVolatile(this, f8692x), unsafe.getObjectVolatile(this, f8687s));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM13005E) {
            if (((h81) obj) != h11.f12017a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            bf2.m1136e();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((h81) next).f41187l;
            do {
                Object next2 = it.next();
                long j2 = ((h81) next2).f41187l;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        h81 h81Var = (h81) next;
        long jM3266q = m3266q();
        long jM3269t = m3269t();
        loop2: while (true) {
            int i2 = h11.f12018b;
            for (int i3 = i; i3 < i2; i3++) {
                long j3 = (h81Var.f41187l * ((long) h11.f12018b)) + ((long) i3);
                if (j3 >= jM3269t && j3 >= jM3266q) {
                    break loop2;
                }
                Object objM4438l = h81Var.m4438l(i3);
                Object obj2 = h81Var.f12348p.get(i3 << 1);
                if (objM4438l instanceof s61) {
                    string = (jM3269t > j3 || j3 >= jM3266q) ? (jM3266q > j3 || j3 >= jM3269t) ? "cont" : "send" : "receive";
                } else if (objM4438l instanceof f28) {
                    string = (jM3269t > j3 || j3 >= jM3266q) ? (jM3266q > j3 || j3 >= jM3269t) ? "select" : "onSend" : "onReceive";
                } else if (objM4438l instanceof rf7) {
                    string = "receiveCatching";
                } else if (objM4438l instanceof zk9) {
                    string = "EB(" + objM4438l + ')';
                } else if (z14.m12812k(objM4438l, h11.f12022f) || z14.m12812k(objM4438l, h11.f12023g)) {
                    string = "resuming_sender";
                } else {
                    if (objM4438l != null && !objM4438l.equals(h11.f12021e) && !objM4438l.equals(h11.f12025i) && !objM4438l.equals(h11.f12024h) && !objM4438l.equals(h11.f12027k) && !objM4438l.equals(h11.f12026j) && !objM4438l.equals(h11.f12028l)) {
                        string = objM4438l.toString();
                    }
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
            }
            h81Var = (h81) h81Var.m11570c();
            if (h81Var == null) {
                break;
            }
            i = 0;
        }
        if (nl8.m7655q0(sb) == ',') {
            sb.deleteCharAt(sb.length() - 1).getClass();
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m3270u(long j) {
        if ((f8682n.addAndGet(this, j) & 4611686018427387904L) != 0) {
            while ((t00.f33165a.getLongVolatile(this, f8689u) & 4611686018427387904L) != 0) {
            }
        }
    }

    @Override // p000.u71
    /* JADX INFO: renamed from: v */
    public final Object mo3271v(cd1 cd1Var) {
        return m3233F(this, cd1Var);
    }

    /* JADX INFO: renamed from: x */
    public final boolean m3272x(long j, boolean z) {
        int i = (int) (j >> 60);
        if (i != 0 && i != 1) {
            if (i == 2) {
                m3255f(j & 1152921504606846975L);
                if (z) {
                    while (true) {
                        Unsafe unsafe = t00.f33165a;
                        long j2 = f8690v;
                        h81 h81VarM3259j = (h81) unsafe.getObjectVolatile(this, j2);
                        long jM3266q = m3266q();
                        if (m3269t() <= jM3266q) {
                            break;
                        }
                        long j3 = h11.f12018b;
                        long j4 = jM3266q / j3;
                        if (h81VarM3259j.f41187l != j4 && (h81VarM3259j = m3259j(j4, h81VarM3259j)) == null) {
                            if (((h81) unsafe.getObjectVolatile(this, j2)).f41187l < j4) {
                                break;
                            }
                        } else {
                            h81VarM3259j.m11569b();
                            int i2 = (int) (jM3266q % j3);
                            while (true) {
                                Object objM4438l = h81VarM3259j.m4438l(i2);
                                if (objM4438l != null && objM4438l != h11.f12021e) {
                                    if (objM4438l != h11.f12020d && (objM4438l == h11.f12026j || objM4438l == h11.f12028l || objM4438l == h11.f12025i || objM4438l == h11.f12024h || (objM4438l != h11.f12023g && (objM4438l == h11.f12022f || jM3266q != m3266q())))) {
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                    }
                                } else if (h81VarM3259j.m4437k(i2, objM4438l, h11.f12024h)) {
                                    m3257h();
                                    break;
                                }
                            }
                            t00.f33165a.compareAndSwapLong(this, f8691w, jM3266q, jM3266q + 1);
                        }
                    }
                }
            } else {
                if (i != 3) {
                    b85.m935d(ov6.m8185m(i, "unexpected close status: "));
                    return false;
                }
                h81 h81VarM3255f = m3255f(j & 1152921504606846975L);
                Object objM356y = null;
                loop0: do {
                    for (int i3 = h11.f12018b - 1; -1 < i3; i3--) {
                        long j5 = (h81VarM3255f.f41187l * ((long) h11.f12018b)) + ((long) i3);
                        while (true) {
                            Object objM4438l2 = h81VarM3255f.m4438l(i3);
                            if (objM4438l2 == h11.f12025i) {
                                break loop0;
                            }
                            if (objM4438l2 != h11.f12020d) {
                                if (objM4438l2 != h11.f12021e && objM4438l2 != null) {
                                    if (!(objM4438l2 instanceof yk9) && !(objM4438l2 instanceof zk9)) {
                                        jl9 jl9Var = h11.f12023g;
                                        if (objM4438l2 == jl9Var || objM4438l2 == h11.f12022f) {
                                            break loop0;
                                        }
                                        if (objM4438l2 != jl9Var) {
                                            break;
                                        }
                                    } else {
                                        if (j5 < m3266q()) {
                                            break loop0;
                                        }
                                        yk9 yk9Var = objM4438l2 instanceof zk9 ? ((zk9) objM4438l2).f43514a : (yk9) objM4438l2;
                                        if (h81VarM3255f.m4437k(i3, objM4438l2, h11.f12028l)) {
                                            objM356y = AbstractC0021ak.m356y(objM356y, yk9Var);
                                            h81VarM3255f.m4440n(i3, null);
                                            h81VarM3255f.m12395i();
                                            break;
                                        }
                                    }
                                } else {
                                    if (h81VarM3255f.m4437k(i3, objM4438l2, h11.f12028l)) {
                                        h81VarM3255f.m12395i();
                                        break;
                                    }
                                }
                            } else {
                                if (j5 < m3266q()) {
                                    break loop0;
                                }
                                if (h81VarM3255f.m4437k(i3, objM4438l2, h11.f12028l)) {
                                    h81VarM3255f.m4440n(i3, null);
                                    h81VarM3255f.m12395i();
                                    break;
                                }
                            }
                        }
                    }
                    h81VarM3255f = (h81) ((wj1) t00.f33165a.getObjectVolatile(h81VarM3255f, wj1.f38834j));
                } while (h81VarM3255f != null);
                if (objM356y != null) {
                    if (objM356y instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) objM356y;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            m3243J((yk9) arrayList.get(size), false);
                        }
                    } else {
                        m3243J((yk9) objM356y, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m3273y() {
        return m3272x(t00.f33165a.getLongVolatile(this, f8693y), true);
    }

    /* JADX INFO: renamed from: z */
    public final boolean m3274z() {
        return m3272x(t00.f33165a.getLongVolatile(this, f8693y), false);
    }
}
